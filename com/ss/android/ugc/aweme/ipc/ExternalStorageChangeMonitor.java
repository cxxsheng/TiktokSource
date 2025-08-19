package com.ss.android.ugc.aweme.ipc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ipc.ExternalStorageChangeMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class ExternalStorageChangeMonitor {
    public static boolean isExternalStorageCacheAvailable = true;
    public static long lastUpdateTime;
    public static BroadcastReceiver mExternalStorageReceiver;

    public static void updateExternalStorageState() {
        isExternalStorageCacheAvailable = false;
        lastUpdateTime = SystemClock.elapsedRealtime();
    }

    public static boolean isExternalStorageCacheAvailable() {
        if (lastUpdateTime <= 0) {
            lastUpdateTime = SystemClock.elapsedRealtime();
        }
        if (!isExternalStorageCacheAvailable && SystemClock.elapsedRealtime() - lastUpdateTime > 1000) {
            isExternalStorageCacheAvailable = true;
        }
        return isExternalStorageCacheAvailable;
    }

    public static void tryInit(Context context) {
        startWatchingExternalStorage(context);
    }

    public static /* synthetic */ Void lambda$startWatchingExternalStorage$0(Context context) {
        startWatchingExternalStorageSync(context);
        return null;
    }

    public static /* synthetic */ Void lambda$stopWatchingExternalStorage$1(Context context) {
        stopWatchingExternalStorageSync(context);
        return null;
    }

    public static void startWatchingExternalStorage(final Context context) {
        if (!IPCOpt.optExternalStorage()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0Htn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ExternalStorageChangeMonitor.lambda$startWatchingExternalStorage$0(context);
            }
        });
    }

    public static void stopWatchingExternalStorage(final Context context) {
        if (!IPCOpt.optExternalStorage()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0Hto
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ExternalStorageChangeMonitor.lambda$stopWatchingExternalStorage$1(context);
            }
        });
    }

    public static void stopWatchingExternalStorageSync(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (context != null && (broadcastReceiver = mExternalStorageReceiver) != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
                mExternalStorageReceiver = null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.ext35", "stowat3ext2sto2sy", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void startWatchingExternalStorageSync(Context context) {
        if (context == null) {
            return;
        }
        stopWatchingExternalStorage(context);
        mExternalStorageReceiver = new BroadcastReceiver() { // from class: com.ss.android.ugc.aweme.ipc.ExternalStorageChangeMonitor.1
            public AsyncContext _async_context;

            public void com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_fork_by_transmit_onReceive(Context context2, Intent intent) {
                com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_fork_by_transmit_onReceive(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1__onReceive$___twin___(Context context2, Intent intent) {
                ExternalStorageChangeMonitor.updateExternalStorageState();
            }

            public static void com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context2, intent);
            }

            public static void com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass1.com_ss_android_ugc_aweme_ipc_ExternalStorageChangeMonitor$1__onReceive$___twin___(context2, intent);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.setPriority(999);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, mExternalStorageReceiver, intentFilter);
    }
}
