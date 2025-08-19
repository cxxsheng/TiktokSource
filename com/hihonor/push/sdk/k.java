package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ l b;

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.b.d;
        HonorPushCallback honorPushCallback = this.a;
        sVar.getClass();
        if (honorPushCallback != null) {
            a1 a1VarA = b.a(new p0(sVar.a));
            r rVar = new r(sVar, honorPushCallback);
            a1VarA.getClass();
            a1VarA.a(new t0(o0.c.a, rVar));
        }
    }

    public k(l lVar, HonorPushCallback honorPushCallback) {
        this.b = lVar;
        this.a = honorPushCallback;
    }
}
