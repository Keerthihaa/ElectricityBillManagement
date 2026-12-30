
class InvalidCustomerException extends Exception {
    public InvalidCustomerException(String message) {
        super(message);
    }
}

class DuplicateCustomerException extends Exception {
    public DuplicateCustomerException(String message) {
        super(message);
    }
}

class CustomerNotFoundException extends Exception {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}

class BillNotFoundException extends Exception {
    public BillNotFoundException(String message) {
        super(message);
    }
}

class BillAlreadyExistsException extends Exception {
    public BillAlreadyExistsException(String message) {
        super(message);
    }
}
