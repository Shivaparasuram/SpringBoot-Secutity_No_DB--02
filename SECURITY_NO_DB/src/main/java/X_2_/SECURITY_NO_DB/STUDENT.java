package X_2_.SECURITY_NO_DB;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class STUDENT
{

    private Integer id;
    private  String name;
    private  String branch;

    public STUDENT(String branch, String name, Integer id) {
        this.branch = branch;
        this.name = name;
        this.id = id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    @Override
    public String toString() {
        return "STUDENT{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                '}';
    }


}
