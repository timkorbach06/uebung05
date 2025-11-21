package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 299, digits = 0;
		int[] a = { 0, 0, 0, 0, 0, 0, 0, 0, 0 };

		if (n == 0) {
			digits = 1;
			a[8] = 0;
		} else {
			int temp = n;
			while (temp > 0) {
				temp /= 10;
				digits++;
			}

			int index = 8;
			temp = n;
			while (temp > 0) {
				a[index] = temp % 10;
				temp = temp / 10;
				index--;
			}
		}

		System.out.println("digits = " + digits);
		System.out.print("a = ");
		for (int x : a) {
			System.out.print(x + " ");
		}
	}
}
