package com.ss.android.ugc.aweme.feed.experiment;

import X.C20168813p5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("recommend_feed_time_out_exp_config")
/* loaded from: classes36.dex */
public final class RecommendFeedTimeoutExpConfig {

    @Group(isDefault = true, value = "线上对照")
    public static final C20168813p5 LIZ = new C20168813p5(5, 30, 5, 0, "homepage_hot");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(408));
}
