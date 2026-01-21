package jsp.airline.exception;

public class MissingInformationException extends RuntimeException
{
	public MissingInformationException(String message)
	{
		super(message);
	}
}
