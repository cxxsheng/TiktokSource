package com.ss.android.ugc.aweme.feed.experiment;

import X.C14GW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("ad_feed_gaussian_blur_config")
/* loaded from: classes36.dex */
public final class AdFeedGaussianBlurExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final C14GW LIZ = new C14GW(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(379));

    public static C14GW LIZ() {
        return (C14GW) LIZIZ.getValue();
    }
}
