package com.bytedance.bdlocation.scan.networklistener;

import O.O;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes41.dex */
public class NetworkCallbackImpl extends ConnectivityManager.NetworkCallback {
    public AsyncContext _async_context;
    public Network lastNetWork;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_bdlocation_scan_networklistener_NetworkCallbackImpl_fork_by_transmit_onAvailable(network);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_bytedance_bdlocation_scan_networklistener_NetworkCallbackImpl_fork_by_transmit_onAvailable(Network network) {
        super.onAvailable(network);
        Logger.i("NetworkCallback:onAvailable: 网络已连接");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        Logger.i("NetworkCallback:onLost: 网络已断开");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (network != null && networkCapabilities != null) {
            new StringBuilder();
            Logger.i(O.C(NetworkManager.TAG, ":NetworkCallback:onCapabilitiesChanged network：", network.toString()));
            if (this.lastNetWork != null) {
                new StringBuilder();
                Logger.i(O.C(NetworkManager.TAG, ":NetworkCallback:onCapabilitiesChanged lastNetWork：", this.lastNetWork.toString()));
            }
            if (network.equals(this.lastNetWork)) {
                new StringBuilder();
                Logger.i(O.C(NetworkManager.TAG, ":NetworkCallback:onCapabilitiesChanged: 相同network"));
                return;
            }
            try {
                new StringBuilder();
                Logger.i(O.C(NetworkManager.TAG, ":NetworkCallback:resetPollUploadScheduleNetWorkChange"));
                NetworkManager.getInstance().notifyWifiChanged(network, networkCapabilities);
                this.lastNetWork = network;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.networklistener.NetworkCallbackImpl", "onCapabilitiesChanged", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                Logger.e(O.C(NetworkManager.TAG, ":NetworkCallback:onCapabilitiesChanged error"), e);
            }
        }
    }
}
