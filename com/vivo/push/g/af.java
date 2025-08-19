package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class af implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ com.vivo.push.b.i a;
    public final /* synthetic */ ae b;

    @Override // java.lang.Runnable
    public final void run() {
        ae aeVar = this.b;
        ((aa) aeVar).b.onUnBind(aeVar.a, this.a.i(), this.a.d());
    }

    public af(ae aeVar, com.vivo.push.b.i iVar) {
        this.b = aeVar;
        this.a = iVar;
    }
}
