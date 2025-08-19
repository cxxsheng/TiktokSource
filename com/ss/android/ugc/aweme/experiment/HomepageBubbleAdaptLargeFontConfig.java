package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_bubble_adapt_large_font_config")
/* loaded from: classes12.dex */
public final class HomepageBubbleAdaptLargeFontConfig {
    public static final Map<String, Float> LIZ;
    public static final Map<String, Float> LIZIZ;

    @Group("实验组 v1，放大倍率：1倍、1.15倍、1.3倍")
    public static final int LIZJ;

    @Group("实验组 v2，放大倍率：1倍、1.15倍、1.15倍")
    public static final int LIZLLL;
    public static final Lazy LJ;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(1.15f);
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("0", fValueOf), TuplesKt.to("115", fValueOf2), TuplesKt.to("130", Float.valueOf(1.3f)));
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("0", fValueOf), TuplesKt.to("115", fValueOf2), TuplesKt.to("130", fValueOf2));
        LIZJ = 1;
        LIZLLL = 2;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(233));
    }

    public static float LIZ(String fontModeId) {
        Float f;
        Intrinsics.checkNotNullParameter(fontModeId, "fontModeId");
        int iIntValue = ((Number) LJ.getValue()).intValue();
        if (iIntValue == LIZJ) {
            Float f2 = LIZ.get(fontModeId);
            if (f2 != null) {
                return f2.floatValue();
            }
            return 1.0f;
        }
        if (iIntValue == LIZLLL && (f = LIZIZ.get(fontModeId)) != null) {
            return f.floatValue();
        }
        return 1.0f;
    }
}
