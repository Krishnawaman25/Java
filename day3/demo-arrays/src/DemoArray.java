
public class DemoArray {

	public static void main(String[] args) {
		
//		if we dont pass values to args array an exception is generated
		System.out.println(args[0]);
		
		int[] array;
		array=new int[3];
		
		array[0]=10;
		array[1]=20;
		array[2]=30;
		//array[4]=40;//Exception
		
		//way2
		float[] marks =new float[2];
		marks[0]=89.89f;
		marks[1]=89.89f;
		
		//way3
		String[] subjects= {"Java","Spring","Hibernate","JDBC"};
//		System.out.println(subjects[0]);
//		System.out.println(subjects[1]);
		
		//basic for Loop:
		for(int i=0;i<subjects.length;i++) {
			System.out.println(subjects[i]);
		}
		
		//Enhanced for loop
		//auto initialize,increment
		for (String s : subjects) {
			System.out.println(s);
		}
		
		
	}

}
