package uz.app.mixtj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mixtj.entities.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
