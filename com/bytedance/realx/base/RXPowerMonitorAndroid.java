package com.bytedance.realx.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class RXPowerMonitorAndroid {
    public static String TAG = "RXPowerMonitorAndroid";
    public static Intent batteryStatus;
    public static IntentFilter ifilter;
    public static PowerManager powerManager;
    public static Context context = ContextUtils.getApplicationContext();
    public static float batteryVolt = -1.0f;
    public static BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.bytedance.realx.base.RXPowerMonitorAndroid.1
        public AsyncContext _async_context;

        public void com_bytedance_realx_base_RXPowerMonitorAndroid$1_fork_by_transmit_onReceive(Context context2, Intent intent) {
            com_bytedance_realx_base_RXPowerMonitorAndroid$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_realx_base_RXPowerMonitorAndroid$1_fork_by_transmit_onReceive(context2, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_bytedance_realx_base_RXPowerMonitorAndroid$1__onReceive$___twin___(Context context2, Intent intent) {
            RXPowerMonitorAndroid.mChargeStatus = intent.getIntExtra("status", -1);
            RXPowerMonitorAndroid.mBatteryTemperature = intent.getIntExtra("temperature", -1);
            RXPowerMonitorAndroid.mBatteryLevel = intent.getIntExtra("level", -1);
        }

        public static void com_bytedance_realx_base_RXPowerMonitorAndroid$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_realx_base_RXPowerMonitorAndroid$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context2, intent);
        }

        public static void com_bytedance_realx_base_RXPowerMonitorAndroid$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass1.com_bytedance_realx_base_RXPowerMonitorAndroid$1__onReceive$___twin___(context2, intent);
        }
    };
    public static BroadcastReceiver batterySaverReceiver = new BroadcastReceiver() { // from class: com.bytedance.realx.base.RXPowerMonitorAndroid.2
        public AsyncContext _async_context;

        public void com_bytedance_realx_base_RXPowerMonitorAndroid$2_fork_by_transmit_onReceive(Context context2, Intent intent) {
            com_bytedance_realx_base_RXPowerMonitorAndroid$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_realx_base_RXPowerMonitorAndroid$2_fork_by_transmit_onReceive(context2, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_bytedance_realx_base_RXPowerMonitorAndroid$2__onReceive$___twin___(Context context2, Intent intent) {
            if (Build.MANUFACTURER.equalsIgnoreCase("Xiaomi")) {
                try {
                    RXPowerMonitorAndroid.mBatterySaveMode = Settings.System.getInt(context2.getContentResolver(), "POWER_SAVE_MODE_OPEN");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid$2", "com_bytedance_realx_base_RXPowerMonitorAndroid$2__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                RXPowerMonitorAndroid.mBatterySaveMode = RXPowerMonitorAndroid.powerManager.isPowerSaveMode() ? 1 : 0;
            }
        }

        public static void com_bytedance_realx_base_RXPowerMonitorAndroid$2_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass2 anonymousClass2, Context context2, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_realx_base_RXPowerMonitorAndroid$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass2, context2, intent);
        }

        public static void com_bytedance_realx_base_RXPowerMonitorAndroid$2_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass2 anonymousClass2, Context context2, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass2.com_bytedance_realx_base_RXPowerMonitorAndroid$2__onReceive$___twin___(context2, intent);
        }
    };
    public static int mCpuCoreCount = -1;
    public static int mChargeStatus = -1;
    public static int mBatteryLevel = -1;
    public static int mBatteryTemperature = -1;
    public static int mBatterySaveMode = -1;
    public static BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");

    public static int getBatteryMaxCapacity() {
        return 0;
    }

    public static int getVoltage() {
        return -1;
    }

    public static int getBatteryTemperature() {
        return mBatteryTemperature / 10;
    }

    public static int getBatteryCurrentCapacity() {
        try {
            BatteryManager batteryManager2 = batteryManager;
            if (batteryManager2 != null) {
                int longProperty = ((int) batteryManager2.getLongProperty(1)) / 1000;
                if (longProperty >= 0) {
                    return longProperty;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid", "getBatteryCurrentCapacity", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return -1;
    }

    public static int getBatteryLevel() {
        try {
            BatteryManager batteryManager2 = batteryManager;
            if (batteryManager2 != null && mBatteryLevel == -1) {
                mBatteryLevel = batteryManager2.getIntProperty(4);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid", "getBatteryLevel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return mBatteryLevel;
    }

    public static int getChargeStatus() {
        BatteryManager batteryManager2;
        try {
            if (Build.VERSION.SDK_INT >= 26 && (batteryManager2 = batteryManager) != null && mChargeStatus == -1) {
                mChargeStatus = batteryManager2.getIntProperty(6);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid", "getChargeStatus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        int i = mChargeStatus;
        if (i != 5 && i != 2) {
            return 0;
        }
        return 1;
    }

    public static int getScreenBrightness() {
        if (Build.MANUFACTURER.equalsIgnoreCase("Xiaomi")) {
            return -1;
        }
        return (int) ((Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1) / 255.0d) * 100.0d);
    }

    static {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        ifilter = intentFilter;
        batteryStatus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, mBroadcastReceiver, intentFilter);
        powerManager = (PowerManager) context.getSystemService("power");
    }

    public static int getBatteryDesignCapacity() {
        int iRound = 0;
        try {
            iRound = (int) Math.round(((Double) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(context), new Object[0])).doubleValue());
            return iRound;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid", "getBatteryDesignCapacity", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iRound;
        }
    }

    public static int getBatterySaveStatus() {
        try {
            String str = Build.MANUFACTURER;
            if (str.equalsIgnoreCase("Xiaomi") && powerManager != null && mBatterySaveMode == -1) {
                mBatterySaveMode = Settings.System.getInt(context.getContentResolver(), "POWER_SAVE_MODE_OPEN");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, batterySaverReceiver, new IntentFilter("miui.intent.action.POWER_SAVE_MODE_CHANGED"));
            } else {
                int i = 1;
                if (str.equalsIgnoreCase("Huawei")) {
                    if (Settings.System.getInt(context.getContentResolver(), "SmartModeStatus") == 4) {
                        mBatterySaveMode = 1;
                    } else {
                        mBatterySaveMode = 0;
                    }
                } else if (powerManager != null && mBatterySaveMode == -1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, batterySaverReceiver, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                    if (!powerManager.isPowerSaveMode()) {
                        i = 0;
                    }
                    mBatterySaveMode = i;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.ba.RXPowerMonitorAndroid", "getBatterySaveStatus", "java/lang/Exception", ProfileManager.VERSION);
            mBatterySaveMode = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return mBatterySaveMode;
    }
}
