package com.ss.android.ugc.aweme.hamlet.impl.test;

import X.C19787912Nm;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class DebugHelper {
    public static boolean LIZIZ;
    public static Long LIZJ;
    public static String LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIJJI;
    public static int LJIIL;
    public static String LJIILIIL;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public static C19787912Nm LJIILLIIL;
    public static boolean LJIIZILJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(571));
    public static boolean LJIIIZ = true;
    public static boolean LJIIJ = true;

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        if (LIZ()) {
            return LJIIL;
        }
        return 0;
    }

    public static String LIZJ() {
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                return "高";
            }
            return "低";
        }
        return "中";
    }
}
