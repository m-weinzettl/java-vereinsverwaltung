import Model.Member;
import Model.Section;
import Model.Verein;

import java.time.LocalDate;

class Main {
    public static void main(String[] args) {
        Verein myVerein = new Verein("Testhaus");
        Section ball = new Section("Ball");
        Section waffe = new Section("Waffe");

        Member m_1 = new Member(123, "Lutscher", "Martin",
                LocalDate.of(2012, 1, 20), ball);

        Member m_2 = new Member(124, "Huber", "Gustl",
                LocalDate.of(1991, 4, 9), waffe);

        Member m_3 = new Member(125, "Palus", "Lisl",
                LocalDate.of(2007, 4, 12), waffe);

        Member m_4 = new Member(126, "Me", "Touch",
                LocalDate.of(1992,5,17), waffe);

        System.out.println("Verein: " + myVerein.vereinName());
        System.out.println("--- Mitglieder aufnehmen ---");
        myVerein.memberAdd(m_1);
        myVerein.memberAdd(m_2);
        myVerein.memberAdd(m_3);
        myVerein.memberAdd(m_4);

        System.out.println(myVerein.memberListe());

        myVerein.memberRemove(124);

        System.out.println("-------- Starte Beitragseinzug --------");
        myVerein.contribution();

    }
}