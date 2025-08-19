package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C14PB;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("homepage_mediumvideo_first_feed_read_opt")
/* loaded from: classes37.dex */
public final class MLChannelFirstFeedReadOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C14PB LIZ = new C14PB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(494));

    public static C14PB LIZ() {
        return (C14PB) LIZIZ.getValue();
    }
}
