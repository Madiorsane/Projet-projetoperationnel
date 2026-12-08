package sn.unchk.Demo.DTO;

import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.UniqueElements;

public record CreateClientDTO(
        @NotNull(message = "Le prénom est obligatoire")
        String firstname,

        String lastname,

        @Email
        @UniqueElements
        String email
) {}
