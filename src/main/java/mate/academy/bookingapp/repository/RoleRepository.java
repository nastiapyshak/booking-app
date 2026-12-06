package mate.academy.bookingapp.repository;

import java.util.Optional;
import mate.academy.bookingapp.model.Role;
import mate.academy.bookingapp.model.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findRoleByName(RoleName name);
}
