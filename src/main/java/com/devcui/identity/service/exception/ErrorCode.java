package com.devcui.identity.service.exception;

public enum ErrorCode {
    USER_DELETE(1000,"User has been deleted"),
    INVALID_KEY(1001, "Invalid message key"),
    USER_EXISTED( 1002,"User existed"),
    USERNAME_INVALID( 1003, "Username must be at least 3 characters" ),
    PASSWORD_INVALID(1004, "Password must be at least 8 characters"),
    UPDATE_FAIL(1005, "Password must be at least 8 characters"),
    USER_NOT_EXISTED( 1006,"User not existed")
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
