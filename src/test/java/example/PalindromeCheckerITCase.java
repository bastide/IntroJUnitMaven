package example;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Un test d'intégration qui utilise une classe et sa dépendance
 */
public class PalindromeCheckerITCase {
    // On déclare les objets nécessaires aux tests
    PalindromeCheckerDI checker;
    Inversor inversor;

    @BeforeEach
    public void setUp() {
        // On crée la dépendance
        inversor = new Inversor();
        // On crée l'objet à tester en injectant la dépendance
        checker = new PalindromeCheckerDI(inversor);
    }

    @AfterEach
    public void tearDown() {
        checker = null;
        inversor = null;
    }

    @Test
    void testVraiPalindrome() {
        assertTrue(checker.estPalindrome("kayak"),
                "'kayak' est un palindrome");
    }

    @Test
    void testFauxPalindrome() {
        assertFalse(checker.estPalindrome("Bastide"),
                "'Bastide' n'est pas un palindrome");
    }


}
