package app.emberglass;

/**
 * Correction for a speck on the lens of one particular P2 Pro (this fork's camera). The speck hides a small share
 * alpha of the scene behind the warmer lens: measured = (1 - alpha) * scene + alpha * lens. Alpha is the measured
 * shape, not a formula: a flat disc with a sharp edge and a faint halo, averaged from plain walls at 21 to 31 C.
 */
final class Dust {
    static final float LENS_C = 36.8f;
    private static final int X0 = 150, Y0 = 35, ZERO = 24;   // table corner in raw sensor pixels, level of alpha 0
    private static final float STEP = 0.0003f;
    /** One character per pixel, from '#', skipping the backslash. */
    private static final String[] TABLE = {
            ";;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;;;;;;;<<;9889:;;;;;;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;<<<<<=?>;85579::;;;;;;;;;;;;;;",
            ";;;;;;;;;;;;;:;<=??@@@@=8436889;=<;;;;;;;;;;;",
            ";;;;;;;;;;;:;;:;>?AAA?=;7325778;>=;;;;;;;;;;;",
            ";;;;;;;;;;;;==;=><===;7311158669;;9:;;;;;;;;;",
            ";;;;;;;;;=<<=<:<:545871,,-/364248989::;;;;;;;",
            ";;;;;;;;<<;9953330//362-,--.../267799::;;;;;;",
            ";;;;;;;:<=;84.,,-/017<91...*'*.13347:;:;;;;;;",
            ";;;;;;;:<?=82-++-269>B@931/*'*..-.26:<;;;;;;;",
            ";;;;;;:9;;8520/039=?DGEA<840/0/+)+169;;;:;;;;",
            ";;;;<;99:7201247=DEFKLIGEB?<;:5/+,279;<:9:;;;",
            ";;;;<<:;;71036:@GNOQVUOLMMKHEC<6226:;<<:89;;;",
            ";;;;;=;9:966;@DIOW[_caZWXXWSOJC<646:999878:;;",
            ";;;::<;77:<?CIOTZbgjnmheddb^XSKB94577666779;;",
            ";;;::==88=BGJOXafjmpsspmlmjd_YRG=768:977768:;",
            ";;;:;=<77=EKNS^glnnoqqnmorpid_WLA:9:<;98557:;",
            ";;::;<:44<FMQXbhmpnkjighlppmhc]RH@;887775579;",
            ";;::<>;65=FNT]fknolhfeeghikljf`WOHA:42476789;",
            ";;9;?@<9=DJPWainnlihgfghfcdhjg`WQLHA9569;=<:;",
            ";;:=BB=>EMRU[cjmlhegiihhdaafhf`XROKE<8:=@A?;;",
            ";;;>B@=@ENV[`dghfcbeiihea^`dfeb]XTME<8:?BC@<:",
            ";;;>@>=>BJT_egfcaaadgihc[Y]aeeb_[VNF<79>AB@<:",
            ";;:<?>=>AGR`imlgddefiiie]WZafgda[TNG=89=@B?;:",
            ";;:;===@BGR^gnqokiijlljf_Y[chihe]RMH?88;AB>;;",
            ";;;;<=?BEIR[cjprpliimnjfb^afjkkg]SNI@98:==;:;",
            ";;<=>>@DGJPW^enuvpigjkjheadilnldZSMG?::;;99:;",
            ";;<=@BCFHJOUZakvyunihhjkgdfjmnj`WPJC=:;==;::;",
            ";;;=ADEGHIMSW^gqwxuokjnplhijjid[SMHB;89;=<;;;",
            ";;;<@CDEFFHMSYahmswvsqturmigea]UNKID=98:;;;;;",
            ";;;;>ACDDDCGNRVZ`gnststvrlfa_ZVNHFFD@>=<<;:;;",
            ";;;;<@DFECABFIKOV[afijkkgb^XWWSKDAAAAA>==;;;;",
            ";;;;<>BEDA><>BEJORTVY[[ZWTRNOPOHA=<>@?<;<;;;;",
            ";;;;<=?BB?;77=BHKLKKNPONLJHFGGEA><<>?><;;;;;;",
            ";;;;;=>?AA;439?FIIHGGIIHEA??A?::=>?AB?=<;;;;;",
            ";;;;;;<<>@<536;?BDFDBDED@<87;936<=<?@><<;;;;;",
            ";;;;;;;<<=<744789:>><=@?<7326613887;>><<;;;;;",
            ";;;;;;;<<<<:76542255457741016843457:==<;;;;;;",
            ";;;;;;;;<<<<;9740/12/.//-+-28:74468:<;;;;;;;;",
            ";;;;;;;;;;<<<;:941342.--++.4;>;669:;;;;;;;;;;",
            ";;;;;;;;;;;<<<;;8668620/..27<>;88:;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;;99:;97643368:;:9:;;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;;;;<;:998789::;:;;;;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;;;;;;::::::;;;;;;;;;;;;;;;;;;;",
            ";;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;"
    };

    private Dust() { }

    /** Alpha for each raw sensor pixel; slightly negative in the halo. */
    static float[] alpha(int w, int h) {
        float[] a = new float[w * h];
        for (int y = 0; y < TABLE.length; y++)
            for (int x = 0; x < TABLE[y].length(); x++) {
                int c = TABLE[y].charAt(x);
                a[(Y0 + y) * w + X0 + x] = (c - '#' - (c > 92 ? 1 : 0) - ZERO) * STEP;
            }
        return a;
    }

    static float fix(float c, float alpha) { return (c - alpha * LENS_C) / (1 - alpha); }
}
