package rikkei.edu.ex05.model.dto;

public class AuthResponseDTO {
    private int status;
    private String message;
    private String username;

    public AuthResponseDTO() {
    }

    public AuthResponseDTO(int status, String message, String username) {
        this.status = status;
        this.message = message;
        this.username = username;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}