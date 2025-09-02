package avila;

import java.util.Scanner;
 

public class TrigonometryLab2 {
	public static void main(String[]args) {
	
    Scanner input = new Scanner(System.in);
    
    
    System.out.println("Choose a program to run:");
    System.out.println("1. Trigonometry Calculator");
    System.out.println("2. Quadrant Identifier");
    System.out.println("3. Right Triangle Solver");
    System.out.println("4. Verify Trig Identities");
    System.out.println("5. Sinusoidal Wave Analyzer");
    System.out.print("Enter your choice (1–5): ");
    int choice = input.nextInt();
    
    switch (choice) {
    case 1:
        problem1TrigCalculator(input);
        break;
    case 2:
        problem2QuadrantIdentifier(input);
        break;
    case 3:
        problem3RightTriangle(input);
        break;
    case 4:
        verifyIdentities(input);
        break;
    case 5:
        sinusoidalWave(input);
        break;
    default:
        System.out.println("Invalid choice.");
}

input.close();
	}
public static void problem1TrigCalculator(Scanner input) {
    System.out.println("This is the Trigonometry Calculator");
    System.out.println("please input your angle (in degrees)");
    double angle = input.nextDouble();
    input.nextLine();

    double finalangle = Math.toRadians(angle);

    System.out.println("next please input what type of function do you want to use?: \nchoose the following:");
    System.out.println("sine\ncosine\ntangent\nall of them");
    String function = input.nextLine().toLowerCase(); // normalize input

    System.out.println("\nthese are the trigonometric values");

    switch (function) {
        case "sine":
            System.out.println("the sine of " + angle + " is: " + Math.sin(finalangle));
            break;

        case "cosine":
            double cosValue = Math.cos(finalangle);
            if (Math.abs(cosValue) < 1e-10) cosValue = 0;
            System.out.println("the cosine of " + angle + " is: " + cosValue);
            break;

        case "tangent":
            if (Math.abs(Math.cos(finalangle)) < 1e-10) {
                System.out.println("the tangent of " + angle + " is undefined");
            } else {
                System.out.println("the tangent of " + angle + " is: " + Math.tan(finalangle));
            }
            break;

        case "all of them":
            System.out.println("the sine of " + angle + " is: " + Math.sin(finalangle));
            System.out.println("the cosine of " + angle + " is: " + Math.cos(finalangle));
            if (Math.abs(Math.cos(finalangle)) < 1e-10) {
                System.out.println("the tangent of " + angle + " is undefined");
            } else {
                System.out.println("the tangent of " + angle + " is: " + Math.tan(finalangle));
            }
            break;

        default:
            System.out.println("Invalid function choice.");
            break;
        }            
      //Critical Thinking Questions:
       /* 1. Why do we need to convert angles from degrees to radians?
        *    because the standard input of java functions are in radians not degrees
        *    therefore by converting the values of variable "angle" to "finalangle" using Math.toRadians(angle)
        *    we can successfully input the correct values for the math.function prompt
        *    
        * 2. What makes tangent undefined at certain angles?   
        *    because the trigonometric identity of tangent is sine/cosine 
        *    and certain angles is set at cosine being 0, this causes the equation to be tan=sin(n)/cosine(0)
        *    which makes an undefined equation
        *    
        * 3. How could you modify this program to also calculate reciprocal functions 
        *    (cosecant, secant, cotangent)? 
        *    I'd creat a new datatype for the provided values and apply them 
        *    to the reciprocal identities of each funtion
        *    coding below
        */
        
         System.out.println("\nthese are the reciprocal identity values");
         
         if (function.equals("sine")){
             System.out.println("the cosecant of" + " " + angle + " " + "is:" + 1/Math.sin(finalangle));
             
          
             } else if (function.equals("cosine")) { 
             System.out.println("the secant of" + " " + angle + " " + "is:" + 1/Math.cos(finalangle));
             
         
             } else if (function.equals("tangent")){
                 
            	 if (Math.abs(Math.cos(finalangle)) < 1e-10) {
            		    System.out.println("the cotangent of " + angle + " is undefined");
            		} else {
            		    System.out.println("the cotangent of " + angle + " is: " + 1/Math.tan(finalangle));
            		}
             
             }else if (function.equals("all of them")){
             System.out.println("the cosecant of" + " " + angle + " " + "is:" + 1/Math.sin(finalangle));
             System.out.println("the secant of" + " " + angle + " " + "is:" + 1/Math.cos(finalangle));
              
             if (Math.abs(Math.cos(finalangle)) < 1e-10) {
     		    System.out.println("the cotangent of " + angle + " is undefined");
     		 } else {
     		    System.out.println("the cotangent of " + angle + " is: " + 1/Math.tan(finalangle));
     		 
     		 }
     		 }    
}        
//problem 2
           public static void problem2QuadrantIdentifier(Scanner input) {
           System.out.println("\nThis is the quadrant identifier");
           System.out.println("Please enter a value (in degrees between 0 and 360): ");
           double newangle = input.nextDouble();

           // Normalize angle (0 ≤ normalized < 360)
           double normalized = newangle % 360;
              if (normalized < 0) {
               normalized += 360;
    }

    // Handle axis cases with switch
    int axisAngle = (int) normalized;
    switch (axisAngle) {
        case 0:
        case 360:
            System.out.println("Angle lies on the x-axis.");
            System.out.println("Sine = 0, Cosine = +1, Tangent = 0");
            return;

        case 90:
            System.out.println("Angle lies on the y-axis.");
            System.out.println("Sine = +1, Cosine = 0, Tangent = undefined");
            return;

        case 180:
            System.out.println("Angle lies on the x-axis.");
            System.out.println("Sine = 0, Cosine = -1, Tangent = 0");
            return;

        case 270:
            System.out.println("Angle lies on the y-axis.");
            System.out.println("Sine = -1, Cosine = 0, Tangent = undefined");
            return;

        default:
            // If not on an axis, check quadrants with if-else
            String quadrant = "";
            String sineSign = "";
            String cosineSign = "";
            String tangentSign = "";

            if (normalized > 0 && normalized < 90) {
                quadrant = "Quadrant 1";
                sineSign = "+";
                cosineSign = "+";
                tangentSign = "+";
            } else if (normalized > 90 && normalized < 180) {
                quadrant = "Quadrant 2";
                sineSign = "+";
                cosineSign = "-";
                tangentSign = "-";
            } else if (normalized > 180 && normalized < 270) {
                quadrant = "Quadrant 3";
                sineSign = "-";
                cosineSign = "-";
                tangentSign = "+";
            } else if (normalized > 270 && normalized < 360) {
                quadrant = "Quadrant 4";
                sineSign = "-";
                cosineSign = "+";
                tangentSign = "-";
            }

            // Results
            System.out.println("The angle is in " + quadrant);
            System.out.println("Sine is " + sineSign);
            System.out.println("Cosine is " + cosineSign);
            System.out.println("Tangent is " + tangentSign);
            break;
    }

        
     
        //Critical Thinking Questions:
         /*
          * 1. Why is it important to normalize angles before determining their quadrant?
          * normalizing angles can help setting a range and making it as a condition, it helps
          * identify large values or negative values to their corresponding quadrants making a more accurate
          * and clear result
          * 
          * 2. How does the sign of trigonometric functions change across different quadrants?
          * the signs in the trigonometric functions change depending on the x and y values of each 
          * quadrant 
          * 
          * What special considerations are needed for angles exactly on the axes?
          * the considerations are setting the values 0, 90, 180, 270, 360 as values
          * located in the axis, it's hard to differentiate these values  
          * as they are found at the center of two quadrants
          * (coding above)
          */
        }           
                 
//problem 3     
           public static void problem3RightTriangle(Scanner scanner) {
        	    System.out.println("\n[Right Triangle Solver]");
        	    System.out.println("What element of a triangle do you know?");
        	    System.out.println("1. Two sides");
        	    System.out.println("2. One side and one angle");
        	    System.out.print("Enter your choice (1 or 2): ");
        	    int choice = scanner.nextInt();

        	    double sideA = 0, sideB = 0, sideC = 0;
        	    double angleA = 0, angleB = 0;

        	    switch (choice) {
        	        case 1: // Two sides
        	            System.out.println("Which two sides do you know?");
        	            System.out.println("1. Side A (Opposite) and Side B (Adjacent)");
        	            System.out.println("2. Side A (Opposite) and Side C (Hypotenuse)");
        	            System.out.println("3. Side B (Adjacent) and Side C (Hypotenuse)");
        	            System.out.print("Enter your choice (1-3): ");
        	            int sideChoice = scanner.nextInt();

        	            switch (sideChoice) {
        	                case 1:
        	                    System.out.print("Enter Side A: ");
        	                    sideA = scanner.nextDouble();
        	                    System.out.print("Enter Side B: ");
        	                    sideB = scanner.nextDouble();
        	                    sideC = Math.sqrt(sideA * sideA + sideB * sideB);
        	                    angleA = Math.toDegrees(Math.atan2(sideA, sideB));
        	                    angleB = 90 - angleA;
        	                    break;

        	                case 2:
        	                    System.out.print("Enter Side A: ");
        	                    sideA = scanner.nextDouble();
        	                    System.out.print("Enter Side C (Hypotenuse): ");
        	                    sideC = scanner.nextDouble();
        	                    sideB = Math.sqrt(sideC * sideC - sideA * sideA);
        	                    angleA = Math.toDegrees(Math.asin(sideA / sideC));
        	                    angleB = 90 - angleA;
        	                    break;

        	                case 3:
        	                    System.out.print("Enter Side B: ");
        	                    sideB = scanner.nextDouble();
        	                    System.out.print("Enter Side C (Hypotenuse): ");
        	                    sideC = scanner.nextDouble();
        	                    sideA = Math.sqrt(sideC * sideC - sideB * sideB);
        	                    angleB = Math.toDegrees(Math.asin(sideB / sideC));
        	                    angleA = 90 - angleB;
        	                    break;

        	                default:
        	                    System.out.println("Invalid choice. Please enter 1-3.");
        	                    return;
        	            }
        	            break;

        	        case 2: // One side + one angle
        	            System.out.print("Enter the known angle (in degrees, not 90°): ");
        	            double knownAngle = scanner.nextDouble();
        	            if (knownAngle >= 90) {
        	                System.out.println("Invalid angle. Must be less than 90°.");
        	                return;
        	            }

        	            System.out.println("Which side do you know?");
        	            System.out.println("1. Side A (Opposite)");
        	            System.out.println("2. Side B (Adjacent)");
        	            System.out.println("3. Side C (Hypotenuse)");
        	            System.out.print("Enter your choice (1-3): ");
        	            int sideChoice2 = scanner.nextInt();

        	            double knownAngleRadians = Math.toRadians(knownAngle);

        	            switch (sideChoice2) {
        	                case 1:
        	                    System.out.print("Enter Side A: ");
        	                    sideA = scanner.nextDouble();
        	                    sideB = sideA / Math.tan(knownAngleRadians);
        	                    sideC = sideA / Math.sin(knownAngleRadians);
        	                    angleA = knownAngle;
        	                    angleB = 90 - knownAngle;
        	                    break;

        	                case 2:
        	                    System.out.print("Enter Side B: ");
        	                    sideB = scanner.nextDouble();
        	                    sideA = sideB * Math.tan(knownAngleRadians);
        	                    sideC = sideB / Math.cos(knownAngleRadians);
        	                    angleA = knownAngle;
        	                    angleB = 90 - knownAngle;
        	                    break;

        	                case 3:
        	                    System.out.print("Enter Side C: ");
        	                    sideC = scanner.nextDouble();
        	                    sideA = sideC * Math.sin(knownAngleRadians);
        	                    sideB = sideC * Math.cos(knownAngleRadians);
        	                    angleA = knownAngle;
        	                    angleB = 90 - knownAngle;
        	                    break;

        	                default:
        	                    System.out.println("Invalid choice. Please enter 1-3.");
        	                    return;
        	            }
        	            break;

        	        default:
        	            System.out.println("Invalid choice. Please enter 1 or 2.");
        	            return;
        	    }

        	    // Display results
        	    if (sideA > 0 && sideB > 0 && sideC > 0) {
        	        System.out.println("\n--- Right Triangle Solution ---");
        	        System.out.printf("Side A: %.4f\n", sideA);
        	        System.out.printf("Side B: %.4f\n", sideB);
        	        System.out.printf("Side C: %.4f\n", sideC);
        	        System.out.println("--- Angles ---");
        	        System.out.printf("Angle A (Opposite A): %.2f°\n", angleA);
        	        System.out.printf("Angle B (Opposite B): %.2f°\n", angleB);
        	        System.out.print("Angle C (Right Angle): 90.00°\n");
        	        System.out.println("--- Area ---");
        	        System.out.printf("Area: %.4f\n", 0.5 * sideA * sideB);
        	    } else {
        	        System.out.println("An error occurred. Please ensure all inputs are positive and valid.");
        	    }
        	
                        
            //Critical Thinking Questions:
             /*
              * 1. Why must we validate that angles in a right triangle are less than 90°?
              * a right triangle only has one angle that's 90°. 
              * the other angle must be less than 90 so that both of them combined with
              * 90 will result in 180.
              * 
              * 2. How does your program handle the different cases of known values?
              * it depends on what values the user gives, whether if its angles or sides, we can use
              * trigonometric functions and Phytagorean theorem to solve for the missing values.
              * 
              * 3. What would happen if a user entered values that don't form a valid right triangle?
              * the code would display an error and inform users that the values are invalid
              * 
              */
               
               
             
                    }
                
                    
                    
                    
// problem 4
           public static void verifyIdentities(Scanner input) {
        	    // Input angle
        	    System.out.print("Enter an angle in degrees: ");
        	    double angleDeg = input.nextDouble();
        	    double theta = Math.toRadians(angleDeg);

        	    double tolerance = 1e-9;

        	    // Menu for identity selection
        	    System.out.println("\n--- Choose an identity to verify ---");
        	    System.out.println("1. sin²θ + cos²θ = 1");
        	    System.out.println("2. 1 + tan²θ = sec²θ");
        	    System.out.println("3. sin(2θ) = 2sinθcosθ");
        	    System.out.print("Enter your choice (1–3): ");
        	    int identityChoice = input.nextInt();

        	    switch (identityChoice) {
        	        case 1:
        	            double lhs1 = Math.pow(Math.sin(theta), 2) + Math.pow(Math.cos(theta), 2);
        	            double rhs1 = 1.0;
        	            checkIdentity("sin²θ + cos²θ = 1", lhs1, rhs1, tolerance);
        	            break;

        	        case 2:
        	            if (Math.abs(Math.cos(theta)) < 1e-10) {
        	                System.out.println("Identity 2: Undefined (cosθ = 0 makes tanθ/secθ undefined).");
        	            } else {
        	                double lhs2 = 1 + Math.pow(Math.tan(theta), 2);
        	                double rhs2 = 1 / Math.pow(Math.cos(theta), 2);
        	                checkIdentity("1 + tan²θ = sec²θ", lhs2, rhs2, tolerance);
        	            }
        	            break;

        	        case 3:
        	            double lhs3 = Math.sin(2 * theta);
        	            double rhs3 = 2 * Math.sin(theta) * Math.cos(theta);
        	            checkIdentity("sin(2θ) = 2sinθcosθ", lhs3, rhs3, tolerance);
        	            break;

        	        default:
        	            System.out.println("Invalid choice. Please enter 1–3.");
        	            break;
        	    }
        	}

