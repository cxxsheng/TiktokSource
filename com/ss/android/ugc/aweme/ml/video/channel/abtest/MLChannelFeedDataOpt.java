package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C965120b75;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("homepage_mediumvideo_feed_date_opt")
/* loaded from: classes17.dex */
public final class MLChannelFeedDataOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C965120b75 LIZ = new C965120b75();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(751));

    public static C965120b75 LIZ() {
        return (C965120b75) LIZIZ.getValue();
    }
}
