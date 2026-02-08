public class Calculator {
    
    // 1. Add method
    public int add(int a, int b) {
        return a + b;
    }
    
    // 2. Multiply method
    public int multiply(int a, int b) {
        return a * b;
    }
    
    // 3. Square method
    public int square(int a) {
        return a * a;
    }
    
    public static void main(String[] args) {
        // Make a calculator
        Calculator calc = new Calculator();
        
        // Problem 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4);      
        int part2 = calc.multiply(5, 7);     
        int sum1 = calc.add(part1, part2);    
        int result1 = calc.square(sum1);      
        
        System.out.println("(3*4 + 5*7)^2 = " + result1);
        
        // Problem 2: (4+7)^2 + (8+3)^2
        int sum2 = calc.add(4, 7);            
        int sum3 = calc.add(8, 3);            
        int square1 = calc.square(sum2);     
        int square2 = calc.square(sum3);     
        int result2 = calc.add(square1, square2); 
        
        System.out.println("(4+7)^2 + (8+3)^2 = " + result2);
    }
}