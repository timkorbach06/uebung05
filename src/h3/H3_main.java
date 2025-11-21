package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int input = 6279;
		int rest = input;

		int[][] einheiten = { { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 },
				{ 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 } };

		for (int i = 0; i < einheiten[0].length; i++) {

			int wert = einheiten[0][i];

			if (rest >= wert) {
				einheiten[1][i] = rest / wert; 
				rest = rest % wert; 
			}
		}

		System.out.println("Input = " + input);
		System.out.println("Stückzahl:");
		for (int x : einheiten[0])
			System.out.print(x + " ");
		System.out.println();
		for (int y : einheiten[1])
			System.out.print(y + " ");
	}
}
