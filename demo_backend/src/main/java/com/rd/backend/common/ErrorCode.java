package com.rd.backend.common;

/** 自定义错误码（与 HTTP 状态语义一致，但保留内部编号） */
public enum ErrorCode {

    SUCCESS(0, "ok"),
    PARAMS_ERROR(40000, "请求参数错误"),
    MISSING_DEPENDENCIES(41200, "缺少依赖文件"),      // -> HTTP 412
    PAYLOAD_TOO_LARGE(41300, "上传内容过大"),          // -> HTTP 413
    UNSUPPORTED_MEDIA_TYPE(41500, "不支持的文件类型"), // -> HTTP 415
    PARSE_ERROR(42200, "语法/内容不合法"),            // -> HTTP 422
    INTERNAL_ERROR(50000, "服务端异常");               // -> HTTP 500（兜底）

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    public int getCode() { return code; }
    public String getMessage() { return message; }
}
