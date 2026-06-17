package com.example.sound.mapper;

import com.example.sound.dto.MusicRequestDTO;
import com.example.sound.dto.MusicResponseDTO;
import com.example.sound.model.Music;
import com.example.sound.model.Playlist;
import org.springframework.stereotype.Component;

@Component
public class MusicMapper {

    public Music toEntity(MusicRequestDTO dto) {
        Music music = new Music();
        music.setTitle(dto.getTitle());
        music.setArtist(dto.getArtist());
        music.setGenre(dto.getGenre());
        music.setDuration(dto.getDuration());
        return music;
    }

    public MusicResponseDTO toResponseDTO(Music entity) {
        Playlist playlist = entity.getPlaylist();
        return new MusicResponseDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getArtist(),
                entity.getGenre(),
                entity.getDuration(),
                playlist != null ? playlist.getId() : null,
                playlist != null ? playlist.getName() : null
        );
    }

    public void updateEntityFromDTO(MusicRequestDTO dto, Music entity) {
        entity.setTitle(dto.getTitle());
        entity.setArtist(dto.getArtist());
        entity.setGenre(dto.getGenre());
        entity.setDuration(dto.getDuration());
    }
}
