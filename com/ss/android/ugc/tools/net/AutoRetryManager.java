package com.ss.android.ugc.tools.net;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AutoRetryManager {
    public Function0<Boolean> LIZ;
    public final Function0<Unit> LIZIZ;
    public boolean LIZJ;
    public final Function2<NetworkState, NetworkState, Unit> LIZLLL;

    public AutoRetryManager(Function0<Boolean> retryCondition, Function0<Unit> retryCallback) {
        Intrinsics.checkNotNullParameter(retryCondition, "retryCondition");
        Intrinsics.checkNotNullParameter(retryCallback, "retryCallback");
        this.LIZ = retryCondition;
        this.LIZIZ = retryCallback;
        this.LIZLLL = new ALambdaS939S0100000_2(this, 88);
    }
}
