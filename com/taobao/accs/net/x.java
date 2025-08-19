package com.taobao.accs.net;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class x implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ u b;

    @Override // java.lang.Runnable
    public void run() {
        String str = this.a;
        if (str == null || !str.equals(this.b.F) || this.b.s != 2) {
            return;
        }
        this.b.C = false;
        this.b.D = true;
        this.b.l();
    }

    public x(u uVar, String str) {
        this.b = uVar;
        this.a = str;
    }
}
