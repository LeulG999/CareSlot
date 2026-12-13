package com.leul.careslot.service;

import com.leul.careslot.domain.Speciality;
import com.leul.careslot.dto.SpecialityRequestDto;
import com.leul.careslot.dto.SpecialityResponseDto;
import com.leul.careslot.repository.SpecialityRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class SpecialityService {
     private final SpecialityRepository specialityRepository;

      public SpecialityService(SpecialityRepository specialityRepository){
         this.specialityRepository=specialityRepository;
     }

     public SpecialityResponseDto save(SpecialityRequestDto request){
          if(specialityRepository.existsByName(request.name())){
              throw new IllegalArgumentException(request.name()+ "speciality already exist");
          }
         Speciality speciality=new Speciality(request.name(), request.description());
          Speciality saved=specialityRepository.save(speciality);
          return new SpecialityResponseDto(saved.getId(),saved.getName(),saved.getDescription());

     }

     public SpecialityResponseDto getById(Long id){
          Speciality speciality= specialityRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found"));
          return new SpecialityResponseDto(speciality.getId(),speciality.getName(),speciality.getDescription());
      }

     public List<SpecialityResponseDto> getAll(){
          return specialityRepository.findAll().stream().map(speciality ->toResponseDto(speciality)).toList();
     }

     private SpecialityResponseDto toResponseDto(Speciality speciality){
          return new SpecialityResponseDto(speciality.getId(),speciality.getName(),speciality.getDescription());
     }

     public SpecialityResponseDto update(SpecialityRequestDto request,Long id){
          Speciality speciality=specialityRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Not found"));
          speciality.setName(request.name());
          speciality.setDescription(request.description());
          Speciality saved=specialityRepository.save(speciality);
          return toResponseDto(saved);
     }

     public void deleteById(Long id){
          Speciality speciality=specialityRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Not found"));
          specialityRepository.delete(speciality);
     }

}

