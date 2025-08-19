package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HonorPushCallback a;
    public final /* synthetic */ Object b;

    @Override // java.lang.Runnable
    public void run() {
        HonorPushCallback honorPushCallback = this.a;
        if (honorPushCallback != null) {
            honorPushCallback.onSuccess(this.b);
        }
    }

    public t(s sVar, HonorPushCallback honorPushCallback, Object obj) {
        this.a = honorPushCallback;
        this.b = obj;
    }
}
