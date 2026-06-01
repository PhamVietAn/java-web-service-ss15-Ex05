package rikkei.edu.ex05.repository;

import org.springframework.stereotype.Repository;
import rikkei.edu.ex05.model.entity.AppUser;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private final Map<String, AppUser> users = new ConcurrentHashMap<>();

    public boolean existsByUsername(String username) {
        return users.containsKey(username);
    }

    public AppUser save(AppUser user) {
        users.put(user.getUsername(), user);
        return user;
    }

    public Optional<AppUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}