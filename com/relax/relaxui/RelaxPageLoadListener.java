package com.relax.relaxui;

import com.GlobalProxyLancet;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.LynxPageLoadListener;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class RelaxPageLoadListener implements LynxPageLoadListener {
    public final LynxDevtool mDevtool;

    public RelaxPageLoadListener() {
        throw null;
    }

    @Override // com.lynx.tasm.base.LynxPageLoadListener
    public final void onFirstScreen() {
        try {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eif
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.lynx.tasm.base.LynxPageLoadListener
    public final void onUpdateDataWithoutChange() {
        try {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eih
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.lynx.tasm.base.LynxPageLoadListener
    public final void onPageUpdate() {
        try {
            LLog.i("RelaxPageLoadListener", "onPageUpdate");
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eig
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            });
            LynxDevtool lynxDevtool = this.mDevtool;
            if (lynxDevtool != null) {
                lynxDevtool.LJIIL();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
