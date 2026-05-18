package Model;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public record Verein(String vereinName, List<Member> memberListe) {

    public Verein(String vereinName) {
        this(vereinName, new LinkedList<>());
    }

    public void memberAdd(Member newMember) {
        for (Member m : memberListe) {
            if (m.memberId() == newMember.memberId()) {
                System.out.println("Fehler: ID " + newMember.memberId() + " existiert bereits.");
                return;
            }
        }

        LocalDate dateBorder = LocalDate.now().minusYears(18);

        if (newMember.memberBirthDate().isAfter(dateBorder)) {
            System.out.println("Fehler: Mitglied muss mindestens 18 Jahre alt sein.");
            return;
        }
        memberListe.add(newMember);
        System.out.println(newMember.memberFirstName() + " " + newMember.memberLastName() + " wurde aufgenommen.");
    }

    public void memberRemove(int memberID) {
        boolean removed = memberListe.removeIf(member -> member.memberId() == memberID);
        if (removed) {
            System.out.println("Mitglied mit ID " + memberID + " wurde erfolgreich entfernt.");
        } else {
            System.out.println("Fehler: Mitglied mit ID " + memberID + " wurde nicht gefunden.");
        }
    }

    public void contribution() {
        double contribution = 50.00;
        System.out.println("Beitragseinzug für den Verein " + vereinName + " wird gestartet...");
        for (Member member : memberListe) {
            System.out.println("Ziehe " + contribution + "€ von " + member.memberFirstName() + " "
                    + member.memberLastName() + " (ID: " + member.memberId() + ") ein.");
        }
        System.out.println("Beitragseinzug abgeschlossen. Gesamtbetrag: " + (memberListe.size() * contribution) + "€");

    }
}