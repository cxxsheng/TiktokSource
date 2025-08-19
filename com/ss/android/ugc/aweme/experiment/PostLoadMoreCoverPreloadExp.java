package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("post_load_more_cover_preload")
/* loaded from: classes33.dex */
public final class PostLoadMoreCoverPreloadExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(201));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
