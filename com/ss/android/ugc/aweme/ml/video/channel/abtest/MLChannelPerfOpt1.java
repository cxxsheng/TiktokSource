package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C1700690uFU;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("ml_channel_perf_1d0")
/* loaded from: classes28.dex */
public final class MLChannelPerfOpt1 {

    @Group(isDefault = true, value = "默认为空")
    public static final C1700690uFU LIZ = new C1700690uFU(0, 0, 0, 0, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(503));

    public static C1700690uFU LIZ() {
        return (C1700690uFU) LIZIZ.getValue();
    }
}
