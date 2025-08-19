package com.vivo.push.d;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IPushRequestCallback a;
    public final /* synthetic */ d b;

    @Override // java.lang.Runnable
    public final void run() {
        t.b("delete all profileIds");
        d.a(this.b, "", this.a, 3);
    }

    public g(d dVar, IPushRequestCallback iPushRequestCallback) {
        this.b = dVar;
        this.a = iPushRequestCallback;
    }
}
