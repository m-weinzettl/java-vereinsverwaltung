import Model.Member;
import Model.Section;
import Model.Verein;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("vereinPU");
        EntityManager em = emf.createEntityManager();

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
                LocalDate.of(1992, 5, 17), waffe);

        myVerein.memberAdd(m_1);
        myVerein.memberAdd(m_2);
        myVerein.memberAdd(m_3);
        myVerein.memberAdd(m_4);

        em.getTransaction().begin();

        em.persist(ball);
        em.persist(waffe);

        em.persist(myVerein);

        em.getTransaction().commit();

        System.out.println("--- Daten erfolgreich in der DB gespeichert! ---");

        Verein dbVerein = em.find(Verein.class, "Testhaus");
        System.out.println("Verein aus DB: " + dbVerein.getVereinName());
        System.out.println("Mitglieder in DB: " + dbVerein.getMemberListe().size());

        em.close();
        emf.close();
    }
}