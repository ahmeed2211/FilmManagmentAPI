package g2.autorisation.filmmanagmentapi.service;

import g2.autorisation.filmmanagmentapi.model.Film;
import g2.autorisation.filmmanagmentapi.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FilmService {


    @Autowired
    private FilmRepository filmRepository;

    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    public Film addFilm(Film film) {
        return filmRepository.save(film);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
    public List<Film> getFilmByRealisateur(String realisateur) {
        if (realisateur != null) {
            return filmRepository.findByRealisateur(realisateur);
        }
        return filmRepository.findAll();
    }
    public Optional<Film> getFilmByName(String name) {
        return Optional.ofNullable(filmRepository.findByName(name));
    }
    public List<Film> getFilmByGenre(String genre) {
        return filmRepository.findByGenre(genre);
    }
    public List<Film> getFilmByGenreANDReal(String genre, String realistaeur) {
        if (genre != null && realistaeur != null) {
            return filmRepository.findByGenreAndRealisateur(genre, realistaeur);
        } else if (genre != null) {
            return filmRepository.findByGenre(genre);
        } else if (realistaeur != null) {
            return filmRepository.findByRealisateur(realistaeur);
        } else {
            return filmRepository.findAll();
        }
    }
    public List<Film> getFilmsHigherThanRating(float rating) {
        return filmRepository.findByRatingGreaterThan(rating);
    }
    public void deleteAllFilms() {
        filmRepository.deleteAll();
    }


}