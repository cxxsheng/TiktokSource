package com.vivo.push.g;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class x extends aa {
    public CallbackRunnable _d_p;

    public x(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        Context context = this.a;
        if (com.vivo.push.util.z.c(context, context.getPackageName())) {
            e eVar = new e(vVar);
            eVar.a(((aa) this).b);
            eVar.a(vVar);
        } else {
            d dVar = new d(vVar);
            dVar.a(((aa) this).b);
            dVar.a(vVar);
        }
    }
}
