package com.mdtom.job.vetOffice.model;

import com.mdtom.job.vetOffice.enums.SpeciesEnum;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pet {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Species is required")
    private SpeciesEnum species;

    @Min(value = 0, message = "Age must be >= 0")
    private Integer age;

    private String ownerName;
}
