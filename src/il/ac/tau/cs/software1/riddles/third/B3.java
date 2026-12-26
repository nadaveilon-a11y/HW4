package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3{

    private String message;

    public B3(String string) {
        super(string);
        message = string;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public void foo(String s) throws B3{
		if (s.equals(message)){
			throw new B3(message);
		}
	}
	
}