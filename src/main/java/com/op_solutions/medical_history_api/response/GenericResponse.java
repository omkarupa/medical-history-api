package com.op_solutions.medical_history_api.response;


import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class GenericResponse<T> {
    private boolean success;
    private int status;
    private String title;
    private String message;
    private T data;
    private String timestamp;
    

    public GenericResponse() {
    	 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
         this.timestamp = LocalDateTime.now().format(formatter);
    }

    // Constructor for title + data
    public GenericResponse(String title, T data) {
        this.success = true;
        this.status = 200;
        this.title = title;
        this.message = "Request successful";
        this.data = data;
       
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    // Full constructor
    public GenericResponse(boolean success, int status, String title, String message, T data) {
        this.success = success;
        this.status = status;
        this.title = title;
        this.message = message;
        this.data = data;
        this.timestamp = OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    // Static factory methods
    public static <T> GenericResponse<T> success(int status, String title, String message, T data) {
        return new GenericResponse<>(true, status, title, message, data);
    }

    public static <T> GenericResponse<T> error(int status, String title, String message) {
        return new GenericResponse<>(false, status, title, message, null);
    }

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
