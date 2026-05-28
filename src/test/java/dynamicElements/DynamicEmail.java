package dynamicElements;

import java.util.Date;

public class DynamicEmail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		Date date =new Date();
		String dateString= date.toString();
		String timestamp= dateString.replaceAll(" ", "").replaceAll("\\:", "");
		String emailWithTime= timestamp+"@gmail.com";
		System.out.println(emailWithTime);

	}

}
