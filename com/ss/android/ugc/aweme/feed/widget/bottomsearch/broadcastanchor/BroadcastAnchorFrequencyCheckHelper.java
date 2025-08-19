package com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BroadcastAnchorFrequencyCheckHelper {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public BroadcastAnchorFrequencyCheckHelper(String TAG) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.LIZ = TAG;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(868));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(623));
    }

    public final void LIZ(long j, String str) {
        ((Keva) this.LIZJ.getValue()).storeLong(str, j);
    }
}
