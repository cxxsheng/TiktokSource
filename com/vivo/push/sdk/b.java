package com.vivo.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.m;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.restructure.a.a a;
    public final /* synthetic */ a b;

    @Override // java.lang.Runnable
    public final void run() {
        com.vivo.push.restructure.a.a().a(this.b.a);
        t.d("CommandWorker", " handleMessage type: ".concat(String.valueOf(this.a.j())));
        m.a().a(this.b.a);
        com.vivo.push.restructure.a.a().d().a(this.a);
    }

    public b(a aVar, com.vivo.push.restructure.a.a aVar2) {
        this.b = aVar;
        this.a = aVar2;
    }
}
