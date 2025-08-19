package com.bytedance.common.utility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class AppLogNetworkStatusMonitor {
    public final Context mContext;
    public BroadcastReceiver mNetworkStateReceiver;
    public NetworkUtils.NetworkType mNetworkType = NetworkUtils.NetworkType.MOBILE;
    public boolean mReceiverOn;

    public NetworkUtils.NetworkType getNetworkType() {
        return this.mNetworkType;
    }

    public void onDestroy() {
        stop();
    }

    public void onPause() {
        stop();
    }

    public void onResume() {
        start();
    }

    public boolean isNetworkOn() {
        if (NetworkUtils.NetworkType.NONE != this.mNetworkType) {
            return true;
        }
        return false;
    }

    public boolean isWifiOn() {
        if (NetworkUtils.NetworkType.WIFI == this.mNetworkType) {
            return true;
        }
        return false;
    }

    private void stop() {
        if (this.mReceiverOn) {
            this.mReceiverOn = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, this.mNetworkStateReceiver);
            this.mNetworkStateReceiver = null;
        }
    }

    private void start() {
        if (!this.mReceiverOn) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.bytedance.common.utility.AppLogNetworkStatusMonitor.1
                public AsyncContext _async_context;

                public void com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                    com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_fork_by_transmit_onReceive(context, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public void com_bytedance_common_utility_AppLogNetworkStatusMonitor$1__onReceive$___twin___(Context context, Intent intent) {
                    if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        try {
                            AppLogNetworkStatusMonitor appLogNetworkStatusMonitor = AppLogNetworkStatusMonitor.this;
                            appLogNetworkStatusMonitor.mNetworkType = NetworkUtils.getNetworkType(appLogNetworkStatusMonitor.mContext);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.uti1.AppLogNetworkStatusMonitor$1", "com_bytedance_common_utility_AppLogNetworkStatusMonitor$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }

                public static void com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
                }

                public static void com_bytedance_common_utility_AppLogNetworkStatusMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    anonymousClass1.com_bytedance_common_utility_AppLogNetworkStatusMonitor$1__onReceive$___twin___(context, intent);
                }
            };
            this.mNetworkStateReceiver = broadcastReceiver;
            this.mReceiverOn = true;
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, broadcastReceiver, intentFilter);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.AppLogNetworkStatusMonitor", "st", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.mNetworkType = NetworkUtils.getNetworkType(this.mContext);
    }

    public AppLogNetworkStatusMonitor(Context context) {
        this.mContext = context;
        start();
    }
}
