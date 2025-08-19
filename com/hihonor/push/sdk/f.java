package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l c;

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.c.d;
        sVar.a(new m(sVar, this.b), this.a);
    }

    public f(l lVar, HonorPushCallback honorPushCallback, boolean z) {
        this.c = lVar;
        this.a = honorPushCallback;
        this.b = z;
    }
}
