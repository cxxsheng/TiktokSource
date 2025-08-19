package com.ss.android.ugc.aweme.commercialize.pitaya.utils;

import X.C19BE;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS517S0200000_44;

/* loaded from: classes40.dex */
public final class RetryTaskWorker$attemptTask$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C19BE a;
    public final /* synthetic */ Function1<Boolean, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public RetryTaskWorker$attemptTask$1(C19BE c19be, Function1<? super Boolean, Unit> function1) {
        this.a = c19be;
        this.b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19BE c19be = this.a;
        c19be.LIZJ.invoke(new ALambdaS517S0200000_44(c19be, (C19BE) this.b, (Function1<? super Boolean, Unit>) 16));
    }
}
