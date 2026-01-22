package org.com.ex.service;

import org.com.ex.model.MovieDetails;
import org.com.ex.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieServiceImpl {

    @Autowired
    MovieRepository movieRepository;

    public MovieDetails getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Movie not found with id: " + id
                ));
    }

    public List<MovieDetails> getMoviesList(){
        List<MovieDetails> movieDetailsList = new ArrayList<>();
        movieRepository.findAll().forEach(movieDetailsList::add);
        return movieDetailsList;
    }

    public MovieDetails addMovies(MovieDetails movieDetails){
        movieRepository.save(movieDetails);
        return movieDetails;
    }

    public Page<MovieDetails> getMoviesByPage(int page) {
        PageRequest pageRequest = PageRequest.of(page, 2); // 2 items per page
        return movieRepository.findAll(pageRequest);
    }



}
