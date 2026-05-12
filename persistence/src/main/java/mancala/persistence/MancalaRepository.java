package mancala.persistence;

import mancala.domain.IMancala;

import java.util.HashMap;

public class MancalaRepository implements IMancalaRepository{
    HashMap<String, IMancala> repository;

    public MancalaRepository() {
        this.repository = new HashMap<>();
    }

    @Override
    public void save(String key, IMancala game) {
        repository.put(key, game);
    }

    @Override
    public IMancala get(String key) {
        return repository.get(key);
    }
}
