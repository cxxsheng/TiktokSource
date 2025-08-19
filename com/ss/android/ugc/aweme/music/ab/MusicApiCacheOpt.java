package com.ss.android.ugc.aweme.music.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("music_api_cache_opt")
/* loaded from: classes22.dex */
public final class MusicApiCacheOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(403));

    public static int LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            return ((Number) lazy.getValue()).intValue();
        }
        return 16;
    }
}
