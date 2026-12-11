package it.unibo.deathnote;

import it.unibo.deathnote.api.DeathNote;
import it.unibo.deathnote.impl.DeathNoteImpl;

import java.lang.Thread;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static it.unibo.deathnote.api.DeathNote.RULES;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class TestDeathNote {

    private static final String DANILO_PIANINI="Danilo Pianini";
    private static final String SIMONE_DANGELO="Simone D'angelo";
    private static final int INVALID_TIME=6100;
    private DeathNote deathNote;

    @BeforeEach
    public void setUp(){
        this.deathNote=new DeathNoteImpl();
    }

    @Test
    public void testOutofIndexRules(){
        for(final int index:List.of(-1,0,RULES.size()+1)){
            try {
                deathNote.getRule(index);
                Assertions.fail("Excepton is not thrown.");
            } catch (final IllegalArgumentException e) {
                assertNotNull(e);
                assertFalse(e.getMessage().isBlank());
            }
        }
    }

    @Test
    public void testNoRuleisEmpty(){
        for(int index=1;index<=RULES.size();index++){
            final var rule=deathNote.getRule(index); 
            assertNotNull(rule);
            assertFalse(rule.isBlank());
        }
    }

    @Test
    public void testHumanWillDie(){
        assertFalse(deathNote.isNameWritten(DANILO_PIANINI));
        deathNote.writeName(DANILO_PIANINI);
        assertTrue(deathNote.isNameWritten(DANILO_PIANINI));
        assertFalse(deathNote.isNameWritten(SIMONE_DANGELO));
        assertFalse(deathNote.isNameWritten(""));
    }

    @Test
    public void testCauseofDeath() throws InterruptedException {
        try {
            deathNote.writeDeathCause("Soffucating");
            Assertions.fail("Excepton is not thrown.");
        } catch (final IllegalStateException e) {
            assertNotNull(e);
            assertFalse(e.getMessage().isBlank());
            deathNote.writeName(DANILO_PIANINI);
            assertEquals("heart attack", deathNote.getDeathCause(DANILO_PIANINI));
            deathNote.writeName(SIMONE_DANGELO);
            deathNote.writeDeathCause("karting accident");
            assertEquals("karting accident", deathNote.getDeathCause(SIMONE_DANGELO));
            Thread.sleep(100);
            deathNote.writeDeathCause("suffocating");
            assertEquals("karting accident",deathNote.getDeathCause(SIMONE_DANGELO));
        }
    }

    @Test
    public void testDetails() throws InterruptedException{
        try {
            deathNote.writeDetails("Soffucating");
            Assertions.fail("Excepton is not thrown.");
        } catch (final IllegalStateException e) {
            deathNote.writeName(DANILO_PIANINI);
            assertTrue(deathNote.getDeathDetails(DANILO_PIANINI).isBlank());
            deathNote.writeDetails("ran for too long");
            assertEquals("ran for too long", deathNote.getDeathDetails(DANILO_PIANINI));
            deathNote.writeName(SIMONE_DANGELO);
            Thread.sleep(6100);
            deathNote.writeDetails("used many test before dying");
            assertTrue(deathNote.getDeathDetails(SIMONE_DANGELO).isBlank());
        }
    }
}