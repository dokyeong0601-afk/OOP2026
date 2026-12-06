# OOP2026
### Homework1
```java
// homework1
public class Homework1 {
	public static void main(String[] args) {
	    int i, j;
	    for(i=0; i<10; i++) {
	      for(j=0; j<i; j++) {
	    	  System.out.print(" ");
	      }
	      for(j=0; j<10-i; j++) {
	    	  System.out.print("#");
	      }
	      System.out.println();
	    }
	    
		for(i=0; i<10; i++) {
			for(j=0; j<=i; j++) {
				System.out.print("#");
			}
			System.out.println();
		}
		
		for(i=0; i<10; i++) {
			for(j=0; j<=9-i; j++) {
				System.out.print(" ");
			}
			for(j=0; j<=i; j++) {
				System.out.print("#");
			}
			System.out.println();
		}
	    
		for(i=0; i<10; i++) {
			for(j=0; j<10-i; j++) {
				System.out.print("#");
			}
			System.out.println();
		}
	}
}
```
![Alt homework11](./images/homework1.jpg)

## Homework2
``` java
public class homework2 {
	public static void main(String []args) {
		int i = 1;
		int j = 1;
		int k;
		System.out.println(i);
		System.out.println(j);
		for(k=0; k<9; k++) {
			i = i + j;
			j = j + i;
			System.out.println(i);
			System.out.println(j);
		}
	}
}
```
![Alt homework11](./images/homework2.jpg)

## Homework3
``` java
public class Homework3 {
	public static void main(String []args) {
		double i = 2;
		double j = 1;
		int k;
		System.out.println(i+"/"+j+"="+i/j);
		for (k=0; k<19; k++) {
			i = i + j;
			j = i - j;
			System.out.println(i+"/"+j+"="+i/j);
		}
	}
}
```
![Alt homework11](./images/homework3.jpg)

## Homework4
``` java
public class Homework4 {
	public static void main(String []args) {
		int i = 1;
		int j = 1;
		int k;
		for (i=1; i<=9; i++) {
			for(k=0; k<9; k++) {
				System.out.print(i+"*"+j+"="+i*j + " ");
				j++;
				if (j>9)
					j=1;
		}
			System.out.println();
	}
}
}
```
![Alt homework11](./images/homework4.jpg)

## Homework5
```java
public class Homework5 {
	public static void main (String[] args) {
		int i, sign=1;
		double sum = 0;
		for(i=0; i<100; i++) {
			sum += sign*4.0/(2.0*i+1.0);
			sign *= -1;
		}
		System.out.println(sum);
		
		sum=0; //sum 다시 0으로 초기화해주기
		
		for(i=0; i<100; i++) {
			sum += sign*1.0/((2.0*i+1.0)*Math.pow(3.0, i));
			sign *= -1;
		}
		System.out.println(sum*Math.sqrt(12));
	}
}
```
![Alt homework11](./images/homework5.jpg)

## Homework6
```java
public class Homework6 {
	public static void main (String[] args) {
		int i, j, n = 10;
		int array[] = new int[n];
		int binomial[][] = new int[n][n];
		float farr[] = new float[n];
		double darr[] = new double[n];
		for (i=0; i<n; i++) {
			binomial[i][0] = binomial[i][i] = 1;
			
			for(j=1; j<i; j++) {
				binomial[i][j] = binomial[i-1][j-1] + binomial[i-1][j];
			}
		}
		
		printArray(n, binomial);
	}
	
static void printArray(int n, int binomial[][]) {
		int i, j;
		for(i=0; i<n; i++) {
			for(j=0; j<n; j++) {
				System.out.print(binomial[i][j]+" ");
			}
			System.out.println();
		}
	}
}
```
![Alt homework11](./images/homework6.jpg)

## Homework7
``` java
public class Homework7 {
	public static void main(String[] args) {
	int data[] = new int[20];
	
	for(int i=0; i<20; i++) {
	    data[i]=(int)(Math.random()*100);
	}
	    
	for(int i=0; i<20; i++) {
	    System.out.println(data[i]);
	}
	    
	for(int j=0; j<19; j++) {
		for(int i=0; i<19-j; i++) {
			if (data[i] > data[i+1]) {
				int temp = data[i];
				data[i] = data[i+1];
				data[i+1] = temp;
			}
		}
	}
	System.out.println();
	
	for(int i=0; i<20; i++) {
		System.out.print(data[i] + "/");
	}
}
}
```
![Alt homework11](./images/homework7.jpg)

