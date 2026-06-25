package com.anistream.backend.controller;
import com.anistream.backend.service.AnimeService;
import java.util.List;
import java.util.Optional;


import com.anistream.backend.entity.Anime;
import com.anistream.backend.repository.AnimeRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/animes")
@RequiredArgsConstructor
@Validated

public class AnimeController{

    private final AnimeService animeService;

    @GetMapping
    public List<Anime> listarAnime(){
        return animeService.listarAnime();
    }

    @PostMapping
    public Anime criarAnime(@RequestBody Anime anime) {
        return animeService.criarAnime(anime);

    }
    @GetMapping("/{id}")
    public Optional<Anime> buscarAnime(@PathVariable Long id) {
       return animeService.buscarAnime(id);
    }

    @DeleteMapping("/{id}")
    public void deletarAnime(@PathVariable Long id) {
        animeService.deletarAnime(id);
    }

    @PutMapping("/{id}")
    public Anime atualizarAnime(@PathVariable Long id,@RequestBody Anime animeAtualizado){
        return animeService.atualizarAnime(id,animeAtualizado);
    }
}