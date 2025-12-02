import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeBuilderTest {

    @Test
    void shouldThrowExceptionForEmployeeWithoutId() {
        try {
            EmployeeBuilder builder = new EmployeeBuilder();
            Employee employee = builder
                    .setFullName("John Doe")
                    .setEmail("john@company.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid ID", e.getMessage());
        }
    }

    @Test
    void shouldThrowExceptionForEmployeeWithoutFullName() {
        try {
            EmployeeBuilder builder = new EmployeeBuilder();
            Employee employee = builder
                    .setId(10)
                    .setEmail("john@company.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid full name", e.getMessage());
        }
    }

    @Test
    void shouldReturnValidEmployee() {
        EmployeeBuilder builder = new EmployeeBuilder();
        Employee employee = builder
                .setId(10)
                .setFullName("John Doe")
                .setEmail("john@company.com")
                .build();

        assertNotNull(employee);
    }
}
