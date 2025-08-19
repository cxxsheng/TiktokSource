package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class u0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ a1 a;
    public final /* synthetic */ v0 b;

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            l0 l0Var = this.b.b;
            if (l0Var != null) {
                this.a.b();
                ((y0) l0Var).a.countDown();
            }
        }
    }

    public u0(v0 v0Var, a1 a1Var) {
        this.b = v0Var;
        this.a = a1Var;
    }
}
