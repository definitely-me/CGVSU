package com.cgvsu;

import com.cgvsu.model.Model;

import java.nio.file.Path;

public interface ModelWriter {

    void write(Model m, String path);

    void write(Model m, Path p);
}
