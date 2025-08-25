package com.rd.backend.exception;

public class PayloadTooLargeException extends RuntimeException {
    public PayloadTooLargeException(String detail) { super(detail); }
}
