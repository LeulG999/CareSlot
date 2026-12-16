package com.leul.careslot.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SpecialityRequestDto(@NotBlank(message="name field can not be blank") @Size(max=100,message="name must be at most 100 characters ") String name, @NotBlank(message = "description field can not be blank") @Size(max = 255, message = "description must be at most 255 characters") String description ) {


}
