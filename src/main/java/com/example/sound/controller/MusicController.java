package com.example.sound.controller;

import com.example.sound.dto.MusicRequestDTO;
import com.example.sound.dto.MusicResponseDTO;
import com.example.sound.service.MusicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/musics")
public class MusicController {

    @Autowired
    private MusicService musicService;

    @PostMapping
    public ResponseEntity<MusicResponseDTO> create(@Valid @RequestBody MusicRequestDTO dto) {
        MusicResponseDTO response = musicService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<MusicResponseDTO>> findAll(Pageable pageable) {
        Page<MusicResponseDTO> page = musicService.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusicResponseDTO> findById(@PathVariable Long id) {
        MusicResponseDTO response = musicService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MusicResponseDTO> update(@PathVariable Long id,
                                                     @Valid @RequestBody MusicRequestDTO dto) {
        MusicResponseDTO response = musicService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        musicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
