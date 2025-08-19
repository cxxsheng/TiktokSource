package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C154S;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("ml_channel_feed_cover_downgrade")
/* loaded from: classes37.dex */
public final class MLChannelCoverDowngradeOpt {

    @Group(isDefault = true, value = "默认不调整")
    public static final C154S LIZ = new C154S();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(490));

    public static C154S LIZ() {
        return (C154S) LIZIZ.getValue();
    }
}
