package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("danmaku_data_lazy_fetch")
/* loaded from: classes12.dex */
public final class DanmakuLateInitAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(295));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
