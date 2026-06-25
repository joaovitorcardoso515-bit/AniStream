package com.anistream.backend.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.anistream.backend.entity.Anime;
import com.anistream.backend.repository.AnimeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnimeService{

    private final AnimeRepository animeRepository;
    public List<Anime> listarAnime()
    {
        return animeRepository.findAll();
    }

    public Anime criarAnime(Anime anime)

    {
        return animeRepository.save(anime);
    }
    public Optional<Anime> buscarAnime(Long id){
        return animeRepository.findById(id);
    }
    public void deletarAnime(Long id){
        animeRepository.deleteById(id);
    }
    public Anime atualizarAnime(Long id, Anime animeAtualizado) {

        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Anime não encontrado"));

        anime.setTitulo(animeAtualizado.getTitulo());
        anime.setDescricao(animeAtualizado.getDescricao());
        anime.setGenero(animeAtualizado.getGenero());
        anime.setAno(animeAtualizado.getAno());

        return animeRepository.save(anime);
    }
}
