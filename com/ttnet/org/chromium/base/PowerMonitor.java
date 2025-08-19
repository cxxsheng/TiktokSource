package com.ttnet.org.chromium.base;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ttnet.org.chromium.base.TTLifeCycleMonitor;
import com.ttnet.org.chromium.base.compat.ApiHelperForQ;
import com.ttnet.org.chromium.build.BuildConfig;

/* loaded from: classes3.dex */
public class PowerMonitor implements TTLifeCycleMonitor.AppStateListener {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static String CRONET_ACTION_BACK;
    public static String CRONET_ACTION_FORE;
    public static String WSCHANNEL_ACTION_BACK;
    public static String WSCHANNEL_ACTION_FORE;
    public static boolean mListenAppStateIndependently;
    public static PowerMonitor sInstance;
    public static String sPackageName;
    public static long sReceiveBackAction;
    public static long sReceiveForeAction;
    public static AppStateReceiver sReceiver;
    public boolean mIsBatteryPower;
    public static final String TAG = "PowerMonitor";
    public static TTLifeCycleMonitor mLifeCycleMonitor = new TTLifeCycleMonitor();

    public interface Natives {
        void onBatteryChargingChanged();

        void onInstantResume();

        void onInstantSuspend();

        void onResume();

        void onSuspend();

        void onThermalStatusChanged(int i);
    }

    public static void createForTests() {
        sInstance = new PowerMonitor();
    }

    @Override // com.ttnet.org.chromium.base.TTLifeCycleMonitor.AppStateListener
    public void onInstantEnterToBackground() {
        PowerMonitorJni.get().onInstantSuspend();
    }

    @Override // com.ttnet.org.chromium.base.TTLifeCycleMonitor.AppStateListener
    public void onInstantEnterToForeground() {
        PowerMonitorJni.get().onInstantResume();
    }

    public static int getRemainingBatteryCapacity() {
        if (sInstance == null) {
            create();
        }
        return getRemainingBatteryCapacityImpl();
    }

    public static boolean isBatteryPower() {
        if (sInstance == null) {
            create();
        }
        return sInstance.mIsBatteryPower;
    }

    public static void mockAppResumeForTesting() {
        if (BuildConfig.DCHECK_IS_ON) {
            PowerMonitorJni.get().onResume();
        }
    }

    public static void mockAppSuspendForTesting() {
        if (BuildConfig.DCHECK_IS_ON) {
            PowerMonitorJni.get().onSuspend();
        }
    }

    public static int getRemainingBatteryCapacityImpl() {
        return ((BatteryManager) ContextUtils.getApplicationContext().getSystemService("batterymanager")).getIntProperty(1);
    }

    public static int getCurrentThermalStatus() {
        if (Build.VERSION.SDK_INT < 29) {
            return -1;
        }
        if (sInstance == null) {
            create();
        }
        PowerManager powerManager = (PowerManager) ContextUtils.getApplicationContext().getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ApiHelperForQ.getCurrentThermalStatus(powerManager);
    }

