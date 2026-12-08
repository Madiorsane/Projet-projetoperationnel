package sn.unchk.Demo.Repository;
import sn.unchk.Demo.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
