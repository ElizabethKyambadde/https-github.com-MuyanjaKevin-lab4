package rowd.lab4.springboot;

//import lombok.Data;

//@Data
public class User {

    public String LastName;
    public String FirstName;

    public User()
    {

    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getLastName()
    {
        return LastName;
    }

    public String getFirstName()
    {
        return FirstName;
    }

}
