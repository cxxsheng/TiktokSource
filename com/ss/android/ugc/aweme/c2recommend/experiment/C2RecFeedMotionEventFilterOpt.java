package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1AA2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_rec_feed_motion_event_filter")
/* loaded from: classes42.dex */
public final class C2RecFeedMotionEventFilterOpt {
    public static final C1AA2 LIZ;

    @Group(isDefault = true, value = "不拦截")
    public static final C1AA2 LIZIZ;
    public static final Map<Integer, Integer> LIZJ;
    public static final Lazy LIZLLL;

    static {
        C1AA2 c1aa2 = new C1AA2(FilterPolicy.FILTER_POLICY_NONE.getPolicy(), null);
        LIZ = c1aa2;
        LIZIZ = c1aa2;
        LIZJ = new LinkedHashMap();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(176));
    }
}
