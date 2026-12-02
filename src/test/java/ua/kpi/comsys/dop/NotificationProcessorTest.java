package ua.kpi.comsys.dop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NotificationProcessorTest {

    private NotificationProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new NotificationProcessor();
    }

    @Test
    void process_shouldFormatTextMsgCorrectly() {
        Notification notification = new TextMsg("Vlad", "Hello, world!");

        String result = processor.process(notification);

        String expected = """
                Notification: TEXT
                From: Vlad
                Message: Hello, world!""";
        assertEquals(expected, result);
    }

    @Test
    void process_shouldFormatImageMsgCorrectly() {
        Notification notification = new ImageMsg("Egor", "https://example.com/photo.png", 512);

        String result = processor.process(notification);

        String expected = """
                Notification: IMAGE
                From: Egor
                URL: https://example.com/photo.png (512 KB)""";
        assertEquals(expected, result);
    }

    @Test
    void process_shouldFormatAudioMsgCorrectly() {
        Notification notification = new AudioMsg("Alina", 45);

        String result = processor.process(notification);

        String expected = """
                Notification: AUDIO
                From: Alina
                Duration: 45 seconds""";
        assertEquals(expected, result);
    }

    @Test
    void process_shouldThrowExceptionWhenNotificationIsNull() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> processor.process(null)
        );
        assertEquals("Notification cannot be null", exception.getMessage());
    }

    @Test
    void textMsg_shouldValidateFields() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg(null, "Valid text")),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("", "Valid text")),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("   ", "Valid text")),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("Vlad", null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("Vlad", "")),
                () -> assertThrows(IllegalArgumentException.class, () -> new TextMsg("Vlad", "   "))
        );
    }

    @Test
    void imageMsg_shouldValidateFields() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg(null, "https://img.com/1.jpg", 100)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("  ", "https://img.com/1.jpg", 100)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Egor", null, 100)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Egor", "", 100)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Egor", "   ", 100)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Egor", "https://img.com/1.jpg", 0)),
                () -> assertThrows(IllegalArgumentException.class, () -> new ImageMsg("Egor", "https://img.com/1.jpg", -10))
        );
    }

    @Test
    void audioMsg_shouldValidateFields() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg(null, 30)),
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg("", 30)),
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg("   ", 30)),
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg("Alina", 0)),
                () -> assertThrows(IllegalArgumentException.class, () -> new AudioMsg("Alina", -5))
        );
    }
}
