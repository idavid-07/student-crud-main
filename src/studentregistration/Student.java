package studentregistration;

/**
 * Immutable data holder for one student record.
 * A record is used so a row in the table can never be changed
 * accidentally; editing replaces the whole object in the list.
 */
public record Student(int id, String name, int age, String email, String phone) {
}