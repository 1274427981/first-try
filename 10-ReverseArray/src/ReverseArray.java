import java.util.Arrays;
import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class ReverseArray {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("输入此次数组长度");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i] = sc.nextInt();
        }
        int j=a.length-1;
        for(int i=0;i<j;i++)
        {
            int t=a[i];
            a[i]=a[j];
            a[j]=t;
            j--;
        }
        System.out.println(Arrays.toString(a));
    }
}