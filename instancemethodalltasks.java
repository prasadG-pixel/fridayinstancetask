package instancess;

public class instancemethodalltasks {
	 
	public  byte getByteValue() {
		return 14;
	}
	
	public short getShortValue() {
		return 32000;
	}
	
	// 3. returns an int value
    public int getIntValue() {
        return 5000;
    }

    // 4. returns a long value
    public long getLongValue() {
        return 100000L;
    }

    // 5. returns a float value
    public float getFloatValue() {
        return 12.34f;
    }

    // 6. returns a double value
    public double getDoubleValue() {
        return 1234.5678;
    }

    // 7. returns a char value
    public char getCharValue() {
        return 'A';
    }

    // 8. returns a boolean value
    public boolean getBooleanValue() {
        return true;
    }

    // 9. returns a String value
    public String getStringValue() {
        return "Hello Java";
    }
	
	
	public static void main(String[] args) {
		instancemethodalltasks obj=new instancemethodalltasks();
		byte result1=obj.getByteValue();
		System.out.println(result1);

		short result2=obj.getShortValue();
		System.out.println(result2);
		
		int i=obj.getIntValue();
		System.out.println(i);
		
		long l=obj.getLongValue();
		System.out.println(l);
		
		float f=obj.getFloatValue();
		System.out.println(f);
		
		double d=obj.getDoubleValue();
		System.out.println(d);
		
		char ch=obj.getCharValue();
		System.out.println(ch);
		
		boolean b=obj.getBooleanValue();
		System.out.println(b);
		
		String str=obj.getStringValue();
		System.out.println(str);
		
		
		
	}
}
