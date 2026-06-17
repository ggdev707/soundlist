package com.example.sound.mapper;

import com.example.sound.dto.PlaylistRequestDTO;
import com.example.sound.dto.PlaylistResponseDTO;
import com.example.sound.model.Playlist;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlaylistMapper {

    @Autowired
    private ModelMapper modelMapper;

    public Playlist toEntity(PlaylistRequestDTO dto) {
        return modelMapper.map(dto, Playlist.class);
    }

    public PlaylistResponseDTO toResponseDTO(Playlist entity) {
        return modelMapper.map(entity, PlaylistResponseDTO.class);
    }

    public void updateEntityFromDTO(PlaylistRequestDTO dto, Playlist entity) {
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
    }
}
