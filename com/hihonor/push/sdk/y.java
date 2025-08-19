package com.hihonor.push.sdk;

import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.z;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ z.a b;

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(HonorPushErrorEnum.fromCode(this.a));
    }

    public y(z.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }
}
