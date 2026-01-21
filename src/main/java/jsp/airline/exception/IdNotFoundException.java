package jsp.airline.exception;

import jsp.airline.entity.Flight;

public class IdNotFoundException extends RuntimeException{
	public IdNotFoundException(String message) {
		super(message);
	}
}

