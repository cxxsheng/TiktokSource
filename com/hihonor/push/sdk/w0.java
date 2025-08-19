package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class w0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ a1 a;
    public final /* synthetic */ x0 b;

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.b.c) {
            Object obj = this.b.b;
            if (obj != null) {
                this.a.c();
                ((y0) obj).a.countDown();
            }
        }
    }

    public w0(x0 x0Var, a1 a1Var) {
        this.b = x0Var;
        this.a = a1Var;
    }
}
