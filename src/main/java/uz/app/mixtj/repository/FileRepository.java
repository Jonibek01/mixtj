package uz.app.mixtj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.mixtj.entities.File;

public interface FileRepository extends JpaRepository<File, Long> {
}
