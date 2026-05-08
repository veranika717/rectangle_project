
import org.example.RectanglePointAnalyzer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RectanglePointAnalyzerTest {

    private static final String INSIDE =
            "Point is INSIDE the rectangle";

    private static final String OUTSIDE =
            "Point is OUTSIDE the rectangle";

    private static final String HORIZONTAL =
            "Point belongs to the HORIZONTAL border of the rectangle";

    private static final String VERTICAL =
            "Point belongs to the VERTICAL border of the rectangle";

    private static final String CORNER =
            "Point belongs to a CORNER of the rectangle";


    @Test
    void testInside() {
        assertEquals(INSIDE,
                RectanglePointAnalyzer.analyzePointPosition(0, 0));
    }

    @Test
    void testOutside() {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition(10, 10));
    }

    @Test
    void testMaxIntegerValues() {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition(Integer.MAX_VALUE, Integer.MAX_VALUE));
    }

    @Test
    void testMinIntegerValues() {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
    @Test
    void testCharValues() {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition('a', 'b'));
    }
    @Test
    void testNearHorizontalBorderInside() {
        assertEquals(INSIDE,
                RectanglePointAnalyzer.analyzePointPosition(0, 3));
    }

    @Test
    void testNearHorizontalBorderOutside() {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition(0, 5));
    }


    @ParameterizedTest
    @CsvSource({
            "0, -4",
            "0, 4",
            "2, -4",
            "-2, 4"
    })
    void testHorizontalBorder(int x, int y) {
        assertEquals(HORIZONTAL,
                RectanglePointAnalyzer.analyzePointPosition(x, y));
    }

    @ParameterizedTest
    @CsvSource({
            "-3, 0",
            "-3, 2",
            "3, 0",
            "3, -2"
    })
    void testVerticalBorder(int x, int y) {
        assertEquals(VERTICAL,
                RectanglePointAnalyzer.analyzePointPosition(x, y));
    }

    @ParameterizedTest
    @CsvSource({
            "-3, -4",
            "3, -4",
            "-3, 4",
            "3, 4"
    })
    void testCorners(int x, int y) {
        assertEquals(CORNER,
                RectanglePointAnalyzer.analyzePointPosition(x, y));
    }

    @ParameterizedTest
    @CsvSource({
            "-5, 0",
            "5, 1",
            "0, -6",
            "0, 6"
    })

    void testOutsidePoints(int x, int y) {
        assertEquals(OUTSIDE,
                RectanglePointAnalyzer.analyzePointPosition(x, y));
    }

    static Stream<org.junit.jupiter.params.provider.Arguments> insidePointsProvider() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of(0, 0),
                org.junit.jupiter.params.provider.Arguments.of(2, 2),
                org.junit.jupiter.params.provider.Arguments.of(-1, -3)
        );
    }

    @ParameterizedTest
    @MethodSource("insidePointsProvider")
    void testMultipleInsidePoints(int x, int y) {
        assertEquals(INSIDE,
                RectanglePointAnalyzer.analyzePointPosition(x, y));
    }
}