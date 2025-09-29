/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package rules;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * JUnit tests for RulesOf6005.
 */
public class RulesOf6005Test {

    @Test
    public void testSelfWrittenCode() {
        // writtenByYourself = true → always allowed
        assertTrue(RulesOf6005.mayUseCodeInAssignment(true, false, false, false, false));
        assertTrue(RulesOf6005.mayUseCodeInAssignment(true, true, true, true, true));
    }

    @Test
    public void testImplementationRequired() {
        // If implementation is required, cannot copy others’ code
        assertFalse(RulesOf6005.mayUseCodeInAssignment(false, true, false, true, true));
    }

    @Test
    public void testCourseWorkNotAllowed() {
        // Coursework by others → not allowed
        assertFalse(RulesOf6005.mayUseCodeInAssignment(false, true, true, true, false));
    }

    @Test
    public void testPublicAndCitedCodeAllowed() {
        // Public + cited + not coursework + implementation not required → allowed
        assertTrue(RulesOf6005.mayUseCodeInAssignment(false, true, false, true, false));
    }

    @Test
    public void testPublicButNotCitedCodeNotAllowed() {
        // Public but not cited → not allowed
        assertFalse(RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
    }

    @Test
    public void testPrivateCodeNotAllowed() {
        // Not available to others → not allowed even if cited
        assertFalse(RulesOf6005.mayUseCodeInAssignment(false, false, false, true, false));
    }
}