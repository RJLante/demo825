package com.rd.backend.common;

import java.util.List;

public class ApiResult<T> {
    private int code;
    private String message;
    private T data;
    private List<String> warnings;

    public ApiResult() {}
    public ApiResult(int code, String message, T data, List<String> warnings) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.warnings = warnings;
    }

    public static <T> ApiResult<T> ok(T data, List<String> warnings) {
        return new ApiResult<>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), data, warnings);
    }
    public static <T> ApiResult<T> fail(ErrorCode ec, String message) {
        return new ApiResult<>(ec.getCode(), message != null ? message : ec.getMessage(), null, null);
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public List<String> getWarnings() { return warnings; }
}
