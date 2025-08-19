package com.bytedance.timonbase.report;

import android.app.Application;
import android.os.Handler;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.bytedance.timonbase.report.FeatInitialReporter;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FeatInitialReporter {
    public static volatile ConcurrentHashMap<String, Function0<Object>> LIZ;
    public static final Set<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        if (TMEnv.LIZ) {
            jsonObject2.addProperty("default", (Number) 1);
        } else {
            jsonObject2.addProperty("default", (Number) 100);
        }
        jsonObject.add("sample_rate", jsonObject2);
        tMDataCollector.addDefaultSampleRate("timon_feat_initial", jsonObject);
        LIZ = new ConcurrentHashMap<>();
        LIZIZ = new LinkedHashSet();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(298));
    }

    public static void LIZIZ(String str) {
        LIZ(str, new ALambdaS842S0100000_11(Boolean.TRUE, 351), true);
    }

    public static void LIZJ(String str, String str2) {
        LIZ(str, new ALambdaS842S0100000_11(str2, 351), true);
    }

    @JvmStatic
    public static final void LIZLLL(TimonPipeline timonPipeline, boolean z) {
        String strName = timonPipeline.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("systems_");
        sb.append(strName);
        LIZ(StringBuilderCache.release(sb), new ALambdaS842S0100000_11(timonPipeline, 352), z);
    }

    @JvmStatic
    public static final void LIZ(String str, Function0<String> function0, boolean z) {
        Set<String> set = LIZIZ;
        if (set.contains(str)) {
            return;
        }
        LIZ.put(str, function0);
        set.add(str);
        if (z) {
            Lazy lazy = LIZJ;
            QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
            ((Handler) lazy.getValue()).postDelayed(new Runnable() { // from class: X.0IUh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    ConcurrentHashMap<String, Function0<Object>> concurrentHashMap = FeatInitialReporter.LIZ;
                    ConcurrentHashMap<String, Function0<Object>> concurrentHashMap2 = FeatInitialReporter.LIZ;
                    FeatInitialReporter.LIZ = new ConcurrentHashMap<>();
                    for (Map.Entry<String, Function0<Object>> entry : concurrentHashMap2.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue().invoke());
                    }
                    if (TMEnv.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("processID : ");
                        sb.append(Process.myPid());
                        sb.append(", mainProcess: ");
                        Application application = TMEnv.LJ;
                        if (application == null) {
                            Intrinsics.throwNpe();
                        }
                        sb.append(C1246500iQv.LIZJ(application));
                        sb.append(' ');
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        StringBuilderCache.release(sb);
                    }
                    TMDataCollector.INSTANCE.reportAppLog("timon_feat_initial", jSONObject, false, null);
                }
            }, 30000L);
        }
    }
}
