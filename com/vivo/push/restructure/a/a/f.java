package com.vivo.push.restructure.a.a;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.PushClient;

/* loaded from: classes43.dex */
public final class f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        if (i == 3) {
            PushClient.getInstance(com.vivo.push.restructure.a.a().b()).unBindAlias(this.b, null);
        } else if (i == 4) {
            PushClient.getInstance(com.vivo.push.restructure.a.a().b()).delTopic(this.b, null);
        }
    }

    public f(e eVar, int i, String str) {
        this.c = eVar;
        this.a = i;
        this.b = str;
    }
}
