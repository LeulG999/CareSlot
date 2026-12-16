package com.leul.careslot.controller;

import com.leul.careslot.dto.SpecialityRequestDto;
import com.leul.careslot.dto.SpecialityResponseDto;
import com.leul.careslot.service.SpecialityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/speciality")
public class SpecialityController {
     private final SpecialityService specialityService;

     public SpecialityController(SpecialityService specialityService){
         this.specialityService=specialityService;
     }

     @PostMapping()
     public ResponseEntity<SpecialityResponseDto> save(@Valid @RequestBody SpecialityRequestDto request){
         SpecialityResponseDto response= specialityService.save(request);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);
     }

     @GetMapping("/{id}")
    public ResponseEntity<SpecialityResponseDto> get(@PathVariable Long id){
         SpecialityResponseDto result=specialityService.getById(id);
         return ResponseEntity.status(HttpStatus.OK).body(result);
     }

    @GetMapping()
    public ResponseEntity<List<SpecialityResponseDto>> getAll(){
         List<SpecialityResponseDto> res= specialityService.getAll();
         return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpecialityResponseDto> update(@PathVariable Long id, @RequestBody SpecialityRequestDto request){
         SpecialityResponseDto result=specialityService.update(request,id);
         return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
         specialityService.deleteById(id);
         return ResponseEntity.noContent().build();
    }


}
