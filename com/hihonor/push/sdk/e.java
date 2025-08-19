package com.hihonor.push.sdk;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class e implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ v a;
    public final /* synthetic */ l b;

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.b) {
            return;
        }
        this.b.b = true;
        this.b.getClass();
        this.b.a = new WeakReference<>(this.a.a);
        this.b.c = this.a.b;
        this.b.d = new s(this.a.a);
        if (this.b.c) {
            l lVar = this.b;
            lVar.a(new f(lVar, null, true), (HonorPushCallback<?>) null);
        }
    }

    public e(l lVar, v vVar) {
        this.b = lVar;
        this.a = vVar;
    }
}
