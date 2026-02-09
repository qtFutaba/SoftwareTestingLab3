package com.baarsch_bytes;

import com.baarsch_bytes.Exceptions.NightReservationException;
import com.baarsch_bytes.Exceptions.AgeInvalidException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReserveMyParkTest {

    //-----------------------------------------------------------------------------------------------------------------------------------------------
    //EQUIVALENCE PARTITION
    //-----------------------------------------------------------------------------------------------------------------------------------------------
    // I determined that all the equivalence partition based tests ultimately were redundant after finishing the boundary value and decision table charts.

    //-----------------------------------------------------------------------------------------------------------------------------------------------
    //BOUNDARY VALUE
    //-----------------------------------------------------------------------------------------------------------------------------------------------
    @Test
    void tci_two_one() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        assertThrows(NightReservationException.class, () -> {reserveMyPark.calculateStayPrice(0,25,true,false);});
    }

    @Test
    void tci_two_two() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        assertThrows(NightReservationException.class, () -> {reserveMyPark.calculateStayPrice(15,25,true,false);});
    }

    @Test
    void tci_two_three() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        assertThrows(AgeInvalidException.class, () -> {reserveMyPark.calculateStayPrice(6,-1,true,false);});
    }

    @Test
    void tci_two_four() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(15, reserveMyPark.calculateStayPrice(1,0,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_two_five() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(340, reserveMyPark.calculateStayPrice(14,12,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_two_six() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(290, reserveMyPark.calculateStayPrice(6,13,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_two_seven() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(290, reserveMyPark.calculateStayPrice(6,64,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_two_eight() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(230, reserveMyPark.calculateStayPrice(6,65,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    //-----------------------------------------------------------------------------------------------------------------------------------------------
    //DECISION TABLE
    //-----------------------------------------------------------------------------------------------------------------------------------------------
    @Test
    void tci_three_one() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(140, reserveMyPark.calculateStayPrice(6,6,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_two() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(126, reserveMyPark.calculateStayPrice(6,6,true,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_three() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(135, reserveMyPark.calculateStayPrice(6,6,false,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    void tci_three_four() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(150, reserveMyPark.calculateStayPrice(6,6,false,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_five() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(261, reserveMyPark.calculateStayPrice(6,25,true,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_six() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(290, reserveMyPark.calculateStayPrice(6,25,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_seven() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(270, reserveMyPark.calculateStayPrice(6,25,false,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_eight() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(300, reserveMyPark.calculateStayPrice(6,25,false,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_nine() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(207, reserveMyPark.calculateStayPrice(6,90,true,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_ten() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(230, reserveMyPark.calculateStayPrice(6,90,true,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_eleven() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(216, reserveMyPark.calculateStayPrice(6,90,false,true));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void tci_three_twelve() {
        ReserveMyPark reserveMyPark = new ReserveMyPark();
        try {
            assertEquals(240, reserveMyPark.calculateStayPrice(6,90,false,false));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



}