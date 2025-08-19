package com.ss.android.ugc.aweme.main;

import X.C1BTA;

/* loaded from: classes17.dex */
public class BaseMainPageExperimentHelper {
    public static int[] LIZ;

    public static boolean LIZ() {
        return C1BTA.LIZIZ.LJIIJ("homepage_familiar", "homepage_home");
    }

    public static boolean LIZIZ() {
        if (C1BTA.LIZIZ.LJIJJLI("homepage_familiar") == "homepage_bottom") {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        return C1BTA.LIZIZ.LJIIJ("homepage_nearby", "homepage_home");
    }

    public static boolean LIZLLL() {
        if (C1BTA.LIZIZ.LJIJJLI("homepage_nearby") == "homepage_bottom") {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        C1BTA c1bta = C1BTA.LIZIZ;
        if (!c1bta.LJIIJ("homepage_mall", "homepage_home") && !c1bta.LJIIJ("homepage_mall", "homepage_bottom")) {
            return false;
        }
        return true;
    }
}