        	// Helper method
        	public static void checkIdentity(String name, double lhs, double rhs, double tolerance) {
        	    if (Math.abs(lhs - rhs) < tolerance) {
        	        System.out.printf("%s holds true (LHS=%.9f, RHS=%.9f)%n", name, lhs, rhs);
        	    } else {
        	        System.out.printf("%s does NOT hold.%n", name);
        	        System.out.printf("LHS = %.9f, RHS = %.9f, Difference = %.9e%n",
        	                          lhs, rhs, Math.abs(lhs - rhs));
        	    }
        	
                            
                // Critical Thinking Questions:
                      /*
                      * 1. Why do we need a tolerance when comparing floating-point values?
                      * because floating-point numbers sometimes cannot represent decimals exactly, 
                      * using a tolerance (epsilon) helps us check if two values are "close enough" 
                      * instead of requiring strict equality
                      * 
                      * 2. Which identity might be most susceptible to floating-point precision issues and why?
                      * identities involving subtraction of nearly equal values (like cos²θ + sin²θ = 1) 
                      * are more susceptible since rounding errors can cause noticeable differences
                      * 
                      * 3. How could you extend this program to verify more complex identities?
                      * by adding support for additional trigonometric formulas (double-angle, half-angle, sum/difference, etc.)
                      * and testing them numerically or symbolically for different angle inputs
                      * 
                      */
                                            
                   
}                    
                    
