package Model;

import jakarta.persistence.*;

@Entity
@Table(name = "section")
public class Section {

    @Id
    private String sectionName;

    public Section() {
    }

    public Section(String sectionName) {
        this.sectionName = sectionName;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }
}