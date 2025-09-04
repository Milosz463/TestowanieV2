import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class liczbyPierwszeTest {

    @Test
    void liczbaPierwszaPrawda() {
        Assertions.assertEquals(true,liczbyPierwsze.liczbaPierwsza(17));
    }
    @Test
    void liczbaPierwszaFalse() {
        Assertions.assertEquals(false,liczbyPierwsze.liczbaPierwsza(6));
    }
    @Test
    void liczbaPierwszaPotega() {
        Assertions.assertEquals(false,liczbyPierwsze.liczbaPierwsza(6));
    }
    @Test
    void liczbaPierwszaUlamki() {
        Assertions.assertEquals(false,liczbyPierwsze.liczbaPierwsza(6));
    }
}