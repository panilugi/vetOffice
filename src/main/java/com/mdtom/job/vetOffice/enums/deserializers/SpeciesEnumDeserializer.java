package com.mdtom.job.vetOffice.enums.deserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.mdtom.job.vetOffice.enums.SpeciesEnum;
import com.mdtom.job.vetOffice.exception.InvalidSpeciesException;

import java.io.IOException;

public class SpeciesEnumDeserializer extends JsonDeserializer<SpeciesEnum> {
    @Override
    public SpeciesEnum deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String value = p.getText().toUpperCase();
        try {
            return SpeciesEnum.valueOf(value);
        } catch (IllegalArgumentException e) {
            throw new InvalidSpeciesException(value);
        }
    }


}
