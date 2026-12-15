package lpr;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LprTasksTest {
    @ParameterizedTest
    @ValueSource(strings = {"alice", "Alice_42", "Z99", "abc_"})
    void acceptsSupportedUsernameFormats(String username) {
        assertTrue(LprTasks.isValidUsername(username));
    }

    @Test
    void acceptsThreeCharacters() {
        assertTrue(LprTasks.isValidUsername("abc"));
    }

    @Test
    void rejectsTwoCharacters() {
        assertFalse(LprTasks.isValidUsername("ab"));
    }

    @Test
    void acceptsTwentyCharacters() {
        assertTrue(LprTasks.isValidUsername("a".repeat(20)));
    }

    @Test
    void rejectsTwentyOneCharacters() {
        assertFalse(LprTasks.isValidUsername("a".repeat(21)));
    }

    @ParameterizedTest
    @NullAndEmptySource
    void rejectsMissingUsername(String username) {
        assertFalse(LprTasks.isValidUsername(username));
    }

    @Test
    void rejectsLeadingDigit() {
        assertFalse(LprTasks.isValidUsername("1alice"));
    }

    @Test
    void rejectsLeadingUnderscore() {
        assertFalse(LprTasks.isValidUsername("_alice"));
    }

    @ParameterizedTest
    @ValueSource(strings = {" alice", "alice ", "al ice", "alice\n"})
    void rejectsWhitespace(String username) {
        assertFalse(LprTasks.isValidUsername(username));
    }

    @ParameterizedTest
    @ValueSource(strings = {"al-ice", "al.ice", "André"})
    void rejectsCharactersOutsideAllowedAlphabet(String username) {
        assertFalse(LprTasks.isValidUsername(username));
    }
}
