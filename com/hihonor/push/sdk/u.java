package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class u implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public void run() {
        HonorPushCallback honorPushCallback = this.a;
        if (honorPushCallback != null) {
            honorPushCallback.onFailure(this.b, this.c);
        }
    }

    public u(s sVar, HonorPushCallback honorPushCallback, int i, String str) {
        this.a = honorPushCallback;
        this.b = i;
        this.c = str;
    }
}
