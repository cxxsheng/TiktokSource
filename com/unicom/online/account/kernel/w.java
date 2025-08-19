package com.unicom.online.account.kernel;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;

/* loaded from: classes3.dex */
public class w {
    public static w f;
    public Network a;
    public ConnectivityManager.NetworkCallback b;
    public ConnectivityManager c;
    public List<a> d = new ArrayList();
    public Timer e = null;

    public interface a {
        void a(boolean z, Object obj);
    }

    public static w a() {
        if (f == null) {
            synchronized (w.class) {
                if (f == null) {
                    f = new w();
                }
            }
        }
        return f;
    }

    private synchronized void a(a aVar) {
        try {
            this.d.add(aVar);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, Network network) {
        try {
            Timer timer = this.e;
            if (timer != null) {
                timer.cancel();
                this.e = null;
            }
            Iterator<a> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(z, network);
            }
            this.d.clear();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback);
    }

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback, int i) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback, i);
    }

    public final synchronized void a(Context context, a aVar) {
        Network network = this.a;
        if (network != null) {
            aVar.a(true, network);
            return;
        }
        a(aVar);
        if (this.b == null || this.d.size() < 2) {
            try {
                this.c = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addTransportType(0);
                builder.addCapability(12);
                NetworkRequest networkRequestBuild = builder.build();
                this.b = new ConnectivityManager.NetworkCallback() { // from class: com.unicom.online.account.kernel.w.1
                    public AsyncContext _async_context;

                    /* renamed from: com_unicom_online_account_kernel_w$1_-240531419_android_net_NetworkInfo_getExtraInfo, reason: not valid java name */
                    public static String m1102x2f20f343(NetworkInfo networkInfo) {
                        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
                            return networkInfo.getExtraInfo();
                        }
                        Object[] objArr = new Object[0];
                        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
                            return networkInfo.getExtraInfo();
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                        extraInfo.setHashTokenValue(-240531419);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return (String) resultPreInvoke.getReturnValue();
                        }
                        String extraInfo2 = networkInfo.getExtraInfo();
                        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
                        return extraInfo2;
                    }

                    public final void com_unicom_online_account_kernel_w$1_fork_by_transmit_onAvailable(Network network2) {
                        super.onAvailable(network2);
                        aa.b("Network onAvailable");
                        w.this.a = network2;
                        w.this.a(true, network2);
                        try {
                            String strM1102x2f20f343 = m1102x2f20f343(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(w.this.c, w.this.a));
                            if (TextUtils.isEmpty(strM1102x2f20f343)) {
                                return;
                            }
                            ab.d(strM1102x2f20f343);
                        } catch (Exception e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onAvailable(Network network2) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_unicom_online_account_kernel_w$1_fork_by_transmit_onAvailable(network2);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(Network network2) {
                        super.onLost(network2);
                        aa.b("Network onLost");
                        w.this.b();
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onUnavailable() {
                        super.onUnavailable();
                        aa.b("Network onUnavailable");
                        w.this.a(false, (Network) null);
                        w.this.b();
                    }
                };
                int i = ab.f() < 3000 ? Constants.ASSEMBLE_PUSH_RETRY_INTERVAL : 3000;
                if (Build.VERSION.SDK_INT >= 26) {
                    android_net_ConnectivityManager_fork_by_transmit_requestNetwork(this.c, networkRequestBuild, this.b, i);
                    return;
                }
                PthreadTimer pthreadTimer = new PthreadTimer("ount/kernel/w");
                this.e = pthreadTimer;
                pthreadTimer.schedule(new TransmitTimerTask() { // from class: com.unicom.online.account.kernel.w.2
                    public CallbackRunnable _d_p;

                    public final void com_unicom_online_account_kernel_w$2_fork_by_async_run() {
                        w.this.a(false, (Network) null);
                    }

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            com_unicom_online_account_kernel_w$2_fork_by_async_run();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                }, i);
                android_net_ConnectivityManager_fork_by_transmit_requestNetwork(this.c, networkRequestBuild, this.b);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                a(false, (Network) null);
            }
        }
    }

    public final synchronized void b() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            Timer timer = this.e;
            if (timer != null) {
                timer.cancel();
                this.e = null;
            }
            ConnectivityManager connectivityManager = this.c;
            if (connectivityManager != null && (networkCallback = this.b) != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
            this.c = null;
            this.b = null;
            this.a = null;
            this.d.clear();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
