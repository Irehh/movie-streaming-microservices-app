package com.truth.movie_streaming_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
public class MovieStreamingController {
    public static final Logger log = Logger.getLogger(MovieStreamingController.class.getName());
    public static final String VIDEO_DIR = "C:\\Users\\IRECH\\Videos\\";

    @Autowired
    private MovieCatalog movieCatalog;

    @GetMapping("/stream/{videoPath}")
    public ResponseEntity<InputStreamResource> streamVideo(@PathVariable String videoPath) throws FileNotFoundException {
        File file = new File(VIDEO_DIR + videoPath);
        if(file.exists()){
            InputStreamResource inputStreamResource = new InputStreamResource(new FileInputStream(file));
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("video/mp4"))
                    .body(inputStreamResource);

        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stream/with-id/{videoInfoId}")
    public ResponseEntity<InputStreamResource> streamVideoById(@PathVariable Long videoInfoId) throws FileNotFoundException {
    String moviePath = movieCatalog.getMoviePath(videoInfoId);
    log.log(Level.INFO, "Movie Path: {0}", moviePath);
    return streamVideo(moviePath);
    }

    //return simple string of succes endpoint
    @GetMapping("/stream/proof")
    public String proof(){
        return "proof";
    }
}
