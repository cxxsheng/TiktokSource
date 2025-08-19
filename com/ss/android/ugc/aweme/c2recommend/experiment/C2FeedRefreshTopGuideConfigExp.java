package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("feed_refresh_top_guide_config")
/* loaded from: classes40.dex */
public final class C2FeedRefreshTopGuideConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2RecTopTabRefreshGuideConfig LIZ = new C2RecTopTabRefreshGuideConfig(false, "hot_refresh_guide_bubble", "点击推荐「刷新」内容");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(264));
}
