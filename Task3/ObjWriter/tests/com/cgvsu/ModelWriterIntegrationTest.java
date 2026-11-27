package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class ModelWriterIntegrationTest {

    protected abstract ModelWriter getModelWriter();

    @Test
    public void testCaracalCubeRoundTrip() throws IOException {
        Path input = Path.of("../../3DModels/CaracalCube/caracal_cube.obj");
        String original = Files.readString(input);

        Model m1 = ObjReader.read(original);

        Path tmp = Files.createTempFile("caracal_test_", ".obj");
        try {
            ModelWriter w = getModelWriter();
            w.write(m1, tmp);

            String saved = Files.readString(tmp);
            Model m2 = ObjReader.read(saved);

            Assertions.assertEquals(m1, m2);

        } finally {
            Files.deleteIfExists(tmp);
        }
    }
}
