package ni.edu.ni.registropaciente.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Patient {

    private  String name;
    private  String surname;
    private LocalDate birthDate;
    private  Boolean intern;
    private String gender;



}
