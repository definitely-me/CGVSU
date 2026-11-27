package com.cgvsu.objwriter;

import com.cgvsu.ModelWriter;
import com.cgvsu.ModelWriterIntegrationTest;

class ObjWriterIntegrationTest extends ModelWriterIntegrationTest {

    @Override
    protected ModelWriter getModelWriter() {
        return new ObjWriter();
    }
}
