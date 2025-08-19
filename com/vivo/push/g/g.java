package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.model.UPSNotificationMessage;

/* loaded from: classes43.dex */
public final class g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UPSNotificationMessage a;
    public final /* synthetic */ e b;

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.b;
        ((aa) eVar).b.onNotificationMessageClicked(eVar.a, this.a);
    }

    public g(e eVar, UPSNotificationMessage uPSNotificationMessage) {
        this.b = eVar;
        this.a = uPSNotificationMessage;
    }
}
