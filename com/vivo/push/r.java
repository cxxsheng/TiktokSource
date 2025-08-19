package com.vivo.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.m;

/* loaded from: classes43.dex */
public final class r implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ m b;

    @Override // java.lang.Runnable
    public final void run() {
        m.a aVarB = this.b.b(this.a);
        if (aVarB != null) {
            aVarB.a(1003, new Object[0]);
        }
    }

    public r(m mVar, String str) {
        this.b = mVar;
        this.a = str;
    }
}
