
package time;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class TimeTest {

    @ParameterizedTest
    @ValueSource(strings = { "00:01:00:0000", "00:00:59:0000" })
    void testGetTotalSeconds(String candidate) {

        int seconds = Time.getTotalSeconds(candidate);

        assertTrue(seconds == 60 || seconds == 59,
                "The seconds were not calculated properly");
    }

    @Test
    public void testGetTotalSecondsBad() {

        assertThrows(
                StringIndexOutOfBoundsException.class,
                () -> { Time.getTotalSeconds("10:00"); });
    }

    @ParameterizedTest
    @ValueSource(strings = { "00:01:00:0000", "00:00:59:0000" })
    void testGetSeconds(String candidate) {

        int seconds = Time.getSeconds(candidate);

        assertTrue(seconds == 0 || seconds == 59,
                "The seconds were not calculated properly");
    }

    @Test
    public void testGetSecondsBad() {

        assertThrows(
                StringIndexOutOfBoundsException.class,
                () -> { Time.getSeconds("10:00"); });
    }

    @ParameterizedTest
    @ValueSource(strings = { "00:05:00:0000", "00:05:59:0000" })
    void testGetTotalMinutes(String candidate) {

        int minutes = Time.getTotalMinutes(candidate);

        assertTrue(minutes == 5,
                "The minutes were not calculated properly");
    }

    @Test
    public void testGetTotalMinutesBad() {

        assertThrows(
                StringIndexOutOfBoundsException.class,
                () -> { Time.getTotalMinutes("10:00"); });
    }

    @ParameterizedTest
    @ValueSource(strings = { "05:00:00:0000", "05:59:59:0000" })
    void testGetTotalHours(String candidate) {

        int hours = Time.getTotalHours(candidate);

        assertTrue(hours == 5,
                "The hours were not calculated properly");
    }

    @Test
    public void testGetTotalHoursBad() {

        assertThrows(
                StringIndexOutOfBoundsException.class,
                () -> { Time.getTotalHours("10:00"); });
    }
}
