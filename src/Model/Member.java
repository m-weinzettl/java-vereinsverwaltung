package Model;

public record Member(
        int memberId,
        String memberLastName,
        String memberFirstName,
        java.time.LocalDate memberBirthDate,
        Section section
) {}