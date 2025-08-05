package uz.app.mixtj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mixtj.entities.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {
}
