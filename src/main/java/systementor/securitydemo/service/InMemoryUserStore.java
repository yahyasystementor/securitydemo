package systementor.securitydemo.service;

import org.springframework.stereotype.Service;
import systementor.securitydemo.model.AppUser;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InMemoryUserStore {

    private final List<AppUser> users = new ArrayList<>();

    public void addUser(AppUser user) {
        users.add(user);
    }

    public Optional<AppUser> findByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }


    public boolean existsByUsername(String username) {
        return users.stream().anyMatch(user -> user.getUsername().equals(username));
    }


}
