package java002;

public class java028_for {
	
	public static void main(String[] args) {
		
		// 누적된 값이 최초로 15이상일때 까지만 반복문을 수행
				int sum = 0; 
				
				for (int i = 1; i <= 10; i++) {
					sum = sum + i; // sum += i;
				}
				
				System.out.println("sum=" + sum);

	}

}
