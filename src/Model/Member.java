package Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "member")
public class Member {

    @Id
    @Column(name = "member_id")
    private int memberId;
    @Column(name = "member_last_name")
    private String memberLastName;
    @Column(name = "member_first_name")
    private String memberFirstName;
    @Column(name = "member_birthdate")
    private LocalDate memberBirthDate;

    @ManyToOne
    @JoinColumn(name = "section_name")
    private Section section;

    public Member() {
    }

    public Member(int memberId, String memberLastName, String memberFirstName, LocalDate memberBirthDate, Section section) {
        this.memberId = memberId;
        this.memberLastName = memberLastName;
        this.memberFirstName = memberFirstName;
        this.memberBirthDate = memberBirthDate;
        this.section = section;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberLastName() {
        return memberLastName;
    }

    public void setMemberLastName(String memberLastName) {
        this.memberLastName = memberLastName;
    }

    public String getMemberFirstName() {
        return memberFirstName;
    }

    public void setMemberFirstName(String memberFirstName) {
        this.memberFirstName = memberFirstName;
    }

    public LocalDate getMemberBirthDate() {
        return memberBirthDate;
    }

    public void setMemberBirthDate(LocalDate memberBirthDate) {
        this.memberBirthDate = memberBirthDate;
    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
        this.section = section;
    }
}