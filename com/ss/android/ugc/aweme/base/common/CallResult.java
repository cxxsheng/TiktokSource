package com.ss.android.ugc.aweme.base.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class CallResult<R> {
    public R LIZ;

    public final Function1<Throwable, Unit> LIZ() {
        return new ALambdaS906S0100000_22((CallResult) this, 344);
    }

    public final Function1<R, Unit> LIZIZ() {
        return new ALambdaS906S0100000_22((CallResult) this, 345);
    }
}
