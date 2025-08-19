package com.taobao.accs.net;

import anet.channel.session.TnetSpdySession;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class r implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TnetSpdySession c;
    public final /* synthetic */ k d;

    @Override // java.lang.Runnable
    public void run() {
        if (this.a == 200) {
            try {
                this.d.e.a(this.b, this.c.getHost());
                return;
            } catch (Throwable th) {
                ALog.e(this.d.c(), "onDataReceive ", th, new Object[0]);
                return;
            }
        }
        String strC = this.d.c();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("drop frame len:");
        sb.append(this.b.length);
        sb.append(" frameType");
        sb.append(this.a);
        ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
    }

    public r(k kVar, int i, byte[] bArr, TnetSpdySession tnetSpdySession) {
        this.d = kVar;
        this.a = i;
        this.b = bArr;
        this.c = tnetSpdySession;
    }
}
