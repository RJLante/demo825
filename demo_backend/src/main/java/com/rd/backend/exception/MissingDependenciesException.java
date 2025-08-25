package com.rd.backend.exception;

import java.util.List;

public class MissingDependenciesException extends RuntimeException {
    private final List<String> missingFiles;
    public MissingDependenciesException(List<String> missingFiles) {
        super("缺少依赖文件");
        this.missingFiles = missingFiles;
    }
    public List<String> getMissingFiles() { return missingFiles; }
}
