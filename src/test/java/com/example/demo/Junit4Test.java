package com.example.demo;

import static org.junit.Assert.*;

import org.junit.Test;

public class Junit4Test {

	

		
		//object
		Junit4 juinit4=new Junit4();
		
		//test case for positive scenario
		@Test
		public void stringLengthCheckPositiveTest()
		{
			int actualResult=juinit4.stringLenghtCheck("BikkadIt");
			//int actualResult=juinit4.stringLenghtCheck(null);
			int expectedResult=8;
			assertEquals(expectedResult,actualResult);
		}
		
		
		//test case for negative/exception scenario
		@Test(expected = NullPointerException.class)//ky exception yayala hav te pass krne kinva tumcha swtacha banvlela exception class pass kru shkta.
		public void stringLengthCheckExceptionTestt(
				)

		{
			juinit4.stringLenghtCheck(null);//null string pass keli tr exception yeil.
		}
		
		@Test
		public void divisionPositiveOpeTest()
		{
			int actualResult=juinit4.divisionOpe(100, 10);
			int expectedResult=10;
			assertEquals(expectedResult,actualResult);
		}
		@Test(expected =ArithmeticException.class)
		public void divisionExceptionOpeTest()
		{
			juinit4.divisionOpe(100, 0);//0 ne divide kel the exception yeil.
		}
			
			
			
			
			
			
			
		}
	

