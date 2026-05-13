package java002;

public class Java030_for {

	public static void main(String[] args) {
		int odd = 0; // 홀수누적
		int even = 0; // 짝수누적
		
		for (int i =1; o <= 10; i++) {
			//i변수의 값
			if ( i % 2 == 1) {
				odd = odd +i;
			}else {
				even = even +i;
			}
		}
		
		System.out.printf("홀수누적:%d\n", odd);
		System.out.printf("짝수누적:%d\n", even);
	}

}
