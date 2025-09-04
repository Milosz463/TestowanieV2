public class szyfrKwadratem {
    public static String szyfrKwadratem(String slowo) {
        String zaszyfrowane = "";
        int kwadrat = 0;
        while (kwadrat * kwadrat < slowo.length()) {
            kwadrat++;
        }
        while(kwadrat*kwadrat>slowo.length()){
            slowo=slowo+" ";
        }
        for (int i = 0; i < kwadrat; i++) {
            for (int j = 0; j < kwadrat; j++) {
                zaszyfrowane = zaszyfrowane + slowo.charAt(i + kwadrat*j);
                }

        }
        return zaszyfrowane.trim();
    }
}
