import java.util.Date;

public class EmployeeBuilder {

    private Employee employee;

    public EmployeeBuilder() {
        this.employee = new Employee();
    }

    public Employee build() {
        if (employee.getId() == 0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        if (employee.getFullName().equals("")) {
            throw new IllegalArgumentException("Invalid full name");
        }
        return employee;
    }

    public EmployeeBuilder setId(int id) {
        employee.setId(id);
        return this;
    }

    public EmployeeBuilder setFullName(String fullName) {
        employee.setFullName(fullName);
        return this;
    }

    public EmployeeBuilder setBirthDate(Date birthDate) {
        employee.setBirthDate(birthDate);
        return this;
    }

    public EmployeeBuilder setMotherName(String motherName) {
        employee.setMotherName(motherName);
        return this;
    }

    public EmployeeBuilder setFatherName(String fatherName) {
        employee.setFatherName(fatherName);
        return this;
    }

    public EmployeeBuilder setSsn(String ssn) {
        employee.setSsn(ssn);
        return this;
    }

    public EmployeeBuilder setDocumentId(String documentId) {
        employee.setDocumentId(documentId);
        return this;
    }

    public EmployeeBuilder setPreviousCompany(String previousCompany) {
        employee.setPreviousCompany(previousCompany);
        return this;
    }

    public EmployeeBuilder setStreet(String street) {
        employee.setStreet(street);
        return this;
    }

    public EmployeeBuilder setNumber(int number) {
        employee.setNumber(number);
        return this;
    }

    public EmployeeBuilder setComplement(String complement) {
        employee.setComplement(complement);
        return this;
    }

    public EmployeeBuilder setNeighborhood(String neighborhood) {
        employee.setNeighborhood(neighborhood);
        return this;
    }

    public EmployeeBuilder setCity(String city) {
        employee.setCity(city);
        return this;
    }

    public EmployeeBuilder setState(String state) {
        employee.setState(state);
        return this;
    }

    public EmployeeBuilder setZipCode(String zipCode) {
        employee.setZipCode(zipCode);
        return this;
    }

    public EmployeeBuilder setEmail(String email) {
        employee.setEmail(email);
        return this;
    }

    public EmployeeBuilder setPhone(String phone) {
        employee.setPhone(phone);
        return this;
    }
}
