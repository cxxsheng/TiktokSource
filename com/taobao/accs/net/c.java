package com.taobao.accs.net;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ a a;

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e.c()) {
            ALog.e(this.a.c(), "receive ping time out! ", new Object[0]);
            i.a(this.a.d).c();
            this.a.a("", false);
            this.a.e.a(-12);
        }
    }

    public c(a aVar) {
        this.a = aVar;
    }
}
