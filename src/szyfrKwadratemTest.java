import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class szyfrKwadratemTest {

    @Test
    void szyfrKwadratemJesliDlugoscPotegaLiczby() {
        Assertions.assertEquals("peis",szyfrKwadratem.szyfrKwadratem("pies"));
    }
    @Test
    void szyfrKwadratemJesliDlugoscPotegaLiczby2() {
        Assertions.assertEquals("crayy tn",szyfrKwadratem.szyfrKwadratem("cytryna"));
    }
    @Test
    void szyfrKwadratemJesliDlugoscPotegaLiczby3() {
        Assertions.assertEquals("prs rat oma gi",szyfrKwadratem.szyfrKwadratem("programista"));
    }

}