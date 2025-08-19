package com.tt.miniapp.monitor;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class NetworkMonitor {
    public static final AtomicBoolean hasRegistered;
    public static final Handler mHandler;
    public static boolean mLastAvailable;
    public static long mLastChangeTime;
    public static String mLastNetworkType;
    public static boolean mLastSendAvailable;
    public static String mLastSendNetworkType;
    public static Runnable mRunnable;
    public static NetChangeRunnable sNetChangeRunnable;
    public static final NetworkMonitor INSTANCE = new NetworkMonitor();
    public static final HashSet<OnNetworkChangeListener> mListener = new HashSet<>();

    public interface OnNetworkChangeListener {
        void onNetworkChange(boolean z, String str);
    }

    public final long getLastChangeTime() {
        return mLastChangeTime;
    }

    public final HashSet<OnNetworkChangeListener> getMListener() {
        return mListener;
    }

    public static final class NetChangeRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            NetworkMonitor.INSTANCE.onNetworkChanged();
        }
    }

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(bdpHandler, "NetworkMonitor_<clinit>");
        mHandler = bdpHandler;
        hasRegistered = new AtomicBoolean(false);
        mLastSendNetworkType = "";
        sNetChangeRunnable = new NetChangeRunnable();
    }

    public final void sendNetworkStatus() {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(application);
        String networkType = NetUtil.getNewNetType(application);
        if (mLastSendAvailable == zIsNetworkAvailable && TextUtils.equals(mLastSendNetworkType, networkType)) {
            return;
        }
        mLastSendAvailable = zIsNetworkAvailable;
        Intrinsics.checkNotNullExpressionValue(networkType, "networkType");
        mLastSendNetworkType = networkType;
        onNetworkChanged(zIsNetworkAvailable, networkType);
    }

    private final void registerListener() {
        if (!hasRegistered.getAndSet(true)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            BdpAndroidComponentService bdpAndroidComponentService = (BdpAndroidComponentService) BdpManager.getInst().getService(BdpAndroidComponentService.class);
            if (bdpAndroidComponentService != null) {
                bdpAndroidComponentService.registerReceiver(application, new NetworkBroadcastReceiver(), intentFilter, false);
            } else if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, new NetworkBroadcastReceiver(), intentFilter, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, new NetworkBroadcastReceiver(), intentFilter);
            }
        }
    }

    public final void onNetworkChanged() {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(application);
        String newNetType = NetUtil.getNewNetType(application);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zIsNetworkAvailable == mLastAvailable && TextUtils.equals(mLastNetworkType, newNetType) && jCurrentTimeMillis - mLastChangeTime <= 1000) {
            mLastChangeTime = jCurrentTimeMillis;
            return;
        }
        if (mLastNetworkType != null) {
            mLastAvailable = zIsNetworkAvailable;
            mLastNetworkType = newNetType;
            mLastChangeTime = jCurrentTimeMillis;
            if (TextUtils.equals(newNetType, "none")) {
                Runnable runnable = mRunnable;
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(mHandler, runnable);
                }
                AnonymousClass2 anonymousClass2 = new Runnable() { // from class: com.tt.miniapp.monitor.NetworkMonitor.onNetworkChanged.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NetworkMonitor.INSTANCE.sendNetworkStatus();
                    }
                };
                mRunnable = anonymousClass2;
                Handler handler = mHandler;
                Intrinsics.checkNotNull(anonymousClass2);
                handler.postDelayed(anonymousClass2, 1000L);
                return;
            }
            Runnable runnable2 = mRunnable;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(mHandler, runnable2);
            }
            sendNetworkStatus();
            return;
        }
        mLastAvailable = zIsNetworkAvailable;
        mLastNetworkType = newNetType;
    }

    public final synchronized void unregister(OnNetworkChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        mListener.remove(l);
    }

    public final synchronized void register(OnNetworkChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        mListener.add(l);
        registerListener();
    }

    public static final class NetworkBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver__onReceive$___twin___(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            BdpPool.cancelRunnable(NetworkMonitor.sNetChangeRunnable, false);
            BdpPool.postMain(500L, NetworkMonitor.sNetChangeRunnable);
        }

        public static void com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(NetworkBroadcastReceiver networkBroadcastReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(networkBroadcastReceiver, context, intent);
        }

        public static void com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(NetworkBroadcastReceiver networkBroadcastReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            networkBroadcastReceiver.com_tt_miniapp_monitor_NetworkMonitor$NetworkBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }

    public final synchronized void onNetworkChanged(boolean z, String networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Iterator<OnNetworkChangeListener> it = mListener.iterator();
        while (it.hasNext()) {
            it.next().onNetworkChange(z, networkType);
        }
    }
}
