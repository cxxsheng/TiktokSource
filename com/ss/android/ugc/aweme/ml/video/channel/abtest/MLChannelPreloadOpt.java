package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C965100b73;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("homepage_mediumvideo_preload_first_feed_opt")
/* loaded from: classes17.dex */
public final class MLChannelPreloadOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C965100b73 LIZ = new C965100b73();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(752));

    public static C965100b73 LIZ() {
        return (C965100b73) LIZIZ.getValue();
    }
}