## Homework8
``` java
public class Homework8 {
	public static void main(String[] args) {
		int i;
		int score[] = new int[30];
		for (i=1; i<=30; i++) {
			int score1=(int)(Math.random()*100);
			int score2=(int)(Math.random()*100);
			int score3=(int)(Math.random()*100);
			int score4=(int)(Math.random()*100);
			int sum = score1 + score2 + score3;
			System.out.println(i+" "+score1+" "+score2+" "+score3+" "+score4+" "+sum);
			}
		}
	}
```
![Alt homework11](./images/homework8.jpg)

## Homework10
``` java
public class Homework10 {
	public static void main(String[] args) {
	int array_count, max_value, bin_size, display_scale, hist_size;
	if(args.length !=4)
		return;
	array_count = Integer.parseInt(args[0]);
	max_value = Integer.parseInt(args[1]);
	bin_size = Integer.parseInt(args[2]);
	display_scale = Integer.parseInt(args[3]);
	hist_size = max_value/bin_size;
	
	int[] arr = new int[array_count];
	int[] hist = new int[hist_size];
	for (int i=0; i<array_count; i++) {
		arr[i] = (int) (Math.random()*max_value);
		System.out.print(arr[i] + " ");
	}
	for (int i=0; i<array_count; i++) {
		System.out.print(arr[i] + " ");  
	}
	System.out.println();
	
	for (int i=0; i<array_count; i++) {
		hist[arr[i]/bin_size]++;
	}
	for (int i=0; i<hist_size; i++) {
		System.out.print(hist[i] + " ");  
	}
	System.out.println();
	for (int i=0; i<hist_size; i++) {
		int start = i * bin_size;
		int end = start + bin_size - 1;
		System.out.printf("%d~%d\t", start, end);
		int count = hist[i] / display_scale;
		for (int j = 0; j < count; j++) {
			System.out.print("#");
		}
		System.out.println();
	}
}
}
```
![Alt homework11](./images/homework10.jpg)

### Homework11
```java
public class Homework11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array_count;
		if(args.length !=1)
			return;
		array_count = Integer.parseInt(args[0]);
		int[] arr = new int[array_count];
		for (int i=0; i<array_count; i++) {
			arr[i] = (int) (Math.random()*100);
		}
		for (int i=0; i<array_count; i++) {
			System.out.print(arr[i] + " ");  
		}
		System.out.println();
		
		double sum = 0;
		for (int i=0; i<array_count; i++) {
			sum+=arr[i];
		}
		System.out.printf("arithematic mean = %f\n", sum/array_count);
		
		double prod = 1;
		for (int i=0; i<array_count; i++) {
			prod*=arr[i];
		}
		System.out.printf("geometric mean = %f\n", Math.pow(prod, (double)1./array_count));
		
		double harmonic = 0;
		for (int i=0; i<array_count; i++) {
			harmonic += 1.0 / arr[i];
		}
		System.out.printf("harmonic mean = %f\n", array_count / harmonic);
		
		int[] sortedArr = arr.clone();
		
		for (int i = 0; i < array_count - 1; i++) {
			for (int j = i + 1; j < array_count; j++) {
				if (sortedArr[i] > sortedArr[j]) {
					int temp = sortedArr[i];
					sortedArr[i] = sortedArr[j];
					sortedArr[j] = temp;
				}
			}
		}
		double median;
		if (array_count % 2 == 0) {
			median = (sortedArr[array_count / 2 - 1] + sortedArr[array_count / 2]) / 2.0;
		} else {
			median = sortedArr[array_count / 2];
		}
		System.out.printf("median : = %f\n", median);
	}
}
```
![Alt homework11](./images/homework11.jpg)

### 2048
- C2048GUI.java 파일을 실행하여 플레이할 수 있습니다.
