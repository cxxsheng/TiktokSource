package com.bytedance.android.livesdk.livecommerce.largemode;

import X.C0OPO;
import X.C0OPP;
import X.C623100OPh;
import X.C623110OPi;
import X.C623120OPj;
import X.C624180OTl;
import android.util.LruCache;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.largemode.model.LargeModeConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECLiveLargeModeConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(154));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(153));
    public static final Map<String, Map<String, LargeModeConfig>> LIZJ;
    public static final LruCache<String, Map<String, Map<String, ComponentLargeModeConfig>>> LIZLLL;

    static {
        Pair[] pairArr = {TuplesKt.to("PromotionCard", C623120OPj.LIZ), TuplesKt.to("ExplainCard", C623100OPh.LIZ), TuplesKt.to("List", C623110OPi.LIZ)};
        LargeModeConfig largeModeConfig = C624180OTl.LIZ;
        LargeModeConfig largeModeConfig2 = C0OPP.LIZ;
        LargeModeConfig largeModeConfig3 = C0OPO.LIZ;
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("1.0", MapsKt__MapsKt.mapOf(pairArr)), TuplesKt.to("1.15", MapsKt__MapsKt.mapOf(TuplesKt.to("PromotionCard", largeModeConfig), TuplesKt.to("ExplainCard", largeModeConfig2), TuplesKt.to("List", largeModeConfig3))), TuplesKt.to("1.3", MapsKt__MapsKt.mapOf(TuplesKt.to("PromotionCard", largeModeConfig), TuplesKt.to("ExplainCard", largeModeConfig2), TuplesKt.to("List", largeModeConfig3))));
        LIZLLL = new LruCache<>(2);
    }
}
