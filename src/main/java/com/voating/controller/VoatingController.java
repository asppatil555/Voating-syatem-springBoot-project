package com.voating.controller;


import com.voating.entity.Voatings;
import com.voating.service.VoatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voating")
public class VoatingController {

    @Autowired
    VoatingService voatingService;


    @PostMapping("/add")
    public ResponseEntity<String> addData(@RequestBody Voatings voatings){
        voatingService.saveData(voatings);

        return new ResponseEntity<>("data saved", HttpStatus.CREATED);
    }

    @GetMapping("/getAllData")
    public ResponseEntity<List<Voatings>> getAllData(){
        List<Voatings> voatingsList=voatingService.getAllData();
        return new ResponseEntity<>(voatingsList, HttpStatus.OK);
    }

    @GetMapping("/GetById/{id}")
    public ResponseEntity<Voatings> getById(@PathVariable("id") int id){
        Voatings voat=voatingService.getById(id);
        return new ResponseEntity<>(voat, HttpStatus.OK);

    }

    @DeleteMapping("/deletById/{id}")
    public ResponseEntity<String> deleteById(@PathVariable("id") int id){
        String msg=voatingService.deleteById(id);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @PutMapping("/updateData/{id}")
    public ResponseEntity<Voatings> updateById(@PathVariable("id") int id, @RequestBody Voatings voatings){
        Voatings update=voatingService.updateData(id, voatings);
        return new ResponseEntity<>(update,HttpStatus.OK);
    }


    @GetMapping("/filterByLname")
    public ResponseEntity<List<Voatings>> getByLname(@RequestParam (required = false) String lname){
        List<Voatings> filterList=voatingService.filterByLastName(lname);
        return new ResponseEntity<>(filterList, HttpStatus.OK);

    }
}
