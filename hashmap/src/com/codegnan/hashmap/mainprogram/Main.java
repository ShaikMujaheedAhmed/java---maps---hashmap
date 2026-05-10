package com.codegnan.hashmap.mainprogram;
import com.codegnan.hashmap.program.Product;
import com.codegnan.hashmap.program.IdComparator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;

public class Main {

	public static void main(String[] args) {
		
		HashMap<Integer,Product> map = new HashMap<>();
		
		map.put(101,new Product(01,100,"ball"));
		
		map.put(102,new Product(02,50,"cup"));
		
		
		
		for(Integer key : map.keySet()) {
			System.out.println(key+"------>"+map.get(key));
		}
		
		ArrayList<Product> list = new ArrayList<>(map.values());
		
		Collections.sort(list,new IdComparator());
		
		for(Product p : list) {
			System.out.println(p);
		}
		
		
		
		

	}

}
