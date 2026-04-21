package com.mycompany.app;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello Factorizer!" );

        // Get singleton instance
        Factorizer factorizer = Factorizer.getInstance();

        // Invoke run with command line arguments
        factorizer.run(args);
    }
}
