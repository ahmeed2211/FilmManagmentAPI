package g2.autorisation.filmmanagmentapi.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import g2.autorisation.filmmanagmentapi.model.Film;
import g2.autorisation.filmmanagmentapi.service.FilmService;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/films")

public class FilmController {
    @Autowired
    private FilmService filmService;
    private Film film;

    @GetMapping
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
   @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        Optional<Film> film = filmService.getFilmById(id);
        return film.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<Optional<Film>> getFilmByName(@PathVariable String name) {
        Optional<Optional<Film>> film = Optional.ofNullable(filmService.getFilmByName(name));
        return film.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Film>> getFilmsByGenre(@PathVariable String genre) {
        List<Film> films = filmService.getFilmByGenre(genre);
        if (films.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(films);
    }
    @GetMapping("/realisateur/{nomrealisateur}")
    public ResponseEntity<List<Film>> getFilmsByRealisateur(@PathVariable String nomrealisateur) {
        List<Film> films = filmService.getFilmByRealisateur(nomrealisateur);
        if (films.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(films);
    }
    @GetMapping("/{genre}/{realisateur}")
    public List<Film> chercherpargenreetrealisateur(@PathVariable String genre, @PathVariable String realisateur) {
        return filmService.getFilmByGenreANDReal(genre, realisateur);
    }
    @GetMapping("/rating/{num}")
    public List<Film> gethigherratingthan(@PathVariable float num){
        return filmService.getFilmsHigherThanRating(num);
    }

    @PostMapping("/addFilm")
    public Film addFilm(@RequestBody Film film) {
        return filmService.addFilm(film);
    }
    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        filmService.deleteFilm(id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/name/{name}")
    public ResponseEntity<Void> deleteFilmByName(@PathVariable String name) {
        Optional<Film> films = filmService.getFilmByName(name);
        if (films.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        filmService.deleteFilm(films.get().getId());
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id, @RequestBody Film film) {
        Optional<Film> existFilm = filmService.getFilmById(id);
        if (existFilm.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        film.setId(id);
        Film updatedFilm = filmService.addFilm(film);
        return ResponseEntity.ok(updatedFilm);
    }

    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAllFilms() {
        filmService.deleteAllFilms();
        return ResponseEntity.noContent().build();
    }


}


