package com.example.helloworld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NonNull;

@Data
@Entity
public class Todo {
    @Id
    @GeneratedValue
    Long  id;
    @NotBlank
    @NotNull
    String title;
    @NotBlank
    @NotNull
    @Size(min=1 , max = 100)
    String description;
  /*  @Pattern(regexp = "^[0-9]{10}")
    Integer phoneNumber;
    @Email*/
    String Email;
    Boolean isCompleted;
}
