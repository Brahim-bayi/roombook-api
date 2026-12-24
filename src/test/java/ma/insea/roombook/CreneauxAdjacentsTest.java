package ma.insea.roombook;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CreneauxAdjacentsTest {
    /** Une réservation qui se termine quand la suivante commence est acceptée. */
    @Test
    void accepteUnCreneauJusteAvant() {
        ServiceReservation service = new ServiceReservation();
        Salle salle12 = new Salle("Salle 12", 40);
        LocalDateTime neufHeures = LocalDateTime.of(2026, 12, 14, 9, 0);
        service.reserver(salle12, "Amine", neufHeures, neufHeures.plusHours(2), 30);
        service.reserver(salle12, "Salma", neufHeures.minusHours(1), neufHeures, 10);
        assertEquals(2, service.nombreDeReservations());
    }
}
