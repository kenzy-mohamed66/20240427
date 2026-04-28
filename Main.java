public class Main {
    public static void main(String[] args) {

        // Create Model
        Employee model = new Employee(1, "kenzy", "kenzykoko2006@gmail.com");

        // Create View
        EmployeeView view = new EmployeeView();

        // Create Controller
        EmployeeController controller = new EmployeeController(model, view);

        // Display initial data
        controller.updateView();

        // Update data
        controller.setEmployeeName("kenzy");
        controller.setEmployeeEmail("kenzykoko2006@gmail.com");

        // Display updated data
        controller.updateView();
    }
}