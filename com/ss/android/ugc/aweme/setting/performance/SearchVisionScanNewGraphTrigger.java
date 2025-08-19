package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("search_vision_scan_new_graph_trigger")
/* loaded from: classes9.dex */
public final class SearchVisionScanNewGraphTrigger {
    public static final SearchVisionScanNewGraphTrigger INSTANCE = new SearchVisionScanNewGraphTrigger();

    @Group("打开")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(457));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
