public class hello{
    public static void main(String[] args)    
    {
        try{            
            int sum = 0;
            for(int i=0; i < args.length; i++){
                sum += Integer.parseInt(args[i]);
            }

            System.out.println(sum);
        }
        catch(Exception e){
            System.out.print(e.getMessage());            
        }
    }
}