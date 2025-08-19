package com.bytedance.bdlocation.scan.networklistener;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class NetworkManager {
    public static String TAG = "NetworkManager";
    public ConnectivityManager mConnMgr;
    public volatile boolean mIsRegister;
    public List<WifiChangeListener> mListeners;
    public NetworkCallbackImpl mNetworkCallback;
    public NetworkChangeReceiver mReceiver;

    public static class SingletonHolder {
        public static NetworkManager instance = new NetworkManager();
    }

    public static NetworkManager getInstance() {
        return SingletonHolder.instance;
    }

    public List<WifiChangeListener> getListener() {
        return this.mListeners;
    }

    public NetworkManager() {
        this.mListeners = new ArrayList();
        this.mReceiver = new NetworkChangeReceiver();
    }

    public void setListener(WifiChangeListener wifiChangeListener) {
        this.mListeners.add(wifiChangeListener);
    }

    public void notifyWifiChangedTwo(NetworkInfo networkInfo) {
        try {
            List<WifiChangeListener> list = this.mListeners;
            if (list != null && list.size() > 0) {
                Iterator<WifiChangeListener> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().notifyWifiChangedTwo(networkInfo);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.networklistener.NetworkManager", "notifyWifiChangedTwo", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("notifyWifiChangedTwo error", e);
        }
    }

    public void unRegisterObserver(Context context) {
        Logger.i("WifiCollect:unregister network mIsRegister is:" + this.mIsRegister);
        if (this.mIsRegister && context != null) {
            try {
                NetworkChangeReceiver networkChangeReceiver = this.mReceiver;
                if (networkChangeReceiver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, networkChangeReceiver);
                    this.mIsRegister = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.networklistener.NetworkManager", "unRegisterObserver", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("WifiCollect:unregister network change error", e);
            }
        }
    }

    public void registerObserver(Context context) {
        Logger.i("WifiCollect:register network mIsRegister is:" + this.mIsRegister);
        if (this.mIsRegister) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.mReceiver.doRegister(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.mReceiver, intentFilter);
            this.mIsRegister = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.sca.networklistener.NetworkManager", "regobs1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("WifiCollect register network change error", th);
        }
    }

    public void notifyWifiChanged(Network network, NetworkCapabilities networkCapabilities) {
        try {
            List<WifiChangeListener> list = this.mListeners;
            if (list != null && list.size() > 0) {
                Iterator<WifiChangeListener> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().notifyWifiChanged(network, networkCapabilities);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.networklistener.NetworkManager", "notifyWifiChanged", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("notifyWifiChanged error", e);
        }
    }
}
