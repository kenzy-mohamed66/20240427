public class EmployeeController {
    private Employee model;
    private EmployeeView view;

    public EmployeeController(Employee model, EmployeeView view) {
        this.model = model;
        this.view = view;
    }

    // Setters (update data)
    public void setEmployeeName(String name) {
        model.setName(name);
    }

    public void setEmployeeEmail(String email) {
        model.setEmail(email);
    }

    // Getters
    public int getEmployeeId() {
        return model.getId();
    }

    public String getEmployeeName() {
        return model.getName();
    }

    public String getEmployeeEmail() {
        return model.getEmail();
    }

    // Display data
    public void updateView() {
        view.printEmployeeDetails(
                model.getId(),
                model.getName(),
                model.getEmail()
        );
    }
}