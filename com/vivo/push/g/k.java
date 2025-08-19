package com.vivo.push.g;

import O.O;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class k extends aa {
    public CallbackRunnable _d_p;

    public k(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.util.t.d("OnClearCacheTask", O.C("delete push info ", this.a.getPackageName()));
        com.vivo.push.util.ae.b(this.a).a();
    }
}
