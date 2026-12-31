package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
	private static final long serialVersionUID = 1L;

	public B3(String s) {
		super(s);
	}

	@Override
	public void foo(String s) throws Exception {
		throw this;
	}

	@Override
	public String getMessage() {
		return s;
	}
}