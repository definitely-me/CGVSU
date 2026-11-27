package com.cgvsu;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.VulnerablePolygon;
import com.cgvsu.objwriter.ObjWriterException;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * dummy path for unit tests. relies on validation running before any disk io.
 */
public abstract class ModelWriterUnitTest {

    private static final Path DUMMY_PATH = Path.of("");

    protected abstract ModelWriter getModelWriter();

    private Model createValidModel() {
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(1, 1, 1));
        m.vertices.add(new Vector3f(2, 2, 2));

        m.textureVertices.add(new Vector2f(0, 0));
        m.textureVertices.add(new Vector2f(1, 0));
        m.textureVertices.add(new Vector2f(0, 1));

        m.normals.add(new Vector3f(0, 0, 1));
        m.normals.add(new Vector3f(0, 1, 0));
        m.normals.add(new Vector3f(1, 0, 0));

        VulnerablePolygon p = new VulnerablePolygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        p.setTextureVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        p.setNormalIndices(new ArrayList<>(Arrays.asList(0, 1, 2)));
        m.polygons.add(p);

        return m;
    }

    @Test
    public void testNullPath() {
        Model m = createValidModel();
        Path p = null;

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, p));
    }

    @Test
    public void testNullModel() {
        assertThrows(ObjWriterException.class, () -> getModelWriter().write(null, DUMMY_PATH));
    }

    @Test
    public void testEmptyModelVertices() {
        Model m = new Model();

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testPolygonTooFewVertices() {
        Model m = createValidModel();
        m.polygons.getFirst().getVertexIndices().removeLast();

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testVertexIndexNegative() {
        Model m = createValidModel();
        m.polygons.getFirst().getVertexIndices().set(0, -1);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testVertexIndexOutOfBounds() {
        Model m = createValidModel();
        m.polygons.getFirst().getVertexIndices().set(0, 3);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testTextureIndexNegative() {
        Model m = createValidModel();
        m.polygons.getFirst().getTextureVertexIndices().set(0, -1);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testTextureIndexOutOfBounds() {
        Model m = createValidModel();
        m.polygons.getFirst().getTextureVertexIndices().set(0, 3);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testNormalIndexNegative() {
        Model m = createValidModel();
        m.polygons.getFirst().getNormalIndices().set(0, -1);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testNormalIndexOutOfBounds() {
        Model m = createValidModel();
        m.polygons.getFirst().getNormalIndices().set(0, 3);

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testTextureIndicesCountMismatch() {
        Model m = createValidModel();
        m.polygons.getFirst().getTextureVertexIndices().removeLast();

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testNormalIndicesCountMismatch() {
        Model m = createValidModel();
        m.polygons.getFirst().getNormalIndices().removeLast();

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }

    @Test
    public void testIOExceptionOnInvalidPath() {
        Model m = createValidModel();

        assertThrows(ObjWriterException.class, () -> getModelWriter().write(m, DUMMY_PATH));
    }
}