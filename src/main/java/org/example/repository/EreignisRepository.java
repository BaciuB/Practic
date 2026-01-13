package org.example.repository;
import org.example.model.Ereignis;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class EreignisRepository {
    private final List<Ereignis> ereignisse = new ArrayList<>();

    public List<Ereignis> findAll() {
        return new ArrayList<>(ereignisse);
    }

    public Optional<Ereignis> findById(int id) {
        return ereignisse.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
    }

    public void save(Ereignis e) {
        findById(e.getId()).ifPresent(ereignisse::remove);
        ereignisse.add(e);
    }

    public boolean deleteById(int id) {
        return findById(id).map(ereignisse::remove).orElse(false);
    }

}
