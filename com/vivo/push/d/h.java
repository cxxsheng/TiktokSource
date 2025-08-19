package com.vivo.push.d;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class h implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IPushRequestCallback a;
    public final /* synthetic */ d b;

    @Override // java.lang.Runnable
    public final void run() {
        t.b("query all profileIds");
        if (com.vivo.push.restructure.a.a().g().b() != 0) {
            t.b("core not support sync profileInfo");
            IPushRequestCallback iPushRequestCallback = this.a;
            if (iPushRequestCallback != null) {
                iPushRequestCallback.onError(8102);
                return;
            }
        }
        Context contextB = com.vivo.push.restructure.a.a().b();
        com.vivo.push.restructure.request.d.a().a(new com.vivo.push.restructure.request.b(new com.vivo.push.d.a.a(new com.vivo.push.d.a.b(contextB.getPackageName(), new ArrayList(), 4)), new i(this), (byte) 0));
    }

    public h(d dVar, IPushRequestCallback iPushRequestCallback) {
        this.b = dVar;
        this.a = iPushRequestCallback;
    }
}
