package chnu.edu.kn.rotar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/*
  @author   katya
  @project   Lab3_Integer_to_Roman
  @class  ConverterTest
  @version  1.0.0 
  @since 26.09.2025 - 15.10
*/class ConverterTest {

    @Test
    void whenArabic_3_ThenRoman_III() {
        Assertions.assertEquals("III", Converter.convertToRoman(3));
    }
    @Test
    void whenArabic_5_ThenRoman_V() {
        Assertions.assertEquals("V", Converter.convertToRoman(5));
    }

    @Test
    void whenArabic_4_ThenRoman_IV() {
        Assertions.assertEquals("IV", Converter.convertToRoman(4));
    }

    @Test
    void whenArabic_7_ThenRoman_VII() {
        Assertions.assertEquals("VII", Converter.convertToRoman(7));
    }

    @Test
    void whenArabic_10_ThenRoman_X() {
        Assertions.assertEquals("X", Converter.convertToRoman(10));
    }

    @Test
    void whenArabic_12_ThenRoman_XII() {
        Assertions.assertEquals("XII", Converter.convertToRoman(12));
    }

    @Test
    void whenArabic_14_ThenRoman_XIV() {
        Assertions.assertEquals("XIV", Converter.convertToRoman(14));
    }

    @Test
    void whenArabic_15_ThenRoman_XV() {
        Assertions.assertEquals("XV", Converter.convertToRoman(15));
    }

    @Test
    void whenArabic_19_ThenRoman_XIX() {
        Assertions.assertEquals("XIX", Converter.convertToRoman(19));
    }

    @Test
    void whenArabic_20_ThenRoman_XX() {
        Assertions.assertEquals("XX", Converter.convertToRoman(20));
    }

    @Test
    void whenArabic_21_ThenRoman_XXI() {
        Assertions.assertEquals("XXI", Converter.convertToRoman(21));
    }

    @Test
    void whenArabic_28_ThenRoman_XXVIII() {
        Assertions.assertEquals("XXVIII", Converter.convertToRoman(28));
    }

    @Test
    void whenArabic_39_ThenRoman_XXXIX() {
        Assertions.assertEquals("XXXIX", Converter.convertToRoman(39));
    }

    @Test
    void whenArabic_40_ThenRoman_XL() {
        Assertions.assertEquals("XL", Converter.convertToRoman(40));
    }

    @Test
    void whenArabic_44_ThenRoman_XLIV() {
        Assertions.assertEquals("XLIV", Converter.convertToRoman(44));
    }

    @Test
    void whenArabic_49_ThenRoman_XLIX() {
        Assertions.assertEquals("XLIX", Converter.convertToRoman(49));
    }

    @Test
    void whenArabic_50_ThenRoman_L() {
        Assertions.assertEquals("L", Converter.convertToRoman(50));
    }

    @Test
    void whenArabic_75_ThenRoman_LXXV() {
        Assertions.assertEquals("LXXV", Converter.convertToRoman(75));
    }

    @Test
    void whenArabic_90_ThenRoman_XC() {
        Assertions.assertEquals("XC", Converter.convertToRoman(90));
    }

    @Test
    void whenArabic_99_ThenRoman_XCIX() {
        Assertions.assertEquals("XCIX", Converter.convertToRoman(99));
    }

    @Test
    void whenArabic_100_ThenRoman_C() {
        Assertions.assertEquals("C", Converter.convertToRoman(100));
    }

    @Test
    void whenArabic_400_ThenRoman_CD() {
        Assertions.assertEquals("CD", Converter.convertToRoman(400));
    }

    @Test
    void whenArabic_444_ThenRoman_CDXLIV() {
        Assertions.assertEquals("CDXLIV", Converter.convertToRoman(444));
    }

    @Test
    void whenArabic_500_ThenRoman_D() {
        Assertions.assertEquals("D", Converter.convertToRoman(500));
    }

    @Test
    void whenArabic_777_ThenRoman_DCCLXXVII() {
        Assertions.assertEquals("DCCLXXVII", Converter.convertToRoman(777));
    }

    @Test
    void whenArabic_900_ThenRoman_CM() {
        Assertions.assertEquals("CM", Converter.convertToRoman(900));
    }
    @Test
    void whenArabic_1000_ThenRoman_M() {
        Assertions.assertEquals("M", Converter.convertToRoman(1000));
    }

    @Test
    void whenArabic_1987_ThenRoman_MCMLXXXVII() {
        Assertions.assertEquals("MCMLXXXVII", Converter.convertToRoman(1987));
    }

    @Test
    void whenArabic_2499_ThenRoman_MMCDXCIX() {
        Assertions.assertEquals("MMCDXCIX", Converter.convertToRoman(2499));
    }

    @Test
    void whenArabic_3999_ThenRoman_MMMCMXCIX() {
        Assertions.assertEquals("MMMCMXCIX", Converter.convertToRoman(3999));
    }
}