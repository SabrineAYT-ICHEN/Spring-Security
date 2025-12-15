package com.estn.gc_tp1.repositories;
import com.estn.gc_tp1.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
 public List<Client> findClientByNomContains(String name);
}
