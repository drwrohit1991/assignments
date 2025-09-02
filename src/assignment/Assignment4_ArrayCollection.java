package assignment;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Assignment4_ArrayCollection {

	public static void main(String[] args) {
		// Create Lists with area of top 5 largest cities. Print the total area of the 3rd and 4th cities combined.
		Map<String, Double> citiArea= new LinkedHashMap<>();

		citiArea.put("Delhi",  1484.0 );
		citiArea.put("Banglore", 741.0);
		citiArea.put("Vizag", 681.96);
		citiArea.put("Hyderabd", 650.0);
		citiArea.put("Lucknow", 631.0);
		System.out.println(citiArea);
		
		List<String> city = new ArrayList<>(citiArea.keySet());
		List<Double> area = new ArrayList<>(citiArea.values());
		Double totalarea = area.get(2) + area.get(3);
		
		System.out.println("total area of " + city.get(2) +  "  and  " +  city.get(3)  +    totalarea );
		
// Create a set of the top 10 most visited tourist attractions in the world and print out all of them and its size.
		Map<String, Double>  touristAttractionsAndSize = new LinkedHashMap<>();
		//touristAttractionsAndSize.put((, totalarea)
		
	}

}
