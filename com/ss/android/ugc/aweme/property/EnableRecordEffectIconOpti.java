package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_effect_icon_load_opti")
/* loaded from: classes9.dex */
public final class EnableRecordEffectIconOpti {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final boolean LJIIJJI;
    public static final Lazy LJIIL;
    public static final boolean LJIILIIL;
    public static final boolean LJIILJJIL;
    public static final boolean LJIILL;
    public static final boolean LJIILLIIL;
    public static final boolean LJIIZILJ;
    public static final boolean LJIJ;
    public static final boolean LJIJI;
    public static final boolean LJIJJ;

    static {
        ABManager.getInstance().getIntValue(true, "record_effect_icon_load_opti", 31744, 0);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(298));
        LIZIZ = LIZ(1);
        LIZJ = LIZ(2);
        LIZLLL = LIZ(4);
        LJ = LIZ(8);
        LJFF = LIZ(16);
        LJI = LIZ(32);
        LJII = LIZ(64);
        LJIIIIZZ = LIZ(128);
        LJIIIZ = LIZ(256);
        LJIIJ = LIZ(512);
        LJIIJJI = LIZ(16384);
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(297));
        LJIILIIL = LIZ(32768);
        LJIILJJIL = LIZ(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        LJIILL = LIZ(131072);
        LJIILLIIL = LIZ(262144);
        LJIIZILJ = LIZ(524288);
        LJIJ = LIZ(1048576);
        LJIJI = LIZ(2097152);
        LJIJJ = LIZ(4194304);
    }

    public static boolean LIZ(int i) {
        if ((i & ((Number) LIZ.getValue()).intValue()) != 0) {
            return true;
        }
        return false;
    }
}
