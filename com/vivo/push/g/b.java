package com.vivo.push.g;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class b extends com.vivo.push.s {
    public CallbackRunnable _d_p;

    public b(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        boolean zB;
        com.vivo.push.model.a aVarA = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
        try {
            if (((com.vivo.push.b.d) vVar).d()) {
                zB = j.a(this.a);
            } else {
                zB = j.b(this.a);
            }
            if (zB) {
                com.vivo.push.model.a aVarA2 = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
                if (aVarA != null) {
                    if (aVarA2 != null && aVarA2.a() != null && aVarA2.a().equals(aVarA.a())) {
                        return;
                    }
                    if (aVarA.a() != null) {
                        com.vivo.push.a.a.a(this.a, aVarA.a(), new com.vivo.push.b.y(aVarA.a()));
                    }
                }
                if (aVarA2 != null && aVarA2.a() != null) {
                    com.vivo.push.b.f fVar = new com.vivo.push.b.f();
                    com.vivo.push.restructure.a.a();
                    fVar.d();
                    com.vivo.push.a.a.a(this.a, aVarA2.a(), fVar);
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
