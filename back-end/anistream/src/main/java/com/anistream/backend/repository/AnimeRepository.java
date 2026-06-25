package com.anistream.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.anistream.backend.entity.Anime;
public interface AnimeRepository extends JpaRepository<Anime,Long>{

}