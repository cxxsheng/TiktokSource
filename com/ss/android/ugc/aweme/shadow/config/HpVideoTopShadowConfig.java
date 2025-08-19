package com.ss.android.ugc.aweme.shadow.config;

import X.C2370501Hk5;
import X.C2370541Hk9;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("hp_video_top_shadow_config")
/* loaded from: classes49.dex */
public final class HpVideoTopShadowConfig {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = 1442840576;

    @Group(isDefault = true, value = "线上对照")
    public static final C2370501Hk5 LIZJ = new C2370501Hk5(false, 0, null);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(387));

    public static C2370541Hk9 LIZ() {
        return ((C2370501Hk5) LIZLLL.getValue()).LIZIZ();
    }

    public static boolean LIZIZ() {
        return ((C2370501Hk5) LIZLLL.getValue()).LIZ();
    }
}
