package loopStatement;

public class JumpingStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 1; i <= 10; i++) {
			if (i%2==0) {
				//break;
				continue;
			}
			System.out.println(i);
		}
	}

}
