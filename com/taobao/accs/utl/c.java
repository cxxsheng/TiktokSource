package com.taobao.accs.utl;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AccsDataListener c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Intent f;

    @Override // java.lang.Runnable
    public void run() {
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.a)) {
            String str = a.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResponse start dataId:");
            sb.append(this.b);
            sb.append(" serviceId:");
            sb.append(this.a);
            ALog.e(str, StringBuilderCache.release(sb), new Object[0]);
        }
        this.c.onResponse(this.a, this.b, this.d, this.e, a.b(this.f));
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.a)) {
            String str2 = a.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onResponse end dataId:");
            sb2.append(this.b);
            ALog.e(str2, StringBuilderCache.release(sb2), new Object[0]);
        }
    }

    public c(String str, String str2, AccsDataListener accsDataListener, int i, byte[] bArr, Intent intent) {
        this.a = str;
        this.b = str2;
        this.c = accsDataListener;
        this.d = i;
        this.e = bArr;
        this.f = intent;
    }
}
