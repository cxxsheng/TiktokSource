package com.ss.android.ugc.aweme.homepage.experiment;

import X.C2179101A9x;
import X.C2179111A9y;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("hp_top_bar_mask_whitelist")
/* loaded from: classes42.dex */
public final class HomePageShadowConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(315));

    public static C2179111A9y LIZ() {
        return (C2179111A9y) LIZ.getValue();
    }

    public static boolean LIZIZ() {
        C2179111A9y c2179111A9yLIZ;
        if (LIZ() != null && (c2179111A9yLIZ = LIZ()) != null && c2179111A9yLIZ.LIZ() != null) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        C2179101A9x c2179101A9xLIZ;
        String strLIZJ;
        C2179111A9y c2179111A9yLIZ = LIZ();
        if (c2179111A9yLIZ != null && (c2179101A9xLIZ = c2179111A9yLIZ.LIZ()) != null && (strLIZJ = c2179101A9xLIZ.LIZJ()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ);
        }
        return 671088640;
    }
}
