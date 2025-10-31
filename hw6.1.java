import java.util.Arrays;

public class hw6.1 {
	public static void main(String[] args) {
		System.out.println(isPalidrom("oiuytrtyuiO"));
		System.out.println(kill_repeat("jwfhoihjdofvbfbelfhfhrfrhfhhfhowjklcn"));
		System.out.println(search_first_repeat("qwertyuiop[]asdfghjkl;'zzxcvbnmqwertyuiop"));
		System.out.println(replace_a("kldckmamakmakmakmakmmlNKLNalnd"));
		System.out.println(words_count("wf erg     ertgrt  rtgg sdfsf"));
		System.out.println(eq("AAAAaaa", "aaaAAAA"));
		System.out.println(isValidNumberRus("+7 (999) 123-45-67"));
		System.out.println(allNumbersInString("wiefj 243 hioh 5544 5.86876"));
		System.out.println(validEmail("rakhimkulov2007@gmail.com"));
		System.out.println(priceForProduct("M9 Bayonet " + "\"Кровавая паутина\"", 50.9999));
		System.out.println(splitStringMassive(new String[]{"Она " + "10/10" + ", " + "но " + "она " + "маленький " + "Тёмный " + "Принц"}));
	}
	//-------------------------1--------------------------
	public static boolean isPalidrom(String s) {
		boolean Palidrom = true;
		int len_s = s.length();

		s = s.toLowerCase();

		if (len_s % 2 == 0) {
			for (int i = 0; i < len_s / 2; i++) {
				if (s.charAt(i) != s.charAt(len_s - i - 1)) {
					Palidrom = false;
				}
			}
		} else {
			for (int i = 0; i < (len_s - 1) / 2; i++) {
				if (s.charAt(i) != s.charAt(len_s - i - 1)) {
					Palidrom = false;
				}
			}
		}
		return Palidrom;	
	}
	//-------------------------2--------------------------
	public static String kill_repeat(String s) {
		char[] arr = s.toCharArray();
		String result = "";

		for (char c : arr) {
			if (result.indexOf(c) == -1) {
				result += c;
			}
		}
		return result;	
	}
	//-------------------------3--------------------------
	public static String search_first_repeat(String s) {
		char[] arr = s.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			if (s.indexOf(arr[i]) == s.lastIndexOf(arr[i])) {
				return String.valueOf(arr[i]);
			}
		}
		return "";
	}
	//-------------------------4--------------------------
	public static String replace_a(String s) {
		s = s.replaceAll("a", "@");
		return s;
	}
	//-------------------------5--------------------------
	public static int words_count(String s) {
		while (s.contains("  ")) {
			s = s.replace("  ", " ");
		}
		String[] words = s.split(" ");
		return words.length;
	}
	//-------------------------6--------------------------
	public static boolean eq(String a, String b) {
		return a.equalsIgnoreCase(b);
	}
	//-------------------------7-------------------------
	public static boolean isValidNumberRus(String s) {
		boolean isCorrect = true;
		s = s.replaceAll("[^0-9+]", "");
		if ((s.substring(0,2).equals("+7") && s.length() == 12)) {
			System.out.println(s);
		} else if ((s.charAt(0) == '8' && s.length() == 11)) {
			System.out.println(s);
		} else {
			System.out.println("Phone number is not correct");
			isCorrect = false;
		}
		return isCorrect;
	}
	//-------------------------8-------------------------
	public static String allNumbersInString(String s) {
		int c = 0;                                //счетчик для массива с результатом
		s = s.replaceAll(",", ".");
		while (s.contains("  ")) {
			s = s.replace("  ", " ");
		}
		String[] arr = s.split(" ");
		String[] arr_res = new String[words_count(s)]; // использую свой метод чтобы определить самый оптимальный размер массива
		
		for (int i = 0; i < arr.length; i++) {
			
			if(arr[i].matches("^[1-9\\.,]+$")) {
				arr_res[c] = arr[i];
				c ++;
			}
		}
		return Arrays.toString(arr_res);
	}
	//-------------------------9-------------------------
	public static String killSpaces(String s) {
		while (s.contains("  ")) {
			s = s.replace("  ", " ");
		}
		return s;
	}
	//-------------------------10-------------------------
	public static boolean validEmail(String s) {
		if (s.matches(".*@mail.ru") & s.matches(".*@gmail.com") & s.matches(".+@.+")) {
			return true;
		} else {
			return false;
		}
	}
	//-------------------------11-------------------------
	public static String priceForProduct(String product, double price) {
		String format_price = String.format("%.2f", price);
		String result = "Товар: " + product + ", Цена: " + format_price + " руб.";
		return result;
	}
	//-------------------------12-------------------------
	public static String splitStringMassive(String[] arr) {
		String result = String.join(";", arr);
		return result;
	}
}






















