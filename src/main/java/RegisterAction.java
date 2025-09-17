import com.opensymphony.xwork2.Action;
import com.opensymphony.xwork2.ActionSupport;

import java.util.List;

public class RegisterAction extends ActionSupport {
    String firstName;
    String lastName;
    String gender;
    Integer age;
    String email;
    String address;
    String selectColor;
    List<String> colors;

    public String execute(){
        System.out.println("execute() method called");
        return SUCCESS;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSelectColor() {
        return selectColor;
    }

    public void setSelectColor(String selectColor) {
        this.selectColor = selectColor;
    }

    public List<String> getColors() {
        return colors;
    }

    public void setColors(List<String> colors) {
        this.colors = colors;
    }
    //    public void validate(){
//        if (firstName.equals("")){
//            addFieldError("firstName" , "first name is required");
//        }
//
//        if (lastName.equals("")){
//            addFieldError("lastName" , "last name is required");
//        }
//
//        if (gender == ""){
//            addFieldError("gender" , "gender is required");
//        }
//
//        if (age == null){
//            addFieldError("age" , "age  is required");
//        } else if (age < 18) {
//            addFieldError("age", "age should be above 18");
//
//        }
//
//        if (email.equals("")){
//            addFieldError("email", "email is requird ");
//        }


   // }
}
