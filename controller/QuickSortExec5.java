package controller;

import gjgeres.QuickSort;

public class QuickSortExec5 {

	public QuickSortExec5() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void Exec5(int [] vet, int inicio, int fim) {
		QuickSort qSort =	new QuickSort();
		int [] ord = qSort.quickSort(vet, inicio, vet.length - 1);
		for(int valor: ord) {
			System.out.print(valor);
			System.out.println(" ");
		}
		
	}
	
}
