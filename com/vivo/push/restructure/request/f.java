package com.vivo.push.restructure.request;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ b a;
    public final /* synthetic */ e b;

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.a;
        if (bVar != null && bVar.b() != null) {
            this.a.b().a(1003);
        }
    }

    public f(e eVar, b bVar) {
        this.b = eVar;
        this.a = bVar;
    }
}
