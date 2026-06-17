package com.example.sound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MusicRequestDTO {

    @NotBlank(message = "O título da música é obrigatório")
    private String title;

    @NotBlank(message = "O artista é obrigatório")
    private String artist;

    private String genre;

    @NotNull(message = "A duração é obrigatória")
    @Positive(message = "A duração deve ser maior que zero")
    private Integer duration;

    @NotNull(message = "O ID da playlist é obrigatório")
    private Long playlistId;

    public MusicRequestDTO() {
    }

    public MusicRequestDTO(String title, String artist, String genre, Integer duration, Long playlistId) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.duration = duration;
        this.playlistId = playlistId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Long getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(Long playlistId) {
        this.playlistId = playlistId;
    }
}
