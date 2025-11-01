package net.javaguides.springboot.repository;

import net.javaguides.springboot.entity.WikiMediaDatabase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WikimediaDataRepo extends JpaRepository<WikiMediaDatabase , Long> {

}
