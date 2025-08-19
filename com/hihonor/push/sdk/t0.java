package com.hihonor.push.sdk;

import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class t0<TResult> implements j0<TResult> {
    public Executor a;
    public k0<TResult> b;
    public final Object c = new Object();

    @Override // com.hihonor.push.sdk.j0
    public final void a(a1 a1Var) {
        this.a.execute(new s0(this, a1Var));
    }

    public t0(Executor executor, k0<TResult> k0Var) {
        this.b = k0Var;
        this.a = executor;
    }
}
