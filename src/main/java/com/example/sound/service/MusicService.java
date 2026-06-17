package com.example.sound.service;

import com.example.sound.dto.MusicRequestDTO;
import com.example.sound.dto.MusicResponseDTO;
import com.example.sound.exception.ResourceNotFoundException;
import com.example.sound.mapper.MusicMapper;
import com.example.sound.model.Music;
import com.example.sound.model.Playlist;
import com.example.sound.repository.MusicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MusicService {

    @Autowired
    private MusicRepository musicRepository;

    @Autowired
    private MusicMapper musicMapper;

    @Autowired
    private PlaylistService playlistService;

    public MusicResponseDTO create(MusicRequestDTO dto) {
        Playlist playlist = playlistService.findEntityById(dto.getPlaylistId());

        Music music = musicMapper.toEntity(dto);
        music.setPlaylist(playlist);

        Music saved = musicRepository.save(music);
        return musicMapper.toResponseDTO(saved);
    }

    public Page<MusicResponseDTO> findAll(Pageable pageable) {
        return musicRepository.findAll(pageable)
                .map(musicMapper::toResponseDTO);
    }

    public MusicResponseDTO findById(Long id) {
        Music music = findEntityById(id);
        return musicMapper.toResponseDTO(music);
    }

    public MusicResponseDTO update(Long id, MusicRequestDTO dto) {
        Music music = findEntityById(id);

        // Se a playlist informada for diferente, reatribui
        if (!music.getPlaylist().getId().equals(dto.getPlaylistId())) {
            Playlist novaPlaylist = playlistService.findEntityById(dto.getPlaylistId());
            music.setPlaylist(novaPlaylist);
        }

        musicMapper.updateEntityFromDTO(dto, music);
        Music updated = musicRepository.save(music);
        return musicMapper.toResponseDTO(updated);
    }

    public void delete(Long id) {
        Music music = findEntityById(id);
        musicRepository.delete(music);
    }

    private Music findEntityById(Long id) {
        return musicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Música não encontrada com o id: " + id));
    }
}
