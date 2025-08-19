package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C1B6R;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("ml_channel_feed_perf_opt")
/* loaded from: classes42.dex */
public final class MLChannelFeedPerfOpt {

    @Group(isDefault = true, value = "默认不调整")
    public static final C1B6R LIZ = new C1B6R();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(413));

    public static C1B6R LIZ() {
        return (C1B6R) LIZIZ.getValue();
    }
}
