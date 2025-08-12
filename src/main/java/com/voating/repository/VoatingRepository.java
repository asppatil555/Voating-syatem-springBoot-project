package com.voating.repository;

import com.voating.entity.Voatings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoatingRepository extends JpaRepository<Voatings, Integer> {
}
