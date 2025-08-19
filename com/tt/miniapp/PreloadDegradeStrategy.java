package com.tt.miniapp;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadDegradeStrategy {
    public static boolean mHighAvgLoadInfer;
    public static long mHighAvgLoadInferExpireTime;
    public static boolean mPythiaLowPerfInfer;
    public static long mPythiaLowPerfInferExpireTime;
    public static final PreloadDegradeStrategy INSTANCE = new PreloadDegradeStrategy();
    public static final Lazy libra$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public static final Lazy strategyService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public static final HashMap<String, DegradeStrategyConfig> sStrategyCache = new HashMap<>();
    public static final Lazy commonStrategy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(507));
    public static final Lazy degradeUnisusInit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(508));
    public static final Lazy isHighActiveness$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(509));

    @JvmStatic
    public static /* synthetic */ void getCommonStrategy$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getDegradeUnisusInit$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getLibra$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMHighAvgLoadInfer$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMHighAvgLoadInferExpireTime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPythiaLowPerfInfer$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPythiaLowPerfInferExpireTime$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getSStrategyCache$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getStrategyService$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isHighActiveness$annotations() {
    }

    public static final DegradeStrategyConfig getCommonStrategy() {
        return (DegradeStrategyConfig) commonStrategy$delegate.getValue();
    }

    public static final boolean getDegradeUnisusInit() {
        return ((Boolean) degradeUnisusInit$delegate.getValue()).booleanValue();
    }

    public static final JSONObject getLibra() {
        return (JSONObject) libra$delegate.getValue();
    }

    public static final BdpAppStrategyService getStrategyService() {
        return (BdpAppStrategyService) strategyService$delegate.getValue();
    }

    public static final boolean isHighActiveness() {
        return ((Boolean) isHighActiveness$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean getHighAvgLoadInferCache() {
        if (SystemClock.elapsedRealtime() >= mHighAvgLoadInferExpireTime) {
            mHighAvgLoadInfer = highAvgLoadInfer();
            mHighAvgLoadInferExpireTime += SystemClock.elapsedRealtime() + 45000;
        }
        return mHighAvgLoadInfer;
    }

    @JvmStatic
    public static final boolean getPythiaLowPerfInferCache() {
        if (SystemClock.elapsedRealtime() >= mPythiaLowPerfInferExpireTime) {
            mPythiaLowPerfInfer = pythiaLowPerfInfer();
            mPythiaLowPerfInferExpireTime += SystemClock.elapsedRealtime() + 45000;
        }
        return mPythiaLowPerfInfer;
    }

    @JvmStatic
    public static final boolean highAvgLoadInfer() {
        JSONObject currentLoadAvg = getStrategyService().getCurrentLoadAvg();
        JSONObject currentWatson = getStrategyService().getCurrentWatson();
        if (!currentLoadAvg.optBoolean("is_valid", false)) {
            return false;
        }
        double dOptInt = currentLoadAvg.optInt("cpu_processor_nums", 1);
        double dOptDouble = currentLoadAvg.optDouble("one_minute_score", 0.0d) / dOptInt;
        double dOptDouble2 = currentLoadAvg.optDouble("five_minute_score", 0.0d) / dOptInt;
        int iOptInt = currentWatson.optInt("battery_temperature", 0);
        if (dOptDouble > 1.0d && dOptDouble2 > 1.0d) {
            if (iOptInt <= 38) {
                return false;
            }
        } else if (iOptInt < 40) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean pythiaLowPerfInfer() {
        JSONObject jSONObjectOptJSONObject = getStrategyService().getCurrentPythiaScore().optJSONObject("pythia_main");
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        double dOptDouble = jSONObjectOptJSONObject.optDouble("recent_value", 0.0d);
        double dOptDouble2 = jSONObjectOptJSONObject.optDouble("stable_value", 0.0d);
        double dOptDouble3 = jSONObjectOptJSONObject.optDouble("instant_value", 0.0d);
        if (dOptDouble2 > 0.0d) {
            if (dOptDouble2 >= 29.5d || dOptDouble2 <= 23.5d || dOptDouble <= 32.0d) {
                return false;
            }
        } else if (dOptDouble > 0.0d) {
            if (dOptDouble >= 30.5d) {
                return false;
            }
        } else if (dOptDouble3 > 0.0d && dOptDouble3 >= 31.3d) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void initStrategyInferValue(ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        extraParams.setHighActiveness(isHighActiveness());
        extraParams.setHighAvgLoad(getHighAvgLoadInferCache());
        extraParams.setPythiaLowPerf(getPythiaLowPerfInferCache());
    }

    @JvmStatic
    public static final DegradeStrategyConfig getStrategy(String str) {
        DegradeStrategyConfig commonStrategy;
        JSONObject jSONObjectOptJSONObject;
        if (Intrinsics.areEqual(str, "_common_strategy_")) {
            return getCommonStrategy();
        }
        BdpAppStrategyService strategyService = getStrategyService();
        Intrinsics.checkNotNullExpressionValue(strategyService, "strategyService");
        synchronized (strategyService) {
            HashMap<String, DegradeStrategyConfig> map = sStrategyCache;
            if (map.containsKey(str)) {
                DegradeStrategyConfig commonStrategy2 = map.get(str);
                if (commonStrategy2 == null) {
                    commonStrategy2 = getCommonStrategy();
                }
                return commonStrategy2;
            }
            JSONObject libra = getLibra();
            if (libra != null && (jSONObjectOptJSONObject = libra.optJSONObject(str)) != null) {
                commonStrategy = new DegradeStrategyConfig(jSONObjectOptJSONObject);
            } else {
                commonStrategy = null;
            }
            map.put(str, commonStrategy);
            if (commonStrategy == null) {
                commonStrategy = getCommonStrategy();
            }
            return commonStrategy;
        }
    }

    @JvmStatic
    public static final boolean isTaskEnable(ExtraParams extraParams, PreTaskDefine td) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(td, "td");
        if (isTaskForbid(extraParams, td) == null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String isTaskForbid(ExtraParams extraParams, PreTaskDefine td) {
        boolean z;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(td, "td");
        String preloadDegradeReason = extraParams.getPreloadDegradeReason();
        if (preloadDegradeReason.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        DegradeStrategyConfig strategy = getStrategy(preloadDegradeReason);
        if (strategy.getPositiveHighActiveInfer() && extraParams.isHighActiveness()) {
            return null;
        }
        if (strategy.getNegativeAvgLoadInfer() && extraParams.isHighAvgLoad()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(extraParams.getPreloadDegradeReason());
            sb.append('_');
            sb.append(td.name);
            sb.append("_highAvgLoad");
            return StringBuilderCache.release(sb);
        }
        if (strategy.getNegativePythiaInfer() && extraParams.isPythiaLowPerf()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(extraParams.getPreloadDegradeReason());
            sb2.append('_');
            sb2.append(td.name);
            sb2.append("_pythiaLowPerf");
            return StringBuilderCache.release(sb2);
        }
        if (td.level <= strategy.getMaxLevel()) {
            if (td.level < strategy.getMaxLevel()) {
                if (!td.canExcluded || !strategy.getExcludes().contains(td.name)) {
                    return null;
                }
            } else if (td.canExcluded) {
                if (!strategy.getExcludes().contains(td.name) && strategy.getTasks().contains(td.name)) {
                    return null;
                }
            } else if (strategy.getTasks().contains(td.name)) {
                return null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(extraParams.getPreloadDegradeReason());
        sb3.append('_');
        sb3.append(td.name);
        sb3.append("_lowLevelTask");
        return StringBuilderCache.release(sb3);
    }
}
