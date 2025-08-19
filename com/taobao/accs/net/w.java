package com.taobao.accs.net;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class w implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ u a;

    @Override // java.lang.Runnable
    public void run() {
        this.a.l();
        synchronized (this.a.f14191t) {
            try {
                this.a.f14191t.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    public w(u uVar) {
        this.a = uVar;
    }
}
