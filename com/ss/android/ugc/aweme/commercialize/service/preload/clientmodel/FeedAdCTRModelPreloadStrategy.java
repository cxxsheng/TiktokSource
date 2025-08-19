package com.ss.android.ugc.aweme.commercialize.service.preload.clientmodel;

import X.C13DS;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_ad_ctr_model_preload_strategy")
/* loaded from: classes36.dex */
public final class FeedAdCTRModelPreloadStrategy {

    @Group(isDefault = true, value = "不进行超前预加载")
    public static final C13DS LIZ = new C13DS(false, 2);
    public static final Lazy LIZIZ;

    static {
        new C13DS(true, 2);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(242));
    }
}
