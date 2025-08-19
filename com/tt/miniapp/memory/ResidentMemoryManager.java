package com.tt.miniapp.memory;

import android.app.ActivityManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ResidentMemoryManager {
    public static final ResidentMemoryManager INSTANCE;
    public static final Lazy configJo$delegate;
    public static boolean isAppMemoryWarningKillEnabled;
    public static boolean isMemoryWarningGcEnabled;
    public static boolean isMemoryWarningKillEnabled;
    public static boolean isOnMemoryWarningState;
    public static long lastGcTime;
    public static Long lowMemoryDeviceKillDur;
    public static long memoryWarningDurationThreshold;
    public static long memoryWarningGcDurationThreshold;
    public static Long memoryWarningKillDur;
    public static long memoryWarningKillTimeThreshold;
    public static int miniAppAmountThreshold;
    public static final Lazy miniAppKillMin$delegate;
    public static long miniAppKillTimeThreshold;
    public static int miniGameAmountThreshold;
    public static long miniGameKillTimeThreshold;
    public static final Lazy revisitOptJa$delegate;
    public static int scGameAmountThreshold;

    public final int getMiniAppAmountThreshold() {
        return miniAppAmountThreshold;
    }

    public final long getMiniAppKillTimeThreshold() {
        return miniAppKillTimeThreshold;
    }

    public final int getMiniGameAmountThreshold() {
        return miniGameAmountThreshold;
    }

    public final long getMiniGameKillTimeThreshold() {
        return miniGameKillTimeThreshold;
    }

    public final int getScGameAmountThreshold() {
        return scGameAmountThreshold;
    }

    private final int getMiniAppKillMin() {
        return ((Number) miniAppKillMin$delegate.getValue()).intValue();
    }

    private final JSONArray getRevisitOptJa() {
        return (JSONArray) revisitOptJa$delegate.getValue();
    }

    public final JSONObject getConfigJo() {
        return (JSONObject) configJo$delegate.getValue();
    }

    public final boolean canTriggerGc() {
        if (!isMemoryWarningGcEnabled) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastGcTime <= memoryWarningGcDurationThreshold) {
            return false;
        }
        lastGcTime = jCurrentTimeMillis;
        return true;
    }

    private final long getMemorySize() {
        Object systemService = BdpBaseApp.getApplication().getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            long j2 = 1024;
            return (j / j2) / j2;
        }
        return 0L;
    }

    static {
        ResidentMemoryManager residentMemoryManager = new ResidentMemoryManager();
        INSTANCE = residentMemoryManager;
        miniAppKillTimeThreshold = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        miniGameKillTimeThreshold = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        miniAppAmountThreshold = 4;
        miniGameAmountThreshold = 5;
        scGameAmountThreshold = 4;
        memoryWarningKillTimeThreshold = 60000L;
        memoryWarningDurationThreshold = 30000L;
        memoryWarningGcDurationThreshold = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        configJo$delegate = LazyKt__LazyJVMKt.lazy((ResidentMemoryManager$configJo$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.memory.ResidentMemoryManager$configJo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                JSONObject jSONObjectOptJSONObject;
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_resident_memory_ab");
                if (settingJson == null || (jSONObjectOptJSONObject = settingJson.optJSONObject("android")) == null) {
                    JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_resident_memory_ab");
                    if (settings != null) {
                        return settings.optJSONObject("android");
                    }
                    return null;
                }
                return jSONObjectOptJSONObject;
            }
        });
        JSONObject configJo = residentMemoryManager.getConfigJo();
        if (configJo != null && configJo.optBoolean("switch", false)) {
            if (residentMemoryManager.getMemorySize() <= configJo.optLong("memory_size", -1L)) {
                long jOptInt = configJo.optInt("app_kill_time", 5) * 60000;
                miniAppKillTimeThreshold = jOptInt;
                lowMemoryDeviceKillDur = Long.valueOf(jOptInt);
                isAppMemoryWarningKillEnabled = configJo.optBoolean("app_memory_warning_kill_enabled", false);
                miniGameKillTimeThreshold = configJo.optInt("game_kill_time", 5) * 60000;
                miniAppAmountThreshold = configJo.optInt("app_amount", 4);
                miniGameAmountThreshold = configJo.optInt("game_amount", 5);
                scGameAmountThreshold = configJo.optInt("sc_game_amount", 4);
                isMemoryWarningKillEnabled = configJo.optBoolean("memory_warning_kill_enabled", false);
                memoryWarningKillTimeThreshold = configJo.optInt("memory_warning_kill_time", 1) * 60000;
                memoryWarningDurationThreshold = configJo.optInt("memory_warning_duration", 30) * 1000;
                isMemoryWarningGcEnabled = configJo.optBoolean("memory_warning_gc_enabled", false);
                memoryWarningGcDurationThreshold = configJo.optInt("memory_warning_gc_duration", 10) * 1000;
            }
        }
        revisitOptJa$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(563));
        miniAppKillMin$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(562));
    }

    public final void setMiniAppAmountThreshold(int i) {
        miniAppAmountThreshold = i;
    }

    public final void setMiniAppKillTimeThreshold(long j) {
        miniAppKillTimeThreshold = j;
    }

    public final void setMiniGameAmountThreshold(int i) {
        miniGameAmountThreshold = i;
    }

    public final void setMiniGameKillTimeThreshold(long j) {
        miniGameKillTimeThreshold = j;
    }

    public final void setScGameAmountThreshold(int i) {
        scGameAmountThreshold = i;
    }

    public final void onMemoryWarning(boolean z) {
        if (isOnMemoryWarningState) {
            return;
        }
        if (isMemoryWarningKillEnabled || (isAppMemoryWarningKillEnabled && !z)) {
            isOnMemoryWarningState = true;
            final long j = miniAppKillTimeThreshold;
            final long j2 = miniGameKillTimeThreshold;
            BdpPool.postMain(memoryWarningDurationThreshold, new Runnable() { // from class: com.tt.miniapp.memory.ResidentMemoryManager.onMemoryWarning.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ResidentMemoryManager residentMemoryManager = ResidentMemoryManager.INSTANCE;
                    residentMemoryManager.setMiniAppKillTimeThreshold(j);
                    residentMemoryManager.setMiniGameKillTimeThreshold(j2);
                    ResidentMemoryManager.memoryWarningKillDur = null;
                    ResidentMemoryManager.isOnMemoryWarningState = false;
                }
            });
            memoryWarningKillDur = Long.valueOf(memoryWarningKillTimeThreshold);
            long j3 = memoryWarningKillTimeThreshold;
            miniAppKillTimeThreshold = j3;
            miniGameKillTimeThreshold = j3;
        }
    }

    public final long getMiniAppKillMs(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Long l = lowMemoryDeviceKillDur;
        if (l != null) {
            return l.longValue();
        }
        JSONArray revisitOptJa = getRevisitOptJa();
        if (revisitOptJa != null) {
            long jQueryLastTime = RevisitHelper.queryLastTime(appContext.getAppInfo().getAppId());
            if (jQueryLastTime > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jQueryLastTime;
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, revisitOptJa.length()), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                    while (true) {
                        int i = first + 1;
                        if (i >= revisitOptJa.length()) {
                            break;
                        }
                        long jOptLong = revisitOptJa.optLong(first);
                        long jOptLong2 = revisitOptJa.optLong(i);
                        if (jCurrentTimeMillis < TimeUnit.DAYS.toMillis(jOptLong)) {
                            return jOptLong2 * 60000;
                        }
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                }
            }
        }
        Long l2 = memoryWarningKillDur;
        if (l2 != null) {
            return l2.longValue();
        }
        return getMiniAppKillMin() * 60000;
    }
}
