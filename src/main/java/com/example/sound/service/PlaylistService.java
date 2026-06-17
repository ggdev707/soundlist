package com.example.sound.service;

import com.example.sound.dto.PlaylistRequestDTO;
import com.example.sound.dto.PlaylistResponseDTO;
import com.example.sound.exception.ResourceNotFoundException;
import com.example.sound.mapper.PlaylistMapper;
import com.example.sound.model.Playlist;
import com.example.sound.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private PlaylistMapper playlistMapper;

    public PlaylistResponseDTO create(PlaylistRequestDTO dto) {
        Playlist playlist = playlistMapper.toEntity(dto);
        Playlist saved = playlistRepository.save(playlist);
        return playlistMapper.toResponseDTO(saved);
    }

    public Page<PlaylistResponseDTO> findAll(Pageable pageable) {
        return playlistRepository.findAll(pageable)
                .map(playlistMapper::toResponseDTO);
    }

    public PlaylistResponseDTO findById(Long id) {
        Playlist playlist = findEntityById(id);
        return playlistMapper.toResponseDTO(playlist);
    }

    public PlaylistResponseDTO update(Long id, PlaylistRequestDTO dto) {
        Playlist playlist = findEntityById(id);
        playlistMapper.updateEntityFromDTO(dto, playlist);
        Playlist updated = playlistRepository.save(playlist);
        return playlistMapper.toResponseDTO(updated);
    }

    public void delete(Long id) {
        Playlist playlist = findEntityById(id);
        playlistRepository.delete(playlist);
    }

    // Método auxiliar usado também pelo MusicService
    public Playlist findEntityById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Playlist não encontrada com o id: " + id));
    }
}
