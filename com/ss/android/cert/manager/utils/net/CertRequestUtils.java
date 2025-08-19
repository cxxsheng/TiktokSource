package com.ss.android.cert.manager.utils.net;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.cert.manager.constants.UrlConstant;
import com.ss.android.cert.manager.utils.thread.BCThread;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes43.dex */
public class CertRequestUtils {
    public static final Handler mainHandler;

    /* renamed from: com.ss.android.cert.manager.utils.net.CertRequestUtils$1, reason: invalid class name */
    public static class AnonymousClass1 extends BCThread {
        public CallbackRunnable _d_p;
        public final /* synthetic */ CertRequestCallback val$callback;
        public final /* synthetic */ Map val$params;

        @Override // com.ss.android.cert.manager.utils.thread.BCThread, java.lang.Runnable
        public void run() {
            final CertResponse certResponseFetchGet = new BCNetworkUtils(null).fetchGet(UrlConstant.getGreyStrategyPath(), null, this.val$params, null);
            Handler handler = CertRequestUtils.mainHandler;
            final CertRequestCallback certRequestCallback = this.val$callback;
            handler.post(new Runnable() { // from class: X.1Bff
                @Override // java.lang.Runnable
                public final void run() {
                    certRequestCallback.onRequestFinish(certResponseFetchGet);
                }
            });
        }

        public AnonymousClass1(Map map, CertRequestCallback certRequestCallback) {
            this.val$params = map;
            this.val$callback = certRequestCallback;
        }
    }

    /* renamed from: com.ss.android.cert.manager.utils.net.CertRequestUtils$2, reason: invalid class name */
    public static class AnonymousClass2 extends BCThread {
        public CallbackRunnable _d_p;
        public final /* synthetic */ CertRequestCallback val$callback;
        public final /* synthetic */ Map val$params;

        @Override // com.ss.android.cert.manager.utils.thread.BCThread, java.lang.Runnable
        public void run() {
            final CertResponse certResponseFetchGet = new BCNetworkUtils(null).fetchGet(UrlConstant.getAuthDecisionPath(), null, this.val$params, null);
            Handler handler = CertRequestUtils.mainHandler;
            final CertRequestCallback certRequestCallback = this.val$callback;
            handler.post(new Runnable() { // from class: X.1Bfg
                @Override // java.lang.Runnable
                public final void run() {
                    certRequestCallback.onRequestFinish(certResponseFetchGet);
                }
            });
        }

        public AnonymousClass2(Map map, CertRequestCallback certRequestCallback) {
            this.val$params = map;
            this.val$callback = certRequestCallback;
        }
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CertRequestUtils_<clinit>_mainHandler");
        mainHandler = transmitHandler;
    }

    public static void authDecision(Map<String, String> map, CertRequestCallback certRequestCallback) {
        new AnonymousClass2(map, certRequestCallback).start();
    }

    public static void getGreyStrategy(Map<String, String> map, CertRequestCallback certRequestCallback) {
        new AnonymousClass1(map, certRequestCallback).start();
    }
}
