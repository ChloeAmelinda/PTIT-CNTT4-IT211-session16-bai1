package project.bai1.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class Employee {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private  double salary;
}
