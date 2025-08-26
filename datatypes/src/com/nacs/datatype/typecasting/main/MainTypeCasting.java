package com.nacs.datatype.typecasting.main;

import com.nacs.datatype.typecasting.TypeCasting;

public class MainTypeCasting {
	public static void main(String[] args){
		
		TypeCasting typeCasting = new TypeCasting();
		int number=10;
		char charVariable='a';
		byte byteVariable=65;
		typeCasting.wideningToFloat(number);
		typeCasting.narrowingToChar((char)byteVariable);
		
		
	}

}


