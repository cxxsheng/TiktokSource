package com.vivo.push.restructure.b;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.PushConfig;
import com.vivo.push.util.ag;

/* loaded from: classes43.dex */
public final class e implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ PushConfig b;
    public final /* synthetic */ d c;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        ag.a(context, context.getPackageName(), this.b.isAgreePrivacyStatement());
    }

    public e(d dVar, Context context, PushConfig pushConfig) {
        this.c = dVar;
        this.a = context;
        this.b = pushConfig;
    }
}
