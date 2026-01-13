package org.example.repository;

import org.example.model.Tribut;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TributRepository {
    private final List<Tribut> tributes = new ArrayList<>();

    public List<Tribut> findAll() {
        return new ArrayList<>(tributes);
    }
    public Optional<Tribut> findById(int id) {
        return tributes.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }
    public void save(Tribut t) {
        findById(t.getId()).ifPresent(tributes::remove);
        tributes.add(t);
    }
    public boolean deleteById(int id) {
        return findById(id).map(tributes::remove).orElse(false);
    }

}