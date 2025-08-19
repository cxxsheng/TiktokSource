package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("c2_return_feed_bottom_guide_config")
/* loaded from: classes40.dex */
public final class C2ReturnFeedBottomGuideConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2RecReturnFeedBottomGuideConfig LIZ = new C2RecReturnFeedBottomGuideConfig(false, 3, "home_c2_return_feed_guide_bubble", "点击首页「返回单列」");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(279));
}
