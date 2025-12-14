package selMv1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class SampleList {
	public static void main(String[] args) {

		Sample();
		Sample1();
		Sample2();
		Sample3();

	}

	public static List<String> Sample() {

		List<String> list = new ArrayList<String>();
		list.add("apple");
		list.add("mango");
		list.add("bannana");
		System.out.println(list);

		list.set(2, "pineapple");
		System.out.println(list);

		list.addFirst("mani");
		list.addLast("Teja");

		list.remove(1);
		System.out.println(list);
		return list;

	}

	public static void Sample1() {
		List list1 = new ArrayList();
		list1.add(38130051);
		list1.add("sathya");
		list1.add("#4$5%6^");
		System.out.println(list1);
		System.out.println(list1.contains(38130051));
		System.out.println(list1.isEmpty());
		list1.clear();
		System.out.println(list1);

	}

	public static void Sample2() {
		Vector v = new Vector();

		v.add(2);
		v.add("Sri");
		v.addFirst("Dasam");
		v.add("23");
		v.addLast("Pavan teja");
		System.out.println(v);
	}
	public static void Sample3() {
		
		LinkedList<String> animals = new LinkedList<>();
        animals.add("Dog");
        animals.addFirst("Cat");
        animals.addLast("Horse");
        //animals.getClass();
        System.out.println(animals);
	}
}
