package com.ss.android.ugc.aweme.player.ab.abs;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("search_result_unable_video_preload")
/* loaded from: classes18.dex */
public final class SearchResultDisableVideoPreload {
    public static final SearchResultDisableVideoPreload LIZ = new SearchResultDisableVideoPreload();

    @Group("非容器化不预加载")
    public static final int LIZIZ = 1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS322S0000000_24.get$arr$(564));

    public static final boolean getDisable() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
