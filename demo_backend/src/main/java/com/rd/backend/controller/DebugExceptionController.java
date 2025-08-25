package com.rd.backend.controller;

import com.rd.backend.exception.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/__debug")
public class DebugExceptionController {

    @GetMapping("/412")
    public void e412() { throw new MissingDependenciesException(List.of("model.mtl", "albedo.jpg")); }

    @GetMapping("/422")
    public void e422() { throw new ParserException("OBJ parse error: face has less than 3 vertices at line 233"); }

    @GetMapping("/415")
    public void e415() { throw new UnsupportedTypeException("Unexpected file type: readme.txt"); }

    @GetMapping("/413")
    public void e413() { throw new PayloadTooLargeException("Too large: vertices=2500000, faces=5000000"); }

    @GetMapping("/500")
    public void e500() { throw new RuntimeException("boom"); }
}
