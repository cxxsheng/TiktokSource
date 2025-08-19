package com.vivo.push.restructure.a.a;

import O.O;
import android.content.Context;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class h extends a<com.vivo.push.restructure.a.a> {
    @Override // com.vivo.push.restructure.a.a.a
    public final /* synthetic */ int a(com.vivo.push.restructure.a.a aVar) {
        Context contextB = com.vivo.push.restructure.a.a().b();
        com.vivo.push.m.a().a(contextB);
        t.d("InitNode", O.C("PushMessageReceiver ", contextB.getPackageName(), " ; requestId = ", aVar.c()));
        return 0;
    }

    public h(com.vivo.push.restructure.a.a aVar, i iVar) {
        super("InitNode", aVar, iVar);
    }
}
