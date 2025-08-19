package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.mlvideo.global;

import X.AbstractC8145030a;
import X.C030M;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MLFeedCountInLifeProvider extends AbstractC8145030a {
    public static final MLFeedCountInLifeProvider c = new MLFeedCountInLifeProvider();
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(482));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(481));
    public static int f = Integer.MIN_VALUE;
    public static final String g = "medium_video_feed_index_in_life";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return g;
    }

    public final int LJIIJ() {
        if (f == Integer.MIN_VALUE) {
            f = ((Number) e.getValue()).intValue();
        }
        return f;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LIZ(Integer.valueOf(LJIIJ()));
    }
}
