package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class s implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.b.n a;
    public final /* synthetic */ r b;

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.b;
        ((aa) rVar).b.onLog(rVar.a, this.a.d(), this.a.e(), this.a.f());
    }

    public s(r rVar, com.vivo.push.b.n nVar) {
        this.b = rVar;
        this.a = nVar;
    }
}
