package com.leul.careslot.repository;

import com.leul.careslot.domain.Speciality;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpecialityRepository extends JpaRepository<Speciality,Long> {
   boolean existsByName(String name);
}
