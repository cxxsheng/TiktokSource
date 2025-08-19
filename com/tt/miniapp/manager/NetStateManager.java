package com.tt.miniapp.manager;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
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
import com.tt.miniapp.thread.ThreadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class NetStateManager {
    public static NetStateManager mInst;
    public NetStateBroadcastReceiver mNetStateBroadcastReceiver;
    public NetworkType mNetworkType = NetworkType.UNKNOWN;
    public List<NetStateChangeListener> mNetStateChangeListenerList = new ArrayList();

    public interface NetStateChangeListener {
        void onNetStateChange(NetworkType networkType);
    }

    public enum NetworkType {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        public boolean isWifi() {
            if (this == WIFI) {
                return true;
            }
            return false;
        }

        public boolean isAvailable() {
            if (this != UNKNOWN && this != NONE) {
                return true;
            }
            return false;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public NetworkType getNetworkType() {
        return this.mNetworkType;
    }

    public static NetStateManager getInst() {
        if (mInst == null) {
            synchronized (NetStateManager.class) {
                if (mInst == null) {
                    mInst = new NetStateManager();
                }
            }
        }
        return mInst;
    }

    public void clear() {
        NetStateBroadcastReceiver netStateBroadcastReceiver;
        this.mNetStateChangeListenerList.clear();
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication != null && (netStateBroadcastReceiver = this.mNetStateBroadcastReceiver) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(hostApplication, netStateBroadcastReceiver);
            this.mNetStateBroadcastReceiver = null;
        }
    }

    private void registerNetStateChangeReceiver() {
        if (this.mNetStateBroadcastReceiver != null) {
            return;
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            BdpLogger.e("NetStateManager", "registerNetStateChangeReceiver context == null ");
            return;
        }
        this.mNetStateBroadcastReceiver = new NetStateBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(hostApplication.getApplicationContext(), this.mNetStateBroadcastReceiver, intentFilter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.man.net8", "regnet1sta1charec4", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("NetStateManager", "registerNetStateChangeReceiver", e);
            this.mNetStateBroadcastReceiver = null;
        }
    }

    public class NetStateBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public NetStateBroadcastReceiver() {
        }

        public void com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver__onReceive$___twin___(final Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.manager.NetStateManager.NetStateBroadcastReceiver.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        NetStateManager.this.updateNetworkType(context);
                    }
                }, ThreadPools.longIO());
            }
        }

        public static void com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetStateBroadcastReceiver netStateBroadcastReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(netStateBroadcastReceiver, context, intent);
        }

        public static void com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetStateBroadcastReceiver netStateBroadcastReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            netStateBroadcastReceiver.com_tt_miniapp_manager_NetStateManager$NetStateBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }

    public void unregisterNetStateChangeReceiver(NetStateChangeListener netStateChangeListener) {
        synchronized (this) {
            this.mNetStateChangeListenerList.remove(netStateChangeListener);
        }
    }

    public void registerNetStateChangeReceiver(NetStateChangeListener netStateChangeListener) {
        if (netStateChangeListener == null) {
            return;
        }
        synchronized (this) {
            if (this.mNetStateBroadcastReceiver == null) {
                registerNetStateChangeReceiver();
            }
            if (!this.mNetStateChangeListenerList.contains(netStateChangeListener)) {
                this.mNetStateChangeListenerList.add(netStateChangeListener);
            }
        }
    }

    public void updateNetworkType(Context context) {
        if (context == null) {
            return;
        }
        this.mNetworkType = getLatestNetworkType(context);
        synchronized (this) {
            Iterator<NetStateChangeListener> it = this.mNetStateChangeListenerList.iterator();
            while (it.hasNext()) {
                it.next().onNetStateChange(this.mNetworkType);
            }
        }
    }

    public static NetworkType getLatestNetworkType(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    switch (((BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class)).getNetworkType((TelephonyManager) context.getSystemService("phone"), "bpea-miniapp_netStateManager_getNetworkType")) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return NetworkType.MOBILE_3G;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            return NetworkType.MOBILE;
                        case 13:
                            return NetworkType.MOBILE_4G;
                    }
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.man.net8", "glatnetty", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("NetStateManager", th);
            return NetworkType.MOBILE;
        }
    }
}
