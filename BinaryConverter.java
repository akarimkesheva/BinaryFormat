class BinaryFormatException extends Exception {
    private String binaryString;

    public BinaryFormatException(String binaryString) {
        super("Invalid binary string: " + binaryString);
        this.binaryString = binaryString;
    }

    public String getBinaryString() {
        return binaryString;
    }
} 



public class BinaryConverter { 

    public static int bin2Dec(String binaryString) throws BinaryFormatException {
        int decimalValue = 0;
        for (int i = 0; i < binaryString.length(); i++) {
            char ch = binaryString.charAt(i);
            if (ch != '0' && ch != '1') {
                throw new BinaryFormatException(binaryString);
            }
            decimalValue = decimalValue * 2 + (ch - '0');
        }
        return decimalValue;
    }

  
    public static void main(String[] args) { 
        try {
            System.out.println("Result for 1021: " + bin2Dec("1021")); 
            System.out.println("Result for 1021: " + bin2Dec("1021")); 
        } catch (BinaryFormatException ex) {
            System.out.println("Caught an error: " + ex.getMessage());
        }
    }
}