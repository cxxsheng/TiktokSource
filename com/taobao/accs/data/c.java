package com.taobao.accs.data;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ a a;

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a) {
            if (this.a.f == 0) {
                ALog.e("AssembleMessage", "timeout", "dataId", this.a.b);
                this.a.f = 1;
                this.a.h.clear();
            }
        }
    }

    public c(a aVar) {
        this.a = aVar;
    }
}
