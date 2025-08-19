package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.util.ag;

/* loaded from: classes43.dex */
public final class aa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ z b;

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        Context contextB = com.vivo.push.restructure.a.a().b();
        if (contextB == null) {
            return;
        }
        if (m.a().f()) {
            j = 504;
        } else {
            j = 354;
        }
        if (!TextUtils.isEmpty(this.a) && ag.a(contextB, contextB.getPackageName(), this.a, j)) {
            com.vivo.push.restructure.a.a().e().e();
            this.b.d = "";
        }
    }

    public aa(z zVar, String str) {
        this.b = zVar;
        this.a = str;
    }
}