    @Override // com.ttnet.org.chromium.base.TTLifeCycleMonitor.AppStateListener
    public void onEnterToBackground() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (TTProcessUtils.isMainProcess(applicationContext)) {
            Intent intent = new Intent();
            intent.setAction(CRONET_ACTION_BACK);
            if (!TextUtils.isEmpty(sPackageName)) {
                intent.setPackage(sPackageName);
            }
            try {
                applicationContext.sendBroadcast(intent);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        PowerMonitorJni.get().onSuspend();
    }

    @Override // com.ttnet.org.chromium.base.TTLifeCycleMonitor.AppStateListener
    public void onEnterToForeground() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (TTProcessUtils.isMainProcess(applicationContext)) {
            Intent intent = new Intent();
            intent.setAction(CRONET_ACTION_FORE);
            if (!TextUtils.isEmpty(sPackageName)) {
                intent.setPackage(sPackageName);
            }
            try {
                applicationContext.sendBroadcast(intent);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        PowerMonitorJni.get().onResume();
    }

    public static void create() {
        if (sInstance != null) {
            return;
        }
        Context applicationContext = ContextUtils.getApplicationContext();
        sInstance = new PowerMonitor();
        Intent intentRegisterNonExportedBroadcastReceiver = ContextUtils.registerNonExportedBroadcastReceiver(applicationContext, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterNonExportedBroadcastReceiver != null) {
            boolean z = false;
            if (intentRegisterNonExportedBroadcastReceiver.getIntExtra("plugged", 0) == 0) {
                z = true;
            }
            onBatteryChargingChanged(z);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        ContextUtils.registerNonExportedBroadcastReceiver(applicationContext, new BroadcastReceiver() { // from class: com.ttnet.org.chromium.base.PowerMonitor.1
            public AsyncContext _async_context;

            public void com_ttnet_org_chromium_base_PowerMonitor$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_ttnet_org_chromium_base_PowerMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ttnet_org_chromium_base_PowerMonitor$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ttnet_org_chromium_base_PowerMonitor$1__onReceive$___twin___(Context context, Intent intent) {
                PowerMonitor.onBatteryChargingChanged(intent.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED"));
            }

            public static void com_ttnet_org_chromium_base_PowerMonitor$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_ttnet_org_chromium_base_PowerMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
            }

            public static void com_ttnet_org_chromium_base_PowerMonitor$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass1.com_ttnet_org_chromium_base_PowerMonitor$1__onReceive$___twin___(context, intent);
            }
        }, intentFilter);
        sPackageName = applicationContext.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sPackageName);
        sb.append(".cronet.APP_BACKGROUND");
        CRONET_ACTION_BACK = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(sPackageName);
        sb2.append(".cronet.APP_FOREGROUND");
        CRONET_ACTION_FORE = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(sPackageName);
        sb3.append(".wschannel.APP_BACKGROUND");
        WSCHANNEL_ACTION_BACK = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(sPackageName);
        sb4.append(".wschannel.APP_FOREGROUND");
        WSCHANNEL_ACTION_FORE = StringBuilderCache.release(sb4);
        if (!TTProcessUtils.isMainProcess(applicationContext) && !mListenAppStateIndependently) {
            sReceiver = new AppStateReceiver();
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction(CRONET_ACTION_BACK);
            intentFilter2.addAction(CRONET_ACTION_FORE);
            intentFilter2.addAction(WSCHANNEL_ACTION_BACK);
            intentFilter2.addAction(WSCHANNEL_ACTION_FORE);
            ContextUtils.registerNonExportedBroadcastReceiver(applicationContext, sReceiver, intentFilter2);
            return;
        }
        if (!(applicationContext instanceof Application)) {
            return;
        }
        mLifeCycleMonitor.setAppStateChangedListener(sInstance);
        ((Application) applicationContext).registerActivityLifecycleCallbacks(mLifeCycleMonitor);
    }

    public static void setListenAppStateIndependently(boolean z) {
        mListenAppStateIndependently = z;
    }

    public static void onBatteryChargingChanged(boolean z) {
        sInstance.mIsBatteryPower = z;
        PowerMonitorJni.get().onBatteryChargingChanged();
    }

    public static class AppStateReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver__onReceive$___twin___(Context context, Intent intent) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String action = intent.getAction();
            if (!action.equals(PowerMonitor.CRONET_ACTION_FORE) && !action.equals(PowerMonitor.WSCHANNEL_ACTION_FORE)) {
                if (action.equals(PowerMonitor.CRONET_ACTION_BACK) || action.equals(PowerMonitor.WSCHANNEL_ACTION_BACK)) {
                    long j = jCurrentTimeMillis - PowerMonitor.sReceiveBackAction;
                    PowerMonitor.sReceiveBackAction = jCurrentTimeMillis;
                    if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        PowerMonitorJni.get().onSuspend();
                        return;
                    }
                    return;
                }
                return;
            }
            long j2 = jCurrentTimeMillis - PowerMonitor.sReceiveForeAction;
            PowerMonitor.sReceiveForeAction = jCurrentTimeMillis;
            if (j2 <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return;
            }
            PowerMonitorJni.get().onResume();
        }

        public static void com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AppStateReceiver appStateReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(appStateReceiver, context, intent);
        }

        public static void com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AppStateReceiver appStateReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            appStateReceiver.com_ttnet_org_chromium_base_PowerMonitor$AppStateReceiver__onReceive$___twin___(context, intent);
        }
    }
}
