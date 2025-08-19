package com.ss.android.ugc.aweme.mix.recommend.model;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecommendPageSwipeGuideManage {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(363));

    public static void LIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (z) {
            ((Keva) LIZ.getValue()).storeInt(key, 100);
        } else {
            Lazy lazy = LIZ;
            ((Keva) lazy.getValue()).storeInt(key, ((Keva) lazy.getValue()).getInt(key, 0) + 1);
        }
    }
}
