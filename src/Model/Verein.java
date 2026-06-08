package Model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

@Entity
@Table(name = "verein")
public class Verein {

    @Id
    @Column(name = "verein_name")
    private String vereinName;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "verein_name")
    private List<Member> memberListe;

    public Verein() {
    }

    public Verein(String vereinName) {
        this.vereinName = vereinName;
        this.memberListe = new LinkedList<>();
    }

    public String getVereinName() {
        return vereinName;
    }

    public void setVereinName(String vereinName) {
        this.vereinName = vereinName;
    }

    public List<Member> getMemberListe() {
        return memberListe;
    }

    public void setMemberListe(List<Member> memberListe) {
        this.memberListe = memberListe;
    }

    public void memberAdd(Member newMember) {
        for (Member m : memberListe) {
            if (m.getMemberId() == newMember.getMemberId()) {
                System.out.println("Fehler: ID " + newMember.getMemberId() + " existiert bereits.");
                return;
            }
        }

        LocalDate dateBorder = LocalDate.now().minusYears(18);

        if (newMember.getMemberBirthDate().isAfter(dateBorder)) {
            System.out.println("Fehler: Mitglied muss mindestens 18 Jahre alt sein.");
            return;
        }
        memberListe.add(newMember);
        System.out.println(newMember.getMemberFirstName() + " " + newMember.getMemberLastName() + " wurde aufgenommen.");
    }

    public void memberRemove(int memberID) {
        boolean removed = memberListe.removeIf(member -> member.getMemberId() == memberID);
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
            System.out.println("Ziehe " + contribution + "€ von " + member.getMemberFirstName() + " "
                    + member.getMemberLastName() + " (ID: " + member.getMemberId() + ") ein.");
        }
        System.out.println("Beitragseinzug abgeschlossen. Gesamtbetrag: " + (memberListe.size() * contribution) + "€");
    }
}