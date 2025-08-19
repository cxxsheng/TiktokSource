package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("ml_video_banner_type_skip_filter")
/* loaded from: classes28.dex */
public final class MLVideoBannerTypeSkipFilter {

    @Group(isDefault = true, value = "默认（榜单banner）")
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("weekly_billboard_banner", "author_billboard_banner");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(524));
}
