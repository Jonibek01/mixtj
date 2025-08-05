package uz.app.mixtj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mixtj.entities.News;

public interface NewsRepository extends JpaRepository<News, Long> {
}
