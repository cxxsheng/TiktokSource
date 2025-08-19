package com.ss.android.ugc.aweme.ipc;

import X.C1303090juC;
import X.InterfaceC1303120juF;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;

/* loaded from: classes44.dex */
public class NetworkChangeMonitor {
    public static ConnectivityManager connectivityManager;
    public static NetCacheWindow currentCacheWindow;
    public static boolean isInit;
    public static long lastUpdateTime;
    public static final boolean DEBUG = false;
    public static NetworkChangeCallback networkCallback = new NetworkChangeCallback();
    public static boolean networkCacheAvailable = true;
    public static Runnable delayUpdateNetworkCache = new Runnable() { // from class: com.ss.android.ugc.aweme.ipc.NetworkChangeMonitor.3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            NetworkChangeMonitor.updateNetworkCache(new NetCacheWindow(1, 1, true));
        }
    };

    public static boolean isNetworkCacheAvailable() {
        checkRegularUpdate();
        return networkCacheAvailable;
    }

    public static void initNetCacheWindow() {
        currentCacheWindow = new NetCacheWindow(1, 0, true);
    }

    public static boolean isInBackgroundMode() {
        NetCacheWindow netCacheWindow = currentCacheWindow;
        if (netCacheWindow != null && netCacheWindow.mode == 2) {
            return true;
        }
        return false;
    }

    public static boolean isInNetChangeMode() {
        NetCacheWindow netCacheWindow = currentCacheWindow;
        if (netCacheWindow != null && netCacheWindow.mode == 4) {
            return true;
        }
        return false;
    }

    public static boolean isInUserTouchMode() {
        NetCacheWindow netCacheWindow = currentCacheWindow;
        if (netCacheWindow != null && netCacheWindow.mode == 5) {
            return true;
        }
        return false;
    }

    public static void unRegisterNetworkCallback() {
        NetworkChangeCallback networkChangeCallback;
        ConnectivityManager connectivityManager2 = connectivityManager;
        if (connectivityManager2 != null && (networkChangeCallback = networkCallback) != null) {
            connectivityManager2.unregisterNetworkCallback(networkChangeCallback);
        }
    }

    public static void registerUserInteraction() {
        if (NetInfoOptPlusAB.INSTANCE.invalidOnUserTouch() <= 0) {
            return;
        }
        InterfaceC1303120juF interfaceC1303120juF = new InterfaceC1303120juF() { // from class: com.ss.android.ugc.aweme.ipc.NetworkChangeMonitor.2
            @Override // X.InterfaceC1303120juF
            public void onUserLeaveHint() {
            }

            @Override // X.InterfaceC1303120juF
            public void onUserInteraction() {
                NetworkChangeMonitor.onUserTouchChanged();
            }
        };
        ArrayList<InterfaceC1303120juF> arrayList = C1303090juC.LIZ;
        if (arrayList != null) {
            arrayList.add(interfaceC1303120juF);
        }
    }

    public static void checkRegularUpdate() {
        boolean z;
        int iRegularUpdate = NetInfoOptAB.INSTANCE.regularUpdate();
        if (iRegularUpdate > 0 && !isInBackgroundMode() && !isInNetChangeMode() && !isInUserTouchMode()) {
            if (lastUpdateTime <= 0) {
                lastUpdateTime = SystemClock.elapsedRealtime();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - lastUpdateTime > iRegularUpdate) {
                z = true;
                lastUpdateTime = jElapsedRealtime;
            } else {
                z = false;
            }
            networkCacheAvailable = !z;
        }
    }

    public static void onUserTouchChanged() {
        if (NetInfoOptPlusAB.INSTANCE.invalidOnUserTouch() <= 0) {
            return;
        }
        updateNetworkCache(new NetCacheWindow(5, 1, false));
        ThreadUtils.LIZ(delayUpdateNetworkCache);
        ThreadUtils.LIZJ(r4.invalidOnUserTouch(), delayUpdateNetworkCache);
    }

    /* loaded from: classes3.dex */
    public static class NetworkChangeCallback extends ConnectivityManager.NetworkCallback {
        public AsyncContext _async_context;

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeCallback_fork_by_transmit_onAvailable(network);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeCallback_fork_by_transmit_onAvailable(Network network) {
            super.onAvailable(network);
            NetworkChangeMonitor.onNetworkChanged("onAvailable");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            NetworkChangeMonitor.onNetworkChanged("onLost");
        }
    }

    public static void onAppEnterBackGround(boolean z) {
        int i;
        if (NetInfoOptAB.INSTANCE.invalidOnBackground()) {
            if (z) {
                i = 2;
            } else {
                i = 3;
            }
            updateNetworkCache(new NetCacheWindow(i, 1, !z));
        }
    }

    public static void registerNetworkCallback(Context context) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addCapability(12);
        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
        connectivityManager = connectivityManager2;
        connectivityManager2.registerNetworkCallback(builder.build(), networkCallback);
    }

    public static void updateNetworkCache(NetCacheWindow netCacheWindow) {
        NetCacheWindow netCacheWindow2;
        if (netCacheWindow != null && (netCacheWindow2 = currentCacheWindow) != null && netCacheWindow.priority >= netCacheWindow2.priority) {
            currentCacheWindow = netCacheWindow;
            networkCacheAvailable = netCacheWindow.cacheAvailable;
        }
    }

    public static void onNetworkChanged(String str) {
        if (NetInfoOptAB.INSTANCE.invalidOnNetChange() <= 0 || isInBackgroundMode()) {
            return;
        }
        updateNetworkCache(new NetCacheWindow(4, 1, false));
        ThreadUtils.LIZ(delayUpdateNetworkCache);
        ThreadUtils.LIZJ(r4.invalidOnNetChange(), delayUpdateNetworkCache);
    }

    public static void registerReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.setPriority(999);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), new NetworkChangeReceiver(), intentFilter);
    }

    public static void tryInit(final Context context) {
        int i = Build.VERSION.SDK_INT;
        NetInfoOptAB netInfoOptAB = NetInfoOptAB.INSTANCE;
        if (netInfoOptAB.open() && context != null && !isInit) {
            initNetCacheWindow();
            if (netInfoOptAB.invalidOnNetChange() <= 0) {
                isInit = true;
                return;
            }
            if (i >= 24) {
                try {
                    registerNetworkCallback(context);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.net67", "trin", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (IPCOptDevAB.INSTANCE.optReceiver()) {
                ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.ipc.NetworkChangeMonitor.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkChangeMonitor.registerReceiver(context);
                    }
                });
            } else {
                registerReceiver(context);
            }
            registerUserInteraction();
            isInit = true;
        }
    }

    /* loaded from: classes3.dex */
    public static class NetworkChangeReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver__onReceive$___twin___(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action)) {
                    if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action) || "android.net.wifi.STATE_CHANGE".equals(action) || "android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receiver_");
                        sb.append(action);
                        NetworkChangeMonitor.onNetworkChanged(StringBuilderCache.release(sb));
                    }
                }
            }
        }

        public static void com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(networkChangeReceiver, context, intent);
        }

        public static void com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            networkChangeReceiver.com_ss_android_ugc_aweme_ipc_NetworkChangeMonitor$NetworkChangeReceiver__onReceive$___twin___(context, intent);
        }
    }
}
