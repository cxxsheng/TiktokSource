package com.bytedance.ug.sdk.luckydog.api.time;

import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.CallbackCenter;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class TimeManager {
    public static volatile TimeManager LJI = null;
    public static long LJII = 0;
    public static volatile int LJIIIIZZ = -1;
    public volatile long LIZ = LuckyDogLocalStorage.LIZ();
    public volatile long LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public final CopyOnWriteArrayList<IServiceTimeListener> LJ;
    public EmptyLifecycleCallback LJFF;

    public static TimeManager inst() {
        if (LJI == null) {
            synchronized (TimeManager.class) {
                if (LJI == null) {
                    LJI = new TimeManager();
                }
            }
        }
        return LJI;
    }

    public TimeManager() {
        long lastServerTime;
        LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
        if (localSettings == null) {
            lastServerTime = SharePrefHelper.getInstance("activity_local.sp").LIZ(0L, "key_last_server_time");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLastServerTime time = ");
            sb.append(lastServerTime);
            LuckyDogLogger.i("LuckyDogLocalStorage", StringBuilderCache.release(sb));
        } else {
            lastServerTime = localSettings.getLastServerTime();
        }
        this.LIZIZ = lastServerTime;
        this.LJ = new CopyOnWriteArrayList<>();
        this.LJFF = new EmptyLifecycleCallback() { // from class: X.150b
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterBackground(Activity activity) {
                super.onEnterBackground(activity);
                TimeManager timeManager = this.a;
                long j = timeManager.LIZIZ;
                LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings2 == null) {
                    SharePrefHelper.getInstance("activity_local.sp").LIZLLL(j, "key_last_server_time");
                } else {
                    localSettings2.setLastServerTime(j);
                }
                long j2 = timeManager.LIZ;
                LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings3 == null) {
                    SharePrefHelper.getInstance("activity_local.sp").LIZLLL(j2, "key_time_interval");
                } else {
                    localSettings3.setTimeInterval(j2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setLocalTime update lastServerTime = ");
                sb2.append(timeManager.LIZIZ);
                sb2.append(" , interval = ");
                sb2.append(timeManager.LIZ);
                LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb2));
                if (!this.a.LIZJ) {
                    LuckyDogLogger.d("TimeManager", "setBootTime can't update not update time");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                if (Math.abs(jCurrentTimeMillis - LuckyDogLocalStorage.LIZIZ()) <= 1000) {
                    return;
                }
                LuckyDogLocalSettings localSettings4 = LuckyDogSettingsManager.getLocalSettings();
                if (localSettings4 == null) {
                    SharePrefHelper.getInstance("activity_local.sp").LIZLLL(jCurrentTimeMillis, "key_boot_time");
                } else {
                    localSettings4.setTimeManagerOldBoot(jCurrentTimeMillis);
                }
            }
        };
        LifecycleSDK.registerAppLifecycleCallback(this.LJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getCurrentTimeStamp() {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.time.TimeManager.getCurrentTimeStamp():long");
    }

    public void registerTimeCheckListener(IServiceTimeListener iServiceTimeListener) {
        this.LJ.add(iServiceTimeListener);
    }

    public static void LIZIZ(JSONObject jSONObject) {
        LuckyDogLogger.d("TimeManager", "updateBootEnable");
        if (jSONObject == null) {
            LuckyDogLogger.i("TimeManager", "updateBootEnable appSettings = null");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog");
        if (jSONObjectOptJSONObject == null) {
            LuckyDogLogger.i("TimeManager", "updateBootEnable dogSettingsData = null");
            return;
        }
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("lucky_time_enable_boot", false);
        SharePrefHelper.getInstance().setPref("lucky_time_enable_boot", zOptBoolean);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBootEnable isBootEnable = ");
        sb.append(zOptBoolean);
        LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb));
    }

    public final void LIZ(long j, long j2) throws JSONException {
        long j3;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serverTime: ");
        sb.append(j);
        sb.append(", requestTime: ");
        sb.append(j2);
        LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb));
        if (j >= 1000000000000L && j2 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j4 = jElapsedRealtime - j2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("currentTimeStamp: ");
            sb2.append(jElapsedRealtime);
            sb2.append(", duration: ");
            sb2.append(j4);
            LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb2));
            if (j4 <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && j4 > 0) {
                long j5 = j + (j4 / 2);
                long j6 = j5 - jElapsedRealtime;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("calculateServerTime: ");
                sb3.append(j5);
                sb3.append(", currentTimeInterval: ");
                sb3.append(j6);
                sb3.append(", localTimeInterval: ");
                sb3.append(this.LIZ);
                sb3.append(" , lastServerTime: ");
                sb3.append(this.LIZIZ);
                LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb3));
                if (this.LIZ != 0 && this.LIZIZ != 0 && Math.abs(j6 - this.LIZ) <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && j4 >= 5000) {
                    j3 = 0;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("mTimeInterval: ");
                    sb4.append(this.LIZ);
                    sb4.append(" -> ");
                    sb4.append(j6);
                    LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb4));
                    if (this.LIZJ && this.LIZ != 0 && Math.abs(j6 - this.LIZ) > 1000) {
                        float fAbs = Math.abs(j6 - this.LIZ) / 1000.0f;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("diff_time", fAbs).put("duration", j4);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.tim19.TimeMonitor", "sendCalibratorFluctuationEvent", "org/json/JSONException", ProfileManager.VERSION);
                            LuckyDogLogger.e("sendCalibratorFluctuationEvent", e.getLocalizedMessage(), e);
                        }
                        LuckyDogAppLog.onAppLogEvent("luckydog_calibrator_fluctuation", jSONObject);
                    }
                    this.LIZ = j6;
                    this.LIZIZ = j5;
                    j3 = 0;
                }
                if (j5 > j3) {
                    boolean z = !this.LIZJ;
                    this.LIZJ = true;
                    long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                    LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                    if (localSettings == null) {
                        SharePrefHelper.getInstance("activity_local.sp").LIZLLL(jCurrentTimeMillis, "key_boot_time");
                    } else {
                        localSettings.setTimeManagerOldBoot(jCurrentTimeMillis);
                    }
                    Iterator<IServiceTimeListener> it = this.LJ.iterator();
                    while (it.hasNext()) {
                        IServiceTimeListener next = it.next();
                        if (next != null) {
                            next.onchange(z, j5);
                        }
                    }
                    if (z) {
                        if (LuckyDogSDKApiManager.getInstance().getDebugToolStatus()) {
                            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                            if (luckyDogApiConfigManager.isDebug()) {
                                Application application = luckyDogApiConfigManager.getApplication();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("首次时间校准成功\n");
                                sb5.append(j5);
                                ToastUtil.showToast(application, StringBuilderCache.release(sb5));
                            }
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("首次时间校准成功 service_time = ");
                        sb6.append(j5);
                        LuckyDogLogger.i("TimeManager", StringBuilderCache.release(sb6));
                    }
                }
                long j7 = TimeJumpEvent.LIZIZ;
                TimeJumpEvent.LIZIZ = j5;
                long j8 = TimeJumpEvent.LIZJ;
                TimeJumpEvent.LIZJ = j6;
                long j9 = j6 - j8;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("oldLastCalculateTime: ");
                sb7.append(j7);
                sb7.append(", newLastCalculateTime: ");
                sb7.append(j5);
                sb7.append(", oldTimeInterval: ");
                sb7.append(j8);
                sb7.append(", newTimeInterval: ");
                sb7.append(j6);
                LuckyDogLogger.d("TimeManager", StringBuilderCache.release(sb7));
                if (j8 > 0 && Math.abs(j9) > TimeJumpEvent.LIZ) {
                    CallbackCenter.LIZ(new TimeJumpEvent(j9));
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        JSONObject jSONObjectPut = jSONObject2.put("last_server_time", j7);
                        if (j9 > 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        jSONObjectPut.put("change_type", i);
                        LuckyDogMonitor.onMonitorEvent("luckydog_calibrator_time_change", jSONObject2);
                        return;
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.tim19.TimeMonitor", "onTimeJump", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return;
                    }
                }
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("duration not valid: ");
            sb8.append(j4);
            LuckyDogLogger.w("TimeManager", StringBuilderCache.release(sb8));
            return;
        }
        LuckyDogMonitor.onMonitorEvent("luckydog_calibrator_time_invalid", null);
    }
}
