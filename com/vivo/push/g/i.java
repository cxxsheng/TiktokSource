package com.vivo.push.g;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class i implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ com.vivo.push.b.i b;
    public final /* synthetic */ h c;

    @Override // java.lang.Runnable
    public final void run() {
        if (!TextUtils.isEmpty(this.a)) {
            h hVar = this.c;
            ((aa) hVar).b.onReceiveRegId(hVar.a, this.a);
        }
        h hVar2 = this.c;
        ((aa) hVar2).b.onBind(hVar2.a, this.b.i(), this.b.d());
    }

    public i(h hVar, String str, com.vivo.push.b.i iVar) {
        this.c = hVar;
        this.a = str;
        this.b = iVar;
    }
}
