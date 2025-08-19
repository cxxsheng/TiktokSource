package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("mp_feed_anchor_optimize")
/* loaded from: classes37.dex */
public final class MiniAppFeedAnchorOptimizeAB {

    @Group(isDefault = true, value = "视频锚点单行，无评论区锚点优化版本")
    public static final int DEFAULT = 0;

    @Group("视频锚点单行，有评论区锚点优化版本")
    public static final int ENABLE_COMMENT_ANCHOR_OPT = 1;

    @Group("视频锚点双行，有评论区锚点优化版本")
    public static final int ENABLE_VIDEO_AND_COMMENT_ANCHOR_OPT = 2;
    public static final MiniAppFeedAnchorOptimizeAB INSTANCE = new MiniAppFeedAnchorOptimizeAB();
    public static final Lazy enableCommentAnchorOpt$delegate;
    public static final Lazy enableVideoAnchorOpt$delegate;
    public static final Lazy optType$delegate;

    public final boolean getEnableCommentAnchorOpt() {
        return ((Boolean) enableCommentAnchorOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableVideoAnchorOpt() {
        return ((Boolean) enableVideoAnchorOpt$delegate.getValue()).booleanValue();
    }

    public final int getOptType() {
        return ((Number) optType$delegate.getValue()).intValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        optType$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(479));
        enableVideoAnchorOpt$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(478));
        enableCommentAnchorOpt$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS339S0000000_41.get$arr$(477));
    }
}
