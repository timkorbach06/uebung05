package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] myArray = { 22, 5, 6, 290, 66 };

		for (int value : myArray) {
			System.out.print(value + " ");
		}

		for (int i = 0; i < myArray.length / 2; i++) {
			int temp = myArray[i];
			myArray[i] = myArray[myArray.length - 1 - i];
			myArray[myArray.length - 1 - i] = temp;
		}

		for (int value : myArray) {
			System.out.print(value + " ");
		}
	}

}
