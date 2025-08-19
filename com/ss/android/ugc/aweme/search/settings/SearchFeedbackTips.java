package com.ss.android.ugc.aweme.search.settings;

import X.C637302Tw;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

/* loaded from: classes49.dex */
public final class SearchFeedbackTips {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(380));
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        new C637302Tw("search_base_config.search_feedback_tips.top", Double.valueOf(0.0d));
        new C637302Tw("search_base_config.search_feedback_tips.bottom", Double.valueOf(0.5d));
        new C637302Tw("search_base_config.search_feedback_tips.duration", 5000L);
        new C637302Tw("search_base_config.search_feedback_tips.text", "点击可进行问题反馈");
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(381));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(382));
    }
}
