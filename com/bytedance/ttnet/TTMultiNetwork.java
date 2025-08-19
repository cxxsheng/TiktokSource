package com.bytedance.ttnet;

import X.C1A5E;
import X.InterfaceC19873012iT;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class TTMultiNetwork {
    public static final String TAG = "TTMultiNetwork";
    public static Map<InterfaceC19873012iT, Handler> sObservers = new HashMap();

    public static C1A5E getCronetHttpClient() {
        if (HttpClient.isCronetClientEnable()) {
            return C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext());
        }
        throw new UnsupportedOperationException("Cronet is not enabled");
    }

    public static void triggerSwitchingToCellular() {
        try {
            if (getCronetHttpClient() != null) {
                C1A5E.LIZ();
                C1A5E.LIZJ.triggerSwitchingToCellular();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTMultiNetwork", "triggerSwitchingToCellular", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void unregisterMultiNetObserver(InterfaceC19873012iT interfaceC19873012iT) {
        if (interfaceC19873012iT != null) {
            synchronized (TTMultiNetwork.class) {
                sObservers.remove(interfaceC19873012iT);
            }
            return;
        }
        throw new NullPointerException("observer == null");
    }

    public static boolean notifySwitchToMultiNetwork(boolean z) {
        try {
            if (getCronetHttpClient() != null) {
                C1A5E.LIZ();
                return C1A5E.LIZJ.notifySwitchToMultiNetwork(z);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTMultiNetwork", "notifySwitchToMultiNetwork", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static synchronized void notifyUserSpecifiedNetworkEnabled(final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (TTMultiNetwork.class) {
            for (Map.Entry<InterfaceC19873012iT, Handler> entry : sObservers.entrySet()) {
                final InterfaceC19873012iT key = entry.getKey();
                Handler value = entry.getValue();
                if (value != null) {
                    value.post(new Runnable(z, jCurrentTimeMillis) { // from class: X.12iS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZIZ();
                        }
                    });
                }
            }
        }
    }

    public static void notifyMultiNetState(final int i, final int i2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (TTMultiNetwork.class) {
            for (Map.Entry<InterfaceC19873012iT, Handler> entry : sObservers.entrySet()) {
                final InterfaceC19873012iT key = entry.getKey();
                Handler value = entry.getValue();
                if (value != null) {
                    value.post(new Runnable(i, i2, jCurrentTimeMillis) { // from class: X.12iR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZ();
                        }
                    });
                }
            }
        }
    }

    public static void registerMultiNetObserver(InterfaceC19873012iT interfaceC19873012iT, Handler handler) {
        if (interfaceC19873012iT != null) {
            synchronized (TTMultiNetwork.class) {
                if (!sObservers.containsKey(interfaceC19873012iT)) {
                    if (handler != null) {
                        sObservers.put(interfaceC19873012iT, handler);
                    } else {
                        Map<InterfaceC19873012iT, Handler> map = sObservers;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "TTMultiNetwork_registerMultiNetObserver");
                        map.put(interfaceC19873012iT, transmitHandler);
                    }
                }
            }
            return;
        }
        throw new NullPointerException("observer == null");
    }
}
