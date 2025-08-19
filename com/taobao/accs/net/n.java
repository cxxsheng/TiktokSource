package com.taobao.accs.net;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class n implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ k a;

    @Override // java.lang.Runnable
    public void run() {
        try {
            k kVar = this.a;
            if (kVar.d == null || TextUtils.isEmpty(kVar.i())) {
                return;
            }
            ALog.i(this.a.c(), "mTryStartServiceRunable bindapp", new Object[0]);
            this.a.k();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public n(k kVar) {
        this.a = kVar;
    }
}
