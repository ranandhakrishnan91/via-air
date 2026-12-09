package com.viaair.mobile;
import org.junit.Test;import static org.junit.Assert.*;
public class SessionTest { @Test public void timeout(){Session s=new Session("A,B",0);assertFalse(s.expired(5999));assertTrue(s.expired(6000));assertEquals(3,s.remaining(3000));} @Test public void authentication(){Session s=new Session("A,B",0);assertFalse(s.accept("A",100));assertFalse(s.accept("A",200));assertTrue(s.accept("B",300));assertTrue(s.active);} @Test public void reset(){Session s=new Session("A,B",0);s.activity(5000);assertFalse(s.expired(6000));assertTrue(s.expired(11000));} }
