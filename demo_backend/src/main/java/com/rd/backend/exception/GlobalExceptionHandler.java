package com.rd.backend.exception;

import com.rd.backend.common.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> body(ErrorCode code, String message) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", code.getCode());
        m.put("message", message != null ? message : code.getMessage());
        return m;
    }

    @ExceptionHandler(MissingDependenciesException.class)
    public ResponseEntity<Object> handleMissing(MissingDependenciesException e) {
        Map<String, Object> m = body(ErrorCode.MISSING_DEPENDENCIES, e.getMessage());
        m.put("missingFiles", e.getMissingFiles());
        return ResponseEntity.status(HttpStatus.PRECONDITION_FAILED).body(m); // 412
    }

    @ExceptionHandler(ParserException.class)
    public ResponseEntity<Object> handleParse(ParserException e) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY) // 422
                .body(body(ErrorCode.PARSE_ERROR, e.getMessage()));
    }

    @ExceptionHandler(UnsupportedTypeException.class)
    public ResponseEntity<Object> handleUnsupported(UnsupportedTypeException e) {
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE) // 415
                .body(body(ErrorCode.UNSUPPORTED_MEDIA_TYPE, e.getMessage()));
    }

    @ExceptionHandler({PayloadTooLargeException.class, MaxUploadSizeExceededException.class})
    public ResponseEntity<Object> handleTooLarge(Exception e) {
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE) // 413
                .body(body(ErrorCode.PAYLOAD_TOO_LARGE, e.getMessage()));
    }

    // 常见 400：参数缺失/校验失败/JSON 解析失败
    @ExceptionHandler({
            MissingServletRequestParameterException.class,
            MethodArgumentNotValidException.class,
            BindException.class,
            HttpMessageNotReadableException.class
    })
    public ResponseEntity<Object> handleBadRequest(Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(body(ErrorCode.PARAMS_ERROR, e.getMessage()));
    }

    // 兜底 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleOther(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(body(ErrorCode.INTERNAL_ERROR, "服务端异常"));
    }
}
