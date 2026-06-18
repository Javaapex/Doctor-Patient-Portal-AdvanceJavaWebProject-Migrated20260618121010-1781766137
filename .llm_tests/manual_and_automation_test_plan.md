**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Successful login for admin user |
| `AdminLoginServlet` | `doPost` method | Unsuccessful login for non-admin user |
| `AdminLogoutServlet` | `doGet` method | Successful logout |
| `Appointment` | Constructor | No errors |
| `Appointment` | Setter/Getter methods | No errors |

### Automated Test Plan

#### Integration/API Checks

*   Verify that the `AdminLoginServlet` and `AdminLogoutServlet` are correctly integrated with the `User` entity.
*   Verify that the `Appointment` class is correctly integrated with the database.

#### Regression Suite

*   Run the unit tests for all classes to ensure that there are no regressions.
*   Verify that the `AdminLoginServlet` and `AdminLogoutServlet` are correctly handling exceptions.
*   Verify that the `Appointment` class is correctly handling edge cases.

### Manual Test Cases

#### Top User Flows

| Test Case | Steps | Expected Result |
| --- | --- | --- |
| Login as Admin | 1. Navigate to the login page. 2. Enter admin credentials. 3. Click the login button. | Successful login and access to admin page |
| Login as Non-Admin | 1. Navigate to the login page. 2. Enter non-admin credentials. 3. Click the login button. | Unsuccessful login and error message |
| Logout as Admin | 1. Navigate to the admin page. 2. Click the logout button. | Successful logout and redirect to login page |
| Create Appointment | 1. Navigate to the appointment page. 2. Enter appointment details. 3. Click the submit button. | Successful appointment creation and redirect to appointment list page |

### Version-Migration Focus

*   Verify that the project is compatible with Java 21.
*   Verify that the project is compatible with the latest versions of the dependencies.
*   Verify that the project is compatible with the latest versions of the databases.
*   Verify that the project is compatible with the latest versions of the browsers.

### Test Data

| Test Case | Test Data |
| --- | --- |
| Login as Admin | admin@gmail.com, admin |
| Login as Non-Admin | non-admin@gmail.com, non-admin |
| Logout as Admin | admin@gmail.com, admin |
| Create Appointment | appointment details |

### Test Environment

*   Java 21
*   Latest versions of dependencies
*   Latest versions of databases
*   Latest versions of browsers