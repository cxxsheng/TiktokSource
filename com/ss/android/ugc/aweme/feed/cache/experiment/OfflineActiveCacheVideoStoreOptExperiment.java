package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("offline_active_cache_video_store_opt")
/* loaded from: classes35.dex */
public final class OfflineActiveCacheVideoStoreOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(536));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2 = false;
        if (LIZ() != 1 && LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        if (LIZ() == 2 || LIZ() == 3) {
            z2 = true;
        }
        LIZJ = z2;
    }
}
