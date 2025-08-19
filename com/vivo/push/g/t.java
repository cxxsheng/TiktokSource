package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.model.UnvarnishedMessage;

/* loaded from: classes43.dex */
public final class t extends aa {
    public CallbackRunnable _d_p;

    public t(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.o oVar = (com.vivo.push.b.o) vVar;
        UnvarnishedMessage unvarnishedMessageE = oVar.e();
        if (unvarnishedMessageE != null && unvarnishedMessageE.isTransMsgArrive()) {
            com.vivo.push.m.a().a(new com.vivo.push.b.h(String.valueOf(oVar.g())));
        }
        if (com.vivo.push.m.a().g() && !a(com.vivo.push.util.ag.c(this.a), oVar.d(), oVar.j())) {
            a(1021);
            return;
        }
        if (unvarnishedMessageE != null) {
            if (unvarnishedMessageE.isTransMsgExpired()) {
                com.vivo.push.util.t.d("OnMessageTask", "tragetType is Expired msg =" + unvarnishedMessageE.getMsgId());
                ((aa) this).b.onTransmissionMessageExpired(unvarnishedMessageE);
                a(0);
                return;
            }
            com.vivo.push.util.t.d("OnMessageTask", "tragetType is " + unvarnishedMessageE.getTargetType() + " ; messageId is " + unvarnishedMessageE.getMsgId());
            ((aa) this).b.onTransmissionMessage(this.a, unvarnishedMessageE);
            a(0);
            return;
        }
        a(2807);
        com.vivo.push.util.t.a("OnMessageTask", " message is null");
    }
}
