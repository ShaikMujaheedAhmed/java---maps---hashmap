package com.codegnan.hashmap.program;

import java.util.Comparator;

public class IdComparator implements Comparator{
	int currentId = 0, anotherId=0;
	
	public int compare(Object o1, Object o2) {
		
		if(o1 instanceof Product) {
			Product currentProduct = (Product)o1;
			Product anotherProduct = (Product)o2;
			
			currentId=currentProduct.getId();
			anotherId=anotherProduct.getId();
			
			
		}
		if(currentId>anotherId) {
			return -1;
		}
		else if(currentId<anotherId) {
			return 1;
		}
		return 0;
	}

	
}
