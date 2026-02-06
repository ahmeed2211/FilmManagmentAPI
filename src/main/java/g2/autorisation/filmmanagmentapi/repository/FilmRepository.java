package g2.autorisation.filmmanagmentapi.repository;

import g2.autorisation.filmmanagmentapi.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByGenre(String genre);
    List<Film> findByGenreAndRealisateur(String genre, String Realisateur);
    List<Film> findByRealisateur(String realisateur);
    Film findByName(String name);
    List<Film> findByRatingGreaterThan(float rating);
}