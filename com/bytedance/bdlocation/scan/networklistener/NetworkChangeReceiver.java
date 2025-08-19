package com.bytedance.bdlocation.scan.networklistener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes41.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    public AsyncContext _async_context;
    public boolean doRegister;
    public NetworkInfo sLastNetWork;
    public long sLastNetWorkTime;
    public Object sLock = new Object();

    public void com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void doRegister(boolean z) {
        this.doRegister = z;
    }

    public void notify(NetworkInfo networkInfo) {
        NetworkManager.getInstance().notifyWifiChangedTwo(networkInfo);
        this.sLastNetWork = networkInfo;
        this.sLastNetWorkTime = System.currentTimeMillis();
    }

    public void com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver__onReceive$___twin___(final Context context, final Intent intent) {
        if (this.doRegister) {
            Logger.i("NetworkChangeReceiver onReceive doRegister");
            this.doRegister = false;
        } else {
            AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: com.bytedance.bdlocation.scan.networklistener.NetworkChangeReceiver.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (NetworkChangeReceiver.this.sLock) {
                            Logger.i(NetworkManager.TAG + ":NetworkChangeReceiver notify network change action:" + intent.getAction());
                            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
                            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                                Logger.i(NetworkManager.TAG + ":NetworkChangeReceiver  networkInfo type:" + networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType());
                                NetworkInfo networkInfo = NetworkChangeReceiver.this.sLastNetWork;
                                if (networkInfo != null && networkInfo.getType() == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() && System.currentTimeMillis() - NetworkChangeReceiver.this.sLastNetWorkTime < 1000) {
                                    return;
                                }
                            } else if (System.currentTimeMillis() - NetworkChangeReceiver.this.sLastNetWorkTime < 1000) {
                                return;
                            }
                            NetworkChangeReceiver.this.notify(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdl.sca.networklistener.NetworkChangeReceiver$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.i(NetworkManager.TAG + ":NetworkChangeReceiver get active network info error");
                    }
                }
            });
        }
    }

    public static void com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(networkChangeReceiver, context, intent);
    }

    public static void com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetworkChangeReceiver networkChangeReceiver, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        networkChangeReceiver.com_bytedance_bdlocation_scan_networklistener_NetworkChangeReceiver__onReceive$___twin___(context, intent);
    }
}
