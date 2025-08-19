package com.tt.miniapp.component.nativeview.bgplay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class SystemEventCapture {
    public static volatile boolean hasStartSystemEventCapture;
    public static boolean isScreenOff;
    public static long lastRecentOrHomeTime;
    public static final SystemEventCapture INSTANCE = new SystemEventCapture();
    public static ArrayList<OnSystemEventListener> listeners = new ArrayList<>();
    public static final SystemEventCapture$DEFAULT_RECEIVER$1 DEFAULT_RECEIVER = new BroadcastReceiver() { // from class: com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture$DEFAULT_RECEIVER$1
        public AsyncContext _async_context;

        public void com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1__onReceive$___twin___(android.content.Context r8, android.content.Intent r9) {
            /*
                Method dump skipped, instructions count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture$DEFAULT_RECEIVER$1.com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1__onReceive$___twin___(android.content.Context, android.content.Intent):void");
        }

        public static void com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(SystemEventCapture$DEFAULT_RECEIVER$1 systemEventCapture$DEFAULT_RECEIVER$1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(systemEventCapture$DEFAULT_RECEIVER$1, context, intent);
        }

        public static void com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(SystemEventCapture$DEFAULT_RECEIVER$1 systemEventCapture$DEFAULT_RECEIVER$1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            systemEventCapture$DEFAULT_RECEIVER$1.com_tt_miniapp_component_nativeview_bgplay_SystemEventCapture$DEFAULT_RECEIVER$1__onReceive$___twin___(context, intent);
        }
    };

    public interface OnSystemEventListener {
        void onHome();

        void onRecentApps();

        void onScreenOff();

        void onScreenOn();

        void onScreenUnLock();
    }

    /* loaded from: classes4.dex */
    public static class OnSystemEventListenerAdapter implements OnSystemEventListener {
        @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
        public void onHome() {
        }

        @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
        public void onRecentApps() {
        }

        @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
        public void onScreenOff() {
        }

        @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
        public void onScreenOn() {
        }

        @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
        public void onScreenUnLock() {
        }
    }

    public final boolean checkIsScreenOff() {
        return isScreenOff;
    }

    public final ArrayList<OnSystemEventListener> getListeners() {
        return listeners;
    }

    public final boolean checkHasRecentAppOrHome() {
        if (System.currentTimeMillis() - lastRecentOrHomeTime <= 800) {
            return true;
        }
        return false;
    }

    public final synchronized void dispatchHome() {
        Iterator<OnSystemEventListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().onHome();
        }
    }

    public final synchronized void dispatchRecentApps() {
        Iterator<OnSystemEventListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().onRecentApps();
        }
    }

    public final synchronized void dispatchScreenOff() {
        Iterator<OnSystemEventListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().onScreenOff();
        }
    }

    public final synchronized void dispatchScreenOn() {
        Iterator<OnSystemEventListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().onScreenOn();
        }
    }

    public final synchronized void dispatchScreenUnLock() {
        Iterator<OnSystemEventListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().onScreenUnLock();
        }
    }

    public final void setListeners(ArrayList<OnSystemEventListener> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        listeners = arrayList;
    }

    public final synchronized void removeSystemEventListener(OnSystemEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.remove(listener);
    }

    public final synchronized void addSystemEventListener(OnSystemEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public final synchronized void stopSystemEventCapture(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (hasStartSystemEventCapture) {
            try {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("SystemEventCapture", "stop system event capture");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, DEFAULT_RECEIVER);
                hasStartSystemEventCapture = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.sys20", "stosysecap", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SystemEventCapture", e);
            }
        }
    }

    public final synchronized void startSystemEventCapture(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!hasStartSystemEventCapture) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SystemEventCapture", "start system event capture");
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                if (Build.VERSION.SDK_INT >= 34) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, DEFAULT_RECEIVER, intentFilter, 2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, DEFAULT_RECEIVER, intentFilter);
                }
                hasStartSystemEventCapture = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.sys20", "stsysecap", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SystemEventCapture", e);
            }
        }
    }
}
