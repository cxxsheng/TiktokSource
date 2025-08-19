package com.taobao.accs.utl;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes3.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ AccsDataListener d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ TaoBaseService.ExtraInfo f;

    @Override // java.lang.Runnable
    public void run() {
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.a)) {
            ALog.e(a.TAG, "onData start", "dataId", this.b, "serviceId", this.a, MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(this.c), "className", this.d.getClass().getName());
        }
        this.d.onData(this.a, this.b, this.e, this.f);
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.a)) {
            ALog.e(a.TAG, "onData end", "dataId", this.b);
        }
    }

    public b(String str, String str2, int i, AccsDataListener accsDataListener, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = accsDataListener;
        this.e = bArr;
        this.f = extraInfo;
    }
}
