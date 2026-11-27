package com.cgvsu.objwriter;


import com.cgvsu.ModelWriter;
import com.cgvsu.ModelWriterUnitTest;

class ObjWriterUnitTest extends ModelWriterUnitTest {

    @Override
    protected ModelWriter getModelWriter() {
        return new ObjWriter();
    }
}
