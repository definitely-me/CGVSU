package com.cgvsu.objwriter;

import com.cgvsu.ModelWriter;
import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ObjWriter implements ModelWriter {

    public ObjWriter() {}

    @Override
    public void write(Model m, String path) {
        write(m, Path.of(path));
    }

    @Override
    public void write(Model m, Path p) {
        if (p == null) throw new ObjWriterException("Path is null");
        if (m == null) throw new ObjWriterException("Model is null");
        if (m.vertices.isEmpty()) throw new ObjWriterException("Model is empty");

        try (BufferedWriter w = Files.newBufferedWriter(p)) {
            for (Vector3f v : m.vertices) { writeVertex(v, w); }
            for (Vector2f v : m.textureVertices) { writeTexture(v, w); }
            for (Vector3f v : m.normals) { writeNormal(v, w); }
            for (Polygon polygon : m.polygons) {
                writePolygon(polygon, w);
            }
        } catch (IOException e) {
            throw new ObjWriterException(e.getMessage());
        }
    }

    private void validatePolygon(Polygon p) {
        int vertexCount = p.getVertexIndices().size();
        if (vertexCount < 3) {
            throw new ObjWriterException("Polygon has less than 3 vertices");
        }
        if (!p.getTextureVertexIndices().isEmpty() && p.getTextureVertexIndices().size() != vertexCount) {
            throw new ObjWriterException("Texture vertex indices count doesn't match vertex indices count");
        }
        if (!p.getNormalIndices().isEmpty() && p.getNormalIndices().size() != vertexCount) {
            throw new ObjWriterException("Normal indices count doesn't match vertex indices count");
        }
    }

    protected void writeVertex(Vector3f v3f, Writer w) throws IOException {
        w.write("v " + v3f.getX() + " " + v3f.getY()+ " " + v3f.getZ() + "\n");
    }

    protected void writeNormal(Vector3f v3f, Writer w) throws IOException {
        w.write("vn " + v3f.getX() + " " + v3f.getY() + " " + v3f.getZ() + "\n");
    }

    protected void writeTexture(Vector2f v2f, Writer w) throws IOException {
        w.write("vt " + v2f.getX() + " " + v2f.getY() + "\n");
    }

    protected void writePolygon(Polygon p, Writer w) throws IOException {
        validatePolygon(p);
        var vertexIndices = p.getVertexIndices();
        var textureIndices = p.getTextureVertexIndices();
        var normalIndices = p.getNormalIndices();

        boolean hasTexture = !textureIndices.isEmpty();
        boolean hasNormals = !normalIndices.isEmpty();

        StringBuilder faceLine = new StringBuilder();
        faceLine.append("f");
        for (int i = 0; i < vertexIndices.size(); i++) {
            faceLine.append(" ");
            faceLine.append(vertexIndices.get(i) + 1);
            if (hasTexture || hasNormals) {
                faceLine.append("/");
                if (hasTexture) {
                    faceLine.append(textureIndices.get(i) + 1);
                }
                if (hasNormals) {
                    faceLine.append("/");
                    faceLine.append(normalIndices.get(i) + 1);
                }
            }
        }
        faceLine.append("\n");
        w.write(faceLine.toString());
    }
}

