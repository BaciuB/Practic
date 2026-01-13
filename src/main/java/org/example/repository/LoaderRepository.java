package org.example.repository;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Tribut;
import org.example.model.SponsorGeschenk;
import org.example.model.Ereignis;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class LoaderRepository {

    public List<Tribut> loadtribute() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true);
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());


            InputStream is = LoaderRepository.class
                    .getClassLoader()
                    .getResourceAsStream("data/tributes.json");

            Tribut[] tribute = mapper.readValue(is, Tribut[].class);

            return Arrays.asList(tribute);

        } catch (Exception e) {
            throw new RuntimeException("Eroare la citirea fisierului JSON", e);
        }
    }

    public List<SponsorGeschenk> loadSponsorgeschenke() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true);
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

            InputStream is = LoaderRepository.class
                    .getClassLoader()
                    .getResourceAsStream("data/gifts.json");
            SponsorGeschenk[] geschenke = mapper.readValue(is, SponsorGeschenk[].class);
            return Arrays.asList(geschenke);

        } catch (Exception e) {
            throw new RuntimeException("Eroare la citirea fisierului JSON", e);
        }


    }

    public List<Ereignis> loadEreignisse() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true);
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

            InputStream is = LoaderRepository.class
                    .getClassLoader()
                    .getResourceAsStream("data/events.json");
            Ereignis[] ereignisse = mapper.readValue(is, Ereignis[].class);
            return Arrays.asList(ereignisse);

        } catch (Exception e) {
            throw new RuntimeException("Eroare la citirea fisierului JSON", e);
        }
    }


}
