package com.customer.exceptions;

public class ErrorResponse {
    private String message;
    private int statusCode;
    private String error;

    public ErrorResponse(String message, int statusCode, String error) {
        this.message = message;
        this.statusCode = statusCode;
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getError() {
        return error;
    }

    public static ErrorResponse create(String message, int statusCode, String error) {
        return new ErrorResponse(message, statusCode, error);
    }
}
