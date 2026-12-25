package lms.service;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

public class Repository<T> {
    private final Map<String, T> store = new LinkedHashMap<>(); // keeps insertion order
    private final Function<T, String> idOf;

    public Repository(Function<T, String> idOf) {
        this.idOf = idOf;
    }

    public void add(T entity) {
        String id = idOf.apply(entity);
        if (store.containsKey(id)) {
            throw new IllegalArgumentException("An entry with id '" + id + "' already exists");
        }
        store.put(id, entity);
    }

    /** Optional says honestly: the answer might be "nothing". */
    public Optional<T> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public boolean exists(String id) {
        return store.containsKey(id);
    }

    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    /** Streams: describe WHAT you want (filter), not HOW to loop. */
    public List<T> search(Predicate<T> condition) {
        return store.values().stream().filter(condition).toList();
    }

    public int size() {
        return store.size();
    }
}