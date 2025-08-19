package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.b.m a;
    public final /* synthetic */ p b;

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.b;
        ((aa) pVar).b.onListTags(pVar.a, this.a.i(), this.a.d(), this.a.h());
    }

    public q(p pVar, com.vivo.push.b.m mVar) {
        this.b = pVar;
        this.a = mVar;
    }
}
