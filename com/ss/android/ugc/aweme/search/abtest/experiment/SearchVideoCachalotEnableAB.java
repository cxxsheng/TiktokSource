package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_video_cachalot_enable")
/* loaded from: classes20.dex */
public final class SearchVideoCachalotEnableAB {
    public static final SearchVideoCachalotEnableAB INSTANCE = new SearchVideoCachalotEnableAB();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(569));

    public final int getCachalotType() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
