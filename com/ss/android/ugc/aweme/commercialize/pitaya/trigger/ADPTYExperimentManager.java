package com.ss.android.ugc.aweme.commercialize.pitaya.trigger;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ADPTYExperimentManager {
    public final Aweme LIZ;
    public final Lazy LIZIZ;

    public ADPTYExperimentManager(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 265));
    }
}
