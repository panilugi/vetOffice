package com.mdtom.job.vetOffice.enums;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.mdtom.job.vetOffice.enums.deserializers.SpeciesEnumDeserializer;

@JsonDeserialize(using = SpeciesEnumDeserializer.class)
public enum SpeciesEnum {
    DOG,
    CAT,
    RABBIT
}
