package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class z implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.b.r a;
    public final /* synthetic */ y b;

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.b;
        ((aa) yVar).b.onPublish(yVar.a, this.a.i(), this.a.h());
    }

    public z(y yVar, com.vivo.push.b.r rVar) {
        this.b = yVar;
        this.a = rVar;
    }
}
