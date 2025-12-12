package TestCase;
public class TestString {

	public static String removeThenAdd(String str, String word) {

	    // Remove the word only if it exists as a whole word
	    String regex = "\\b" + word + "\\b";
	    str = str.replaceAll(regex, "").replaceAll("\\s+", " ").trim();

	    // Add the word at the end
	    if (!str.endsWith(" ")) {
	        str += " ";
	    }

	    return str + word;
	}


//    public static void main(String[] args) {
//
//        String name = "subhash hogale dnyanoba";
//
//        name = removeThenAdd(name, "dnyanoba");
//        System.out.println(name);
//    }
}
