public class StrongNumbersInRange 
{
    public static void main(String[] args) 
{
        int start = 1, end = 100000;  
        String result = "";          
        for (int num = start; num <= end; num++) 
{
            int temp = num;
            int sum = 0;
            
            while (temp > 0)
 {
                int digit = temp % 10;
                
               
                int fact = 1;
                for (int i = 1; i <= digit; i++)
 {
                    fact = fact * i;
                }
                
                sum = sum + fact;
                temp = temp / 10;
            }
            
            if (sum == num) 
{
                result = result + num + " ";  
            }
        }
        
        System.out.println("Strong Numbers between " + start + " and " + end + " are:");
        System.out.println(result);
    }
}
