package com.truth.movie_catalog.controller;

import com.truth.movie_catalog.model.MovieInfoRepository;
import com.truth.movie_catalog.model.Movieinfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovieInfoController {
    @Autowired
    private MovieInfoRepository repository;

    @PostMapping("/movie-info/save")
    public List<Movieinfo> saveAll(@RequestBody List<Movieinfo> movieinfoList) {
        return  repository.saveAll(movieinfoList);
    }

    @GetMapping("/movie-info/list")
    public List<Movieinfo> getAll() {
        return repository.findAll();
    }

    @GetMapping("/movie-info/find-path-by-id/{movieInfoId}")
    public String findPathById(@PathVariable Long movieInfoId){
        var videoInfoOptional = repository.findById(movieInfoId);
        return videoInfoOptional.map(Movieinfo::getPath).orElse(null);
    }
}

