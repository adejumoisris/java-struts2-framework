public class HelloAction {
    private String firstName;

    public String execute() {
        firstName = "Idris";  // hardcoded for demo
        return "success";
    }

    public String getFirstName() {
        return firstName;
    }
}
