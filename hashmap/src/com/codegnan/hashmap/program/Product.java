package com.codegnan.hashmap.program;

public class Product {

		private int id;
		private int price;
		private String name;
		public Product(int id, int price, String name) {
			super();
			this.id = id;
			this.price = price;
			this.name = name;
		}
		public Product() {
			super();
		}
		public int getId() {
			return id;
		}
		public int getPrice() {
			return price;
		}
		public String getName() {
			return name;
		}
		public void setId(int id) {
			this.id = id;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		public void setName(String name) {
			this.name = name;
		}
		@Override
		public String toString() {
			return "Product [id=" + id + ", price=" + price + ", name=" + name + "]";
		}
		
		
		
}
