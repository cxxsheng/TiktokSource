package org.android.agoo.control;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.base.TaoBaseService;

/* loaded from: classes3.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ String b;
    public final /* synthetic */ TaoBaseService.ExtraInfo c;
    public final /* synthetic */ AgooFactory d;

    @Override // java.lang.Runnable
    public void run() {
        this.d.msgReceiverPreHandler(this.a, this.b, this.c, true);
    }

    public b(AgooFactory agooFactory, byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo) {
        this.d = agooFactory;
        this.a = bArr;
        this.b = str;
        this.c = extraInfo;
    }
}
