package com.vivo.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.b.b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ m c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a);
        this.c.c(this.b);
    }

    public o(m mVar, com.vivo.push.b.b bVar, String str) {
        this.c = mVar;
        this.a = bVar;
        this.b = str;
    }
}
