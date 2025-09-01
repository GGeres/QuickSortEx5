package view;

import controller.QuickSortExec5;

public class Exec5Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] vet1 = { 74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int [] vet2 = { 44, 43, 42, 41, 40, 39, 38};
		int [] vet3 = { 31, 32, 33, 34, 99, 98, 97, 96};
		
		QuickSortExec5  quick = new QuickSortExec5();
		quick.Exec5(vet1, 0, vet1.length);
		
	}

}
