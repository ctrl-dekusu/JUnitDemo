package com.activity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LeapYearTest {

  private LeapYear leapYear;

  @Order(1)
  @Test
  void testIsLeapYear_YearLessThanZero_ThrowsIllegalArgumentException() {
    leapYear = new LeapYear(-1);

    assertThrows(IllegalArgumentException.class, () ->
      leapYear.isLeapYear());
  }

  @Order(2)
  @Test
  void testIsLeapYear_DivisibleByFourHundred_ReturnsTrue() {
    leapYear = new LeapYear(2000);
    boolean expectedResult = true;

    boolean actualResult = leapYear.isLeapYear();

    assertEquals(expectedResult, actualResult);
  }

  @Order(3)
  @Test
  void testIsLeapYear_DivisibleByOneHundredButNotFourHundred_ReturnsFalse() {
    leapYear = new LeapYear(1900);
    boolean expectedResult = false;

    boolean actualResult = leapYear.isLeapYear();
    
    assertEquals(expectedResult, actualResult);
  }

  @Order(4)
  @Test
  void testIsLeapYear_DivisibleByFourButNotOneHundred_ReturnsTrue() {
    leapYear = new LeapYear(2016);
    boolean expectedResult = true;

    boolean actualResult = leapYear.isLeapYear();
    
    assertEquals(expectedResult, actualResult);
  }
  
  @Order(5)
  @Test
  void testIsLeapYear_NotDivisibleByFour_ReturnsFalse() {
    leapYear = new LeapYear(2017);
    boolean expectedResult = false;

    boolean actualResult = leapYear.isLeapYear();
    
    assertEquals(expectedResult, actualResult);
  }
}
