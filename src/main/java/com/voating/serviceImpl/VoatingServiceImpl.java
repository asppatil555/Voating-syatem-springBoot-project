package com.voating.serviceImpl;

import com.voating.entity.Voatings;
import com.voating.repository.VoatingRepository;
import com.voating.service.VoatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VoatingServiceImpl implements VoatingService {
    @Autowired
    VoatingRepository voatingRepository;

    @Override
    public String saveData(Voatings voatings) {
      Voatings v=  voatingRepository.save(voatings);



        return "Data saved";
    }

    @Override
    public List<Voatings> getAllData() {
        List<Voatings> voatList=voatingRepository.findAll();
       return voatList;
    }

    @Override
    public Voatings getById(int id) {
       Voatings voatings= voatingRepository.findById(id).orElseThrow(()->new NullPointerException("id does not found"));


        return voatings;
    }

    @Override
    public String deleteById(int id) {
        voatingRepository.deleteById(id);
        return "Data Deleted successfully";
    }

    @Override
    public Voatings updateData(int id, Voatings newVoating) {

        Voatings voatings=voatingRepository.findById(id).orElseThrow(()->new NullPointerException("id does not found"));
        voatings.setFname(newVoating.getFname());
        voatings.setLname(newVoating.getLname());
        voatings.setAge(newVoating.getAge());
        voatings.setGender(newVoating.getGender());
        Voatings savenew=voatingRepository.save(newVoating);

        return savenew;
    }

    @Override
    public List<Voatings> filterByLastName(String lname) {
        List<Voatings> getList=voatingRepository.findAll();
        List<Voatings> Filter=getList.stream().filter(voatings -> voatings.getLname().equalsIgnoreCase(lname)).collect(Collectors.toList());
        return Filter;
    }
}
