package com.taobao.accs.antibrush;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AntiBrush a;

    @Override // java.lang.Runnable
    public void run() {
        ALog.e("AntiBrush", "anti bursh timeout", new Object[0]);
        AntiBrush.onResult(this.a.mContext, false);
    }

    public a(AntiBrush antiBrush) {
        this.a = antiBrush;
    }
}
