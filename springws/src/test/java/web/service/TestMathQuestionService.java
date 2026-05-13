package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	@Test
	public void testAddNumber() {
		Assert.assertEquals(5.0, MathQuestionService.q1Addition("2", "3"), 0.0);
	}

	@Test
	public void testSubNumber() {
		Assert.assertEquals(1.0, MathQuestionService.q2Subtraction("3", "2"), 0.0);
	}

	@Test
	public void testSubNumberEmpty() {
		Assert.assertEquals(-1.0, MathQuestionService.q2Subtraction("", "2"), 0.0);
	}
	
	@Test
	public void testMultiplicationValid() {
		Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("4", "3"), 0.0);
	}

	@Test
	public void testMultiplicationEmpty() {
		Assert.assertEquals(-1.0, MathQuestionService.q3Multiplication("", "3"), 0.0);
	}
}