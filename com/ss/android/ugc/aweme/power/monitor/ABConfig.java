package com.ss.android.ugc.aweme.power.monitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ABConfig {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public static boolean LIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(795));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$powerMonitorPlayOpen$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "power_monitor_play_open", 31744, false));
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$threadNameRules$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<String> invoke() {
                JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "power_monitor_thread_name_rule", 31744, JsonElement.class, null);
                Lazy lazy = ABConfig.LIZ;
                if (jsonElement == null) {
                    return new ArrayList();
                }
                ArrayList arrayList = new ArrayList();
                try {
                    JSONObject jSONObject = new JSONObject(jsonElement.toString());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys != null) {
                        if (!itKeys.hasNext()) {
                            return arrayList;
                        }
                        String next = itKeys.next();
                        if (jSONObject.optBoolean(next, false)) {
                            Intrinsics.checkNotNull(next);
                            arrayList.add(next);
                        }
                    }
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.mon.ABConfig", "initThreadNameRule", "java/lang/Exception", ProfileManager.VERSION);
                    return arrayList;
                }
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$addInfoOpt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "power_monitor_add_info", 31744, false));
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$addNormalizedCpu$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "power_monitor_add_normalized_cpu", 31744, false));
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$addSystemCpu$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "power_monitor_add_system_cpu", 31744, false));
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<List<Long>>() { // from class: com.ss.android.ugc.aweme.power.monitor.ABConfig$policyMaxFreq$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Long> invoke() {
                JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "power_monitor_policy_max_freq", 31744, JsonElement.class, null);
                Lazy lazy = ABConfig.LIZ;
                if (jsonElement == null) {
                    return new ArrayList();
                }
                ArrayList arrayList = new ArrayList();
                try {
                    JSONObject jSONObject = new JSONObject(jsonElement.toString());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys != null) {
                        if (!itKeys.hasNext()) {
                            return arrayList;
                        }
                        long jOptLong = jSONObject.optLong(itKeys.next(), -1L);
                        if (jOptLong != -1) {
                            arrayList.add(Long.valueOf(jOptLong));
                        }
                    }
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.mon.ABConfig", "initPolicyMaxFreq", "java/lang/Exception", ProfileManager.VERSION);
                    return arrayList;
                }
            }
        });
    }
}
