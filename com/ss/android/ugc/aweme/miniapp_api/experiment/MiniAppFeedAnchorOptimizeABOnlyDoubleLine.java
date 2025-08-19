package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("mp_feed_anchor_double_line")
/* loaded from: classes36.dex */
public final class MiniAppFeedAnchorOptimizeABOnlyDoubleLine {

    @Group(isDefault = true, value = "视频锚点默认双行")
    public static final int DEFAULT = 1;

    @Group("视频锚点双行")
    public static final int ENABLE_VIDEO_ANCHOR_OPT = 1;
    public static final MiniAppFeedAnchorOptimizeABOnlyDoubleLine INSTANCE = new MiniAppFeedAnchorOptimizeABOnlyDoubleLine();
    public static final Lazy enableVideoAnchorOpt$delegate;
    public static final Lazy optType$delegate;

    public final boolean getEnableVideoAnchorOpt() {
        return ((Boolean) enableVideoAnchorOpt$delegate.getValue()).booleanValue();
    }

    public final int getOptType() {
        return ((Number) optType$delegate.getValue()).intValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        optType$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(638));
        enableVideoAnchorOpt$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(637));
    }
}
