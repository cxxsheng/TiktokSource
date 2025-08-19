package com.vivo.push.restructure.a.a;

import O.O;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class j implements i<com.vivo.push.restructure.a.a> {
    public a a;
    public n b;
    public k c;
    public com.vivo.push.restructure.c.a d;

    @Override // com.vivo.push.restructure.a.a.i
    public final void a(a aVar) {
        this.a = aVar;
    }

    @Override // com.vivo.push.restructure.a.a.i
    public final /* bridge */ /* synthetic */ void a(com.vivo.push.restructure.a.a aVar) {
        com.vivo.push.restructure.a.a aVar2 = aVar;
        if (aVar2 == null) {
            t.a("onAllNodeExecuteComplete, receivedMsg is null");
        } else if (this.a == null) {
            t.a("onAllNodeExecuteComplete, mFirstNode is null");
        } else {
            a2(aVar2);
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private void a2(com.vivo.push.restructure.a.a aVar) {
        if (aVar == null) {
            return;
        }
        if (!aVar.e()) {
            t.a("core is not support monitor report");
            return;
        }
        t.a("reportNodeMonitorInfo() , isNeedCollectNodeMonitor: " + aVar.f());
        if (aVar.f()) {
            n nVar = this.b;
            if (nVar != null) {
                nVar.a(aVar, this.a);
            }
            k kVar = this.c;
            if (kVar != null) {
                kVar.a(aVar, this.a.c().toString());
                t.a("reportNodeMonitorInfo() , report client NodeInfo！！！");
            } else {
                t.a("onNodeError , mReporter is null， can not report");
            }
        }
    }

    public j(n nVar, k kVar, com.vivo.push.restructure.c.a aVar) {
        this.b = nVar;
        this.c = kVar;
        this.d = aVar;
    }

    @Override // com.vivo.push.restructure.a.a.i
    public final /* synthetic */ void a(a aVar, com.vivo.push.restructure.a.a aVar2, int i) {
        com.vivo.push.restructure.a.a aVar3 = aVar2;
        if (aVar3 == null) {
            t.a("onNodeError() receivedMsg is null ");
            return;
        }
        t.a(O.C("onNodeError() , msgID = ", aVar3.a(), ", nodeName = ", aVar.b()));
        com.vivo.push.restructure.c.a aVar4 = this.d;
        if (aVar4 != null) {
            aVar4.a(i, aVar3.a());
        }
        a2(aVar3);
    }
}
