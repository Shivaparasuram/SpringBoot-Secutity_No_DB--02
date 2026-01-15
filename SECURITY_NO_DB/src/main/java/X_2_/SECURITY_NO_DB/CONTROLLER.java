package X_2_.SECURITY_NO_DB;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.ArrayList;
import java.util.List;

@RestController
public class CONTROLLER {
    public List<STUDENT> students=new ArrayList<>(List.of(
            new STUDENT("AI","Dude !",1),
            new STUDENT("CS","Shariff !",2),
            new STUDENT("EC","Yogesh !",3)
            ));


    @GetMapping("/get")
    public List<STUDENT> fetch(){
        return students;
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(HttpServletRequest httpServletRequest){
        return (CsrfToken) httpServletRequest.getAttribute("_csrf");
    }


    @PostMapping("/insert")
    public STUDENT insert(@RequestBody STUDENT student){
        students.add(student);
        return student;
    }

    @PostMapping("/insertAll")
    public List<STUDENT> insertAll(@RequestBody List<STUDENT> studentList) {
        students.addAll(studentList);   // add all students to your collection
        return studentList;             // return the inserted list
    }


}
