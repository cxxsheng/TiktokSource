package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C0G0D;
import X.C192189100q;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("c2_preview_window_layout_config")
/* loaded from: classes33.dex */
public final class C2PreviewWindowLayoutConfig {

    @Group(isDefault = true, value = "小窗视图布局配置")
    public static final C192189100q LIZ = new C192189100q("去「双列」探索更多", "去「单列」探索更多", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), 0, 0, Float.valueOf(0.0f), 0, 0, 0, "#000000", Float.valueOf(0.8f), Float.valueOf(0.0f));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(122));

    public static C192189100q LIZIZ() {
        return (C192189100q) LIZIZ.getValue();
    }

    public static boolean LIZJ() {
        Integer numLIZLLL = LIZIZ().LIZLLL();
        if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        Integer numLJFF = LIZIZ().LJFF();
        if (numLJFF != null && numLJFF.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static float LJ() {
        Float fLJI = LIZIZ().LJI();
        if (fLJI != null) {
            return fLJI.floatValue();
        }
        return 0.8f;
    }

    public static boolean LIZ() {
        Integer numLJIIIIZZ;
        Integer numLJIIIIZZ2 = LIZIZ().LJIIIIZZ();
        if (((numLJIIIIZZ2 != null && numLJIIIIZZ2.intValue() == 1) || ((numLJIIIIZZ = LIZIZ().LJIIIIZZ()) != null && numLJIIIIZZ.intValue() == 2)) && C0G0D.LJI(LIZIZ().LJIIJ()) > 0) {
            return true;
        }
        return false;
    }
}
