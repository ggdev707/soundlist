package com.example.sound.controller;

import com.example.sound.dto.PlaylistRequestDTO;
import com.example.sound.dto.PlaylistResponseDTO;
import com.example.sound.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping
    public ResponseEntity<PlaylistResponseDTO> create(@Valid @RequestBody PlaylistRequestDTO dto) {
        PlaylistResponseDTO response = playlistService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<PlaylistResponseDTO>> findAll(Pageable pageable) {
        Page<PlaylistResponseDTO> page = playlistService.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlaylistResponseDTO> findById(@PathVariable Long id) {
        PlaylistResponseDTO response = playlistService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlaylistResponseDTO> update(@PathVariable Long id,
                                                        @Valid @RequestBody PlaylistRequestDTO dto) {
        PlaylistResponseDTO response = playlistService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        playlistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
