package com.ss.android.ugc.aweme.playlet.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("awe_show_playlet_splash_ad_enter_inner_from_feed_ab_enable")
/* loaded from: classes12.dex */
public final class PlayletSplashExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