                    //problem 5
                    
        	public static void sinusoidalWave(Scanner input) {
        	    System.out.println("Sinusoidal Wave Analyzer");
        	    System.out.println("Choose an option:");
        	    System.out.println("1. Evaluate sinusoidal wave at given time");
        	    System.out.println("2. Graph sinusoidal wave (-180° to 180°)");
        	    System.out.print("Enter choice (1 or 2): ");
        	    int choice = input.nextInt();

        	    switch (choice) {
        	        case 1:
        	            //Option 1: Evaluate wave at a given time
        	            System.out.print("Enter amplitude: ");
        	            double amplitude = input.nextDouble();

        	            System.out.print("Enter frequency (Hz): ");
        	            double frequency = input.nextDouble();

        	            System.out.print("Enter phase shift (degrees): ");
        	            double phaseDeg = input.nextDouble();

        	            System.out.print("Enter time (seconds): ");
        	            double t = input.nextDouble();

        	            // Convert phase shift to radians
        	            double phaseRad = Math.toRadians(phaseDeg);

        	            // Angular frequency (ω = 2πf)
        	            double omega = 2 * Math.PI * frequency;

        	            // Instantaneous value
        	            double value = amplitude * Math.sin(omega * t + phaseRad);

        	            System.out.printf("%nInstantaneous value at t=%.4fs: %.6f%n", t, value);

        	            // Check peak/trough/zero-crossing
        	            double tolerance = 1e-6;
        	            if (Math.abs(Math.abs(value) - amplitude) < tolerance) {
        	                if (value > 0) {
        	                    System.out.println("The wave is at a PEAK.");
        	                } else {
        	                    System.out.println("The wave is at a TROUGH.");
        	                }
        	            } else if (Math.abs(value) < tolerance) {
        	                System.out.println("The wave is at a ZERO-CROSSING.");
        	            } else {
        	                System.out.println("The wave is between peak, trough, or zero-crossing.");
        	            }

        	            // Next peak calculation
        	            double n = Math.ceil((omega * t + phaseRad - Math.PI / 2) / (2 * Math.PI));
        	            double nextPeakTime = (Math.PI / 2 + 2 * Math.PI * n - phaseRad) / omega;

        	            System.out.printf("The next peak will occur at t=%.6fs%n", nextPeakTime);
        	            break;

        	        case 2:
        	            //Option 2: Graph wave
        	            System.out.print("Enter amplitude: ");
        	            double amp = input.nextDouble();

        	            System.out.print("Enter frequency: ");
        	            double freq = input.nextDouble();

        	            System.out.print("Enter phase shift (degrees): ");
        	            double phase = Math.toRadians(input.nextDouble());

        	            System.out.println("\nGraph (−180° to 180°):");
        	            for (int deg = -180; deg <= 180; deg += 15) {
        	                double rad = Math.toRadians(deg);
        	                double y = amp * Math.sin(freq * rad + phase);

        	                int spaces = (int) Math.round(y) + 20;
        	                String graphLine = " ".repeat(Math.max(0, spaces)) + "*";
        	                System.out.printf("%3d° | %s%n", deg, graphLine);
        	            }
        	            break;

        	        default:
        	            System.out.println("Invalid choice. Please select 1 or 2.");
        	    }
        	}
                     
                        // Critical Thinking Questions:
                        /*
                         * 1. How did you determine if the wave is at a peak or trough?
                         * by checking the derivative (slope) or comparing the instantaneous value 
                         * against the amplitude boundaries of the sine function
                         * 
                         * 2. What mathematical approach did you use to find the next peak?
                         * by solving for the time when the sine function equals +amplitude, 
                         * typically using the general sine equation and adding multiples of the period
                         * 
                         * 3. How would you modify this program to handle non-sinusoidal waves?
                         * by generalizing the function input (e.g., square, triangular, sawtooth), 
                         * and updating the conditions for peaks, troughs, and zero-crossings accordingly
                         * 
                         */
                    }
                 


                

