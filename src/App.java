import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        List<Employee> employees = new ArrayList<>();

        employees.add(new AdministrativeEmployee("A001", "Luis Posada", 3000, 1000));

        employees.add(new SalesEmployee("S001", "Marcos Campos", 2500, 500));

        employees.add(new SupportEmployee("SU01", "Pedro Campos", 1500, 10));

        for (Employee employee: employees) {
            employee.showInformation();
        }
    }
}
