package com.example.sound.dto;

import jakarta.validation.constraints.NotBlank;

public class PlaylistRequestDTO {

    @NotBlank(message = "O nome da playlist é obrigatório")
    private String name;

    private String description;

    public PlaylistRequestDTO() {
    }

    public PlaylistRequestDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
