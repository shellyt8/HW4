package il.ac.tau.cs.software1.riddles.second;

public class B2 {
	public A2 getA(int num) {
        return new A2() {
            @Override
            public String foo(String str) {
                if (str == null) {
                    return null;
                }
                int len = str.length() / (num + 1);
                return str.substring(0, len);
            }
        };
    }
}
