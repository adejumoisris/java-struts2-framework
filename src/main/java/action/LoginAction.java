package action;

import com.opensymphony.xwork2.ActionSupport;
import dao.LoginDao;
import pojo.LoginInfo;

public class LoginAction extends ActionSupport {
    String userName;
    String password;

    public String execute() {
        String statusCode = "";
        System.out.println("execute() method called");
        boolean isUserValid = LoginDao.isUserValid(new LoginInfo(userName, password));
        if (isUserValid) {
            statusCode = "success";
            System.out.println("Trying login: " + userName + " / " + password);
        } else {
            statusCode = "input";
        }
        return statusCode;

    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
