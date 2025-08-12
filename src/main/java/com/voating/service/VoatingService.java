package com.voating.service;

import com.voating.entity.Voatings;

import java.util.List;

public interface VoatingService {

    String saveData(Voatings voatings);

    List<Voatings> getAllData();


    Voatings getById(int id);

    String deleteById(int id);

    Voatings updateData(int id ,Voatings newVoating);

    List<Voatings> filterByLastName(String lname);
}
