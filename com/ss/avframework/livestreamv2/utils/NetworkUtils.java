package com.ss.avframework.livestreamv2.utils;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes21.dex */
public class NetworkUtils extends ConnectivityManager.NetworkCallback {
    public static int NetworkTypeMobile = 2;
    public static int NetworkTypeUnknown = 0;
    public static int NetworkTypeWifi = 1;
    public AsyncContext _async_context;
    public volatile boolean isNetworkStatusChanged;
    public boolean isRegister;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public final String TAG = "NetworkStatusMonitor";
    public boolean isFirstCallback = true;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_avframework_livestreamv2_utils_NetworkUtils_fork_by_transmit_onAvailable(network);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public synchronized boolean isNetworkStatusChanged() {
        return this.isNetworkStatusChanged;
    }

    public synchronized void resetNetworkStatus() {
        this.isNetworkStatusChanged = false;
    }

    public int getCurrentNetWorkType() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(1)) {
                return NetworkTypeWifi;
            }
            if (networkCapabilities.hasTransport(0)) {
                return NetworkTypeMobile;
            }
            return NetworkTypeUnknown;
        }
        return NetworkTypeUnknown;
    }

    public synchronized void stopNetworkMonitoring() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.net4", "stopNetworkMonitoring", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.iow("NetworkStatusMonitor", O.C("unregisterNetworkCallback error. e:", e.getMessage()));
        }
        if (this.isRegister) {
            this.mConnectivityManager.unregisterNetworkCallback(this);
            AVLog.ioi("NetworkStatusMonitor", "unregisterNetworkCallback");
            this.isRegister = false;
        }
    }

    public synchronized void startNetworkMonitoring() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.net4", "startNetworkMonitoring", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.iow("NetworkStatusMonitor", O.C("registerNetworkCallback error. e:", e.getMessage()));
        }
        if (!this.isRegister) {
            this.mConnectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build(), this);
            AVLog.ioi("NetworkStatusMonitor", "registerNetworkCallback done.");
            this.isRegister = true;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        this.isNetworkStatusChanged = true;
    }

    public void com_ss_avframework_livestreamv2_utils_NetworkUtils_fork_by_transmit_onAvailable(Network network) {
        super.onAvailable(network);
        if (this.isFirstCallback) {
            this.isFirstCallback = false;
        } else {
            this.isNetworkStatusChanged = true;
        }
    }

    public NetworkUtils(Context context) {
        this.mContext = context;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
    }
}
