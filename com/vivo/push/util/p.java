package com.vivo.push.util;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes43.dex */
public final class p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;
    public final /* synthetic */ o b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b != null) {
            ac.c().a("com.vivo.push.notify_key", this.b.c);
            NotifyAdapterUtil.pushNotification(this.b.a, this.a, this.b.b, this.b.c, this.b.e, this.b.f, this.b.g);
        }
    }

    public p(o oVar, List list) {
        this.b = oVar;
        this.a = list;
    }
}
