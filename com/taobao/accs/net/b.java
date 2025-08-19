package com.taobao.accs.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a c;

    @Override // java.lang.Runnable
    public void run() {
        Message messageA = this.c.e.a(this.a);
        if (messageA != null) {
            this.c.e.a(messageA, -9);
            this.c.a(this.a, this.b);
            String strC = this.c.c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("-> receive data time out!");
            ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public b(a aVar, String str, boolean z) {
        this.c = aVar;
        this.a = str;
        this.b = z;
    }
}
