package com.leul.careslot.service;

import com.leul.careslot.domain.Speciality;
import com.leul.careslot.dto.SpecialityRequestDto;
import com.leul.careslot.dto.SpecialityResponseDto;
import com.leul.careslot.exception.DuplicateException;
import com.leul.careslot.exception.NotFoundException;
import com.leul.careslot.repository.SpecialityRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SpecialityService {
     private final SpecialityRepository specialityRepository;

      public SpecialityService(SpecialityRepository specialityRepository){
         this.specialityRepository=specialityRepository;
     }

     public SpecialityResponseDto save(SpecialityRequestDto request){
          if(specialityRepository.existsByName(request.name())){
              throw new DuplicateException(request.name()+" already exist");
          }
         Speciality speciality=new Speciality(request.name(), request.description());
          Speciality saved=specialityRepository.save(speciality);
          return toResponseDto(saved);

     }

     public SpecialityResponseDto getById(Long id){
          Speciality speciality= findOrThrow(id);
          return toResponseDto(speciality);
      }

     public List<SpecialityResponseDto> getAll(){
          return specialityRepository.findAll().stream().map(speciality ->toResponseDto(speciality)).toList();
     }

     private SpecialityResponseDto toResponseDto(Speciality speciality){
          return new SpecialityResponseDto(speciality.getId(),speciality.getName(),speciality.getDescription());
     }

     private Speciality findOrThrow(Long id){
         return specialityRepository.findById(id).orElseThrow(()->new NotFoundException("This "+id+" is not found"));
      }

     public SpecialityResponseDto update(SpecialityRequestDto request,Long id){
          Speciality speciality=findOrThrow(id);
          speciality.setName(request.name());
          speciality.setDescription(request.description());
          Speciality saved=specialityRepository.save(speciality);
          return toResponseDto(saved);
     }

     public void deleteById(Long id){
          Speciality speciality=findOrThrow(id);
          specialityRepository.delete(speciality);
     }

}

