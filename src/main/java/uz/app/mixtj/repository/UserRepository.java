package uz.app.mixtj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmailAndPassword(String email, String password);
    @Query("SELECT u FROM User u WHERE u.email = :email ")
    Optional<User> findByEmail(String email);
}
