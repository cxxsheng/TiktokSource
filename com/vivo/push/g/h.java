package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class h extends aa {
    public CallbackRunnable _d_p;

    public h(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.i iVar = (com.vivo.push.b.i) vVar;
        String strE = iVar.e();
        com.vivo.push.util.t.d("OnBindTask", "doTask,订阅APP结果 = " + iVar.i() + " clientToken= " + strE);
        com.vivo.push.m.a().a(iVar.h(), iVar.i(), strE);
        com.vivo.push.t.b(new i(this, strE, iVar));
    }
}
