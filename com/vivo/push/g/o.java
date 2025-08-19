package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class o extends aa {
    public CallbackRunnable _d_p;

    public o(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.l lVar = (com.vivo.push.b.l) vVar;
        int iD = lVar.d();
        int iE = lVar.e();
        com.vivo.push.util.ac.c().a("key_dispatch_environment", iD);
        com.vivo.push.util.ac.c().a("key_dispatch_area", iE);
        com.vivo.push.util.t.d("OnDispatcherReceiveTask", "environment  and area=" + iD + "  ; " + iE);
    }
}
