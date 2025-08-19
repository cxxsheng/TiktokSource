package com.taobao.accs.data;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;

    @Override // java.lang.Runnable
    public void run() {
        if (e.a != null && e.a.contains(this.a)) {
            ALog.e("MsgDistribute", "routing msg time out, try election", "dataId", this.a, "serviceId", this.b);
            e.a.remove(this.a);
        }
    }

    public g(e eVar, String str, String str2) {
        this.c = eVar;
        this.a = str;
        this.b = str2;
    }
}
