package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class h implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        sVar.a(new o(sVar), this.a);
    }

    public h(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }
}
