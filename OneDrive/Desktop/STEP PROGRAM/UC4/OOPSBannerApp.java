public class OOPSBannerApp {
    public static void main(String[] args) {
        String[] OOPS = new String[7];
        OOPS[0] = String.join("  ", " *** ", " *** ", " **** ", " ***** ");
        OOPS[1] = String.join("  ", "*   *", "*   *", "*   *", "*     ");
        OOPS[2] = String.join("  ", "*   *", "*   *", "**** ", " ***** ");
        OOPS[3] = String.join("  ", "*   *", "*   *", "*    ", "     *");
        OOPS[4] = String.join("  ", "*   *", "*   *", "*    ", "*    *");
        OOPS[5] = String.join("  ", "*   *", "*   *", "*    ", "*    *");
        OOPS[6] = String.join("  ", " *** ", " *** ", "*    ", " ***** ");
        for (String line : OOPS) {
            System.out.println(line);
        }
    }
}