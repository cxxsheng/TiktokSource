package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class z0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ n0 a;
    public final /* synthetic */ Callable b;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.a((n0) this.b.call());
        } catch (Exception e) {
            this.a.a(e);
        }
    }

    public z0(n0 n0Var, Callable callable) {
        this.a = n0Var;
        this.b = callable;
    }
}
