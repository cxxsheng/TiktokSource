package com.bytedance.ruler.strategy.utils;

import X.C719402kf;
import X.C720902ku;
import X.C721002kv;
import X.C721202kx;
import X.C721502l0;
import X.C722002l5;
import X.C722102l6;
import X.C722302l8;
import X.C722402l9;
import X.C722602lB;
import X.InterfaceC721702l2;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.ruler.utils.ALogWrapper;
import com.bytedance.ruler.utils.AppLogWrapper;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class EventCenter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final Map map, final Map map2) {
        AppLogWrapper appLogWrapper = C721202kx.LJIIIIZZ;
        if (appLogWrapper != null) {
            appLogWrapper.LIZ("hard_code_error", new Function1<C720902ku, Unit>() { // from class: com.bytedance.ruler.strategy.utils.EventCenter$logHardcodeEvent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
                /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
                /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C720902ku c720902ku) {
                    C720902ku c720902ku2 = c720902ku;
                    C722002l5 c722002l5LIZLLL = C721202kx.LIZLLL("hard_code_error");
                    c720902ku2.LIZ = "rule_engine_hardcode_error";
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(map2);
                    ?? linkedHashMap2 = new LinkedHashMap();
                    List<String> list = c722002l5LIZLLL.LIZLLL;
                    if (list != null) {
                        for (Object obj : list) {
                            linkedHashMap2.put(obj, map.get(obj));
                        }
                    } else {
                        linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map);
                    }
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        if (!(entry.getValue() instanceof Number) && !(entry.getValue() instanceof String)) {
                            if (entry.getValue() instanceof Boolean) {
                                if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("rule_engine_");
                                    sb.append((String) entry.getKey());
                                    linkedHashMap.put(StringBuilderCache.release(sb), 1);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("rule_engine_");
                                    sb2.append((String) entry.getKey());
                                    linkedHashMap.put(StringBuilderCache.release(sb2), 0);
                                }
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("rule_engine_");
                            sb3.append((String) entry.getKey());
                            linkedHashMap.put(StringBuilderCache.release(sb3), entry.getValue());
                        }
                    }
                    c720902ku2.LIZJ = new JSONObject(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZJ(String str, Function0 function0) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            function0.invoke();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("invokeMethod", str);
            jSONObject.put("invokeTime", jElapsedRealtime2);
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            jSONObject.put("invokeThread", threadCurrentThread.getName());
            jSONObject.put("signature", StrategyStore.LIZLLL);
            InterfaceC721702l2 interfaceC721702l2 = C721202kx.LJIIIIZZ.LIZ;
            if (interfaceC721702l2 != null) {
                interfaceC721702l2.log("ruler_launch_perf", jSONObject);
            }
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.EventCenter", "logInvokeCostEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(final String str, final Map map, final C722302l8 c722302l8) {
        try {
            ALogWrapper aLogWrapper = C721202kx.LJIIIZ;
            if (aLogWrapper != null) {
                aLogWrapper.LIZ(2, new Function1<C721002kv, Unit>() { // from class: com.bytedance.ruler.strategy.utils.EventCenter$logSelectEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("rule_engine_generate_strategies:params=");
                        sb.append(map);
                        sb.append("\n result=");
                        sb.append(c722302l8);
                        c721002kv.LIZ = StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
            }
            AppLogWrapper appLogWrapper = C721202kx.LJIIIIZZ;
            if (appLogWrapper != null) {
                appLogWrapper.LIZ(str, new Function1<C720902ku, Unit>() { // from class: com.bytedance.ruler.strategy.utils.EventCenter$logSelectEvent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C720902ku c720902ku) throws JSONException {
                        C720902ku c720902ku2 = c720902ku;
                        c720902ku2.LIZ = "rule_engine_generate_strategies";
                        JSONObject jSONObject = new JSONObject();
                        c720902ku2.LIZIZ = jSONObject;
                        jSONObject.put("code", c722302l8.LIZIZ);
                        JSONObject jSONObject2 = c720902ku2.LIZIZ;
                        if (jSONObject2 != null) {
                            jSONObject2.put("strategyNames", c722302l8.LJ);
                        }
                        JSONObject jSONObject3 = c720902ku2.LIZIZ;
                        if (jSONObject3 != null) {
                            jSONObject3.put("source", str);
                        }
                        JSONObject jSONObject4 = c720902ku2.LIZIZ;
                        if (jSONObject4 != null) {
                            jSONObject4.put("use_fff", c722302l8.LIZ);
                        }
                        JSONObject jSONObject5 = new JSONObject();
                        c720902ku2.LIZLLL = jSONObject5;
                        jSONObject5.put("cost", c722302l8.LIZLLL.LIZLLL / 1000);
                        return Unit.INSTANCE;
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.EventCenter", "logSelectEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(final String str, final Map map, final C722102l6 c722102l6, final long j) {
        AppLogWrapper appLogWrapper;
        try {
            ALogWrapper aLogWrapper = C721202kx.LJIIIZ;
            if (aLogWrapper != null) {
                aLogWrapper.LIZ(3, new Function1<C721002kv, Unit>() { // from class: com.bytedance.ruler.strategy.utils.EventCenter$logEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("rule_engine_execute_result:params=");
                        sb.append(map);
                        sb.append("\n result=");
                        sb.append(c722102l6);
                        c721002kv.LIZ = StringBuilderCache.release(sb);
                        return Unit.INSTANCE;
                    }
                });
            }
            if (str != null && str.length() != 0 && (appLogWrapper = C721202kx.LJIIIIZZ) != null) {
                appLogWrapper.LIZ(str, new Function1<C720902ku, Unit>() { // from class: com.bytedance.ruler.strategy.utils.EventCenter$logEvent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
                    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C720902ku c720902ku) throws JSONException {
                        String str2;
                        JSONObject jSONObject;
                        boolean z;
                        C719402kf c719402kf;
                        String strLIZJ;
                        String asString;
                        C722402l9 c722402l9;
                        JsonElement jsonElement;
                        JsonObject asJsonObject;
                        JsonElement jsonElement2;
                        C722402l9 c722402l92;
                        JsonElement jsonElement3;
                        JsonObject asJsonObject2;
                        JsonElement jsonElement4;
                        C720902ku c720902ku2 = c720902ku;
                        C722002l5 c722002l5LIZLLL = C721202kx.LIZLLL(str);
                        c720902ku2.LIZ = "rule_engine_execute_result";
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Gson gson = new Gson();
                        ?? linkedHashMap2 = new LinkedHashMap();
                        List<String> list = c722002l5LIZLLL.LIZLLL;
                        if (list != null) {
                            for (Object obj : list) {
                                linkedHashMap2.put(obj, map.get(obj));
                            }
                        } else {
                            linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map);
                        }
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            if (!(entry.getValue() instanceof Number) && !(entry.getValue() instanceof String)) {
                                if (entry.getValue() instanceof Boolean) {
                                    if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("rule_engine_");
                                        sb.append((String) entry.getKey());
                                        linkedHashMap.put(StringBuilderCache.release(sb), 1);
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("rule_engine_");
                                        sb2.append((String) entry.getKey());
                                        linkedHashMap.put(StringBuilderCache.release(sb2), 0);
                                    }
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("rule_engine_");
                                sb3.append((String) entry.getKey());
                                linkedHashMap.put(StringBuilderCache.release(sb3), entry.getValue());
                            }
                        }
                        c720902ku2.LIZIZ = new JSONObject();
                        String asString2 = null;
                        if (c722102l6.LIZLLL == 0 && (!r1.LJIIIZ.isEmpty())) {
                            ArrayList<C722402l9> arrayList = c722102l6.LJIIIZ;
                            if (arrayList != null && (c722402l92 = arrayList.get(0)) != null && (jsonElement3 = c722402l92.LJ) != null && (asJsonObject2 = jsonElement3.getAsJsonObject()) != null && (jsonElement4 = asJsonObject2.get("action")) != null) {
                                asString = jsonElement4.getAsString();
                            } else {
                                asString = null;
                            }
                            JSONObject jSONObject2 = c720902ku2.LIZIZ;
                            if (jSONObject2 != null) {
                                if (asString == null) {
                                    asString = "";
                                }
                                jSONObject2.put("action", asString);
                            }
                            ArrayList<C722402l9> arrayList2 = c722102l6.LJIIIZ;
                            if (arrayList2 != null && (c722402l9 = arrayList2.get(0)) != null && (jsonElement = c722402l9.LJ) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get(MiPushCommandMessage.KEY_REASON)) != null) {
                                asString2 = jsonElement2.getAsString();
                            }
                            JSONObject jSONObject3 = c720902ku2.LIZIZ;
                            if (jSONObject3 != null) {
                                jSONObject3.put(MiPushCommandMessage.KEY_REASON, asString2);
                            }
                        } else {
                            JSONObject jSONObject4 = c720902ku2.LIZIZ;
                            if (jSONObject4 != null) {
                                jSONObject4.put("engine_error_code", c722102l6.LIZLLL);
                            }
                            JSONObject jSONObject5 = c720902ku2.LIZIZ;
                            if (jSONObject5 != null) {
                                jSONObject5.put("engine_error_msg", c722102l6.LJ);
                            }
                        }
                        if (c722102l6.LJIIJJI && C721202kx.LJJ == 2) {
                            str2 = C721502l0.LIZIZ;
                        } else {
                            List<RuleModel> list2 = StrategyStore.LIZ;
                            str2 = StrategyStore.LIZLLL;
                        }
                        JSONObject jSONObject6 = c720902ku2.LIZIZ;
                        if (jSONObject6 != null) {
                            jSONObject6.put("signature", str2);
                        }
                        JSONObject jSONObject7 = c720902ku2.LIZIZ;
                        if (jSONObject7 != null) {
                            String str3 = str;
                            if (str3 == null) {
                                str3 = "unkown";
                            }
                            jSONObject7.put("rule_engine_source", str3);
                        }
                        JSONObject jSONObject8 = c720902ku2.LIZIZ;
                        if (jSONObject8 != null) {
                            C722102l6 c722102l62 = c722102l6;
                            c722102l62.getClass();
                            JSONArray jSONArray = new JSONArray();
                            Iterator<C722402l9> it = c722102l62.LJIIIZ.iterator();
                            while (it.hasNext()) {
                                C722402l9 next = it.next();
                                JSONObject jSONObject9 = new JSONObject();
                                C719402kf c719402kf2 = next.LIZJ;
                                if ((c719402kf2 == null || (strLIZJ = c719402kf2.getKey()) == null) && ((c719402kf = next.LIZJ) == null || (strLIZJ = c719402kf.LIZJ()) == null)) {
                                    strLIZJ = "unknown";
                                }
                                jSONObject9.put(strLIZJ, next.LJ);
                                jSONArray.put(jSONObject9);
                            }
                            String string = jSONArray.toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "jsonArray.toString()");
                            jSONObject8.put("result", string);
                        }
                        JSONObject jSONObject10 = c720902ku2.LIZIZ;
                        if (jSONObject10 != null) {
                            jSONObject10.put("enable_strategy_select_cache", c722002l5LIZLLL.LIZIZ);
                        }
                        JSONObject jSONObject11 = c720902ku2.LIZIZ;
                        if (jSONObject11 != null) {
                            C722602lB c722602lB = C721202kx.LIZIZ;
                            if (c722602lB != null) {
                                z = c722602lB.LJIIL;
                            } else {
                                z = false;
                            }
                            jSONObject11.put("enable_simplify_set_select", z);
                        }
                        JSONObject jSONObject12 = c720902ku2.LIZIZ;
                        if (jSONObject12 != null) {
                            jSONObject12.put("enable_rule_black_list", C721202kx.LJIJI);
                        }
                        JSONObject jSONObject13 = c720902ku2.LIZIZ;
                        if (jSONObject13 != null) {
                            jSONObject13.put("use_fff", c722102l6.LIZ);
                        }
                        JSONObject jSONObject14 = c720902ku2.LIZIZ;
                        if (jSONObject14 != null) {
                            jSONObject14.put("use_rule_fff", c722102l6.LIZIZ);
                        }
                        JSONObject jSONObject15 = c720902ku2.LIZIZ;
                        if (jSONObject15 != null) {
                            jSONObject15.put("use_hardcode", c722102l6.LJIIJJI);
                        }
                        JSONObject jSONObject16 = c720902ku2.LIZIZ;
                        if (jSONObject16 != null) {
                            jSONObject16.put("enable_hardcode", C721202kx.LJIJJ);
                        }
                        JSONObject jSONObject17 = c720902ku2.LIZIZ;
                        if (jSONObject17 != null) {
                            jSONObject17.put("hardcode_type", C721202kx.LJJ);
                        }
                        JSONObject jSONObject18 = c720902ku2.LIZIZ;
                        if (jSONObject18 != null) {
                            jSONObject18.put("sub_signature", c722102l6.LIZJ);
                        }
                        String str4 = C721202kx.LJIILJJIL;
                        if (str4 != null && str4.length() != 0 && (jSONObject = c720902ku2.LIZIZ) != null) {
                            jSONObject.put("ab_tag", C721202kx.LJIILJJIL);
                        }
                        JSONObject jSONObject19 = c720902ku2.LIZIZ;
                        if (jSONObject19 != null) {
                            jSONObject19.put("strategy_select_from_cache", c722102l6.LJI.LIZIZ);
                        }
                        JSONObject jSONObject20 = c720902ku2.LIZIZ;
                        if (jSONObject20 != null) {
                            jSONObject20.put("strategy_select_from_trie", c722102l6.LJI.LJII);
                        }
                        JSONObject jSONObject21 = new JSONObject();
                        c720902ku2.LIZLLL = jSONObject21;
                        jSONObject21.put("cost", j);
                        JSONObject jSONObject22 = c720902ku2.LIZLLL;
                        if (jSONObject22 != null) {
                            jSONObject22.put("net_cost", j - c722102l6.LJI.LIZ);
                        }
                        JSONObject jSONObject23 = c720902ku2.LIZLLL;
                        if (jSONObject23 != null) {
                            jSONObject23.put("scene_select_cost", c722102l6.LJI.LIZJ / 1000);
                        }
                        JSONObject jSONObject24 = c720902ku2.LIZLLL;
                        if (jSONObject24 != null) {
                            jSONObject24.put("strategy_select_cost", c722102l6.LJI.LIZLLL / 1000);
                        }
                        JSONObject jSONObject25 = c720902ku2.LIZLLL;
                        if (jSONObject25 != null) {
                            jSONObject25.put("rule_build_cost", c722102l6.LJI.LJ / 1000);
                        }
                        JSONObject jSONObject26 = c720902ku2.LIZLLL;
                        if (jSONObject26 != null) {
                            jSONObject26.put("rule_exec_cost", c722102l6.LJI.LJFF / 1000);
                        }
                        JSONObject jSONObject27 = c720902ku2.LIZLLL;
                        if (jSONObject27 != null) {
                            jSONObject27.put("key", GsonProtectorUtils.toJson(gson, c722102l6.LJFF));
                        }
                        JSONObject jSONObject28 = c720902ku2.LIZLLL;
                        if (jSONObject28 != null) {
                            jSONObject28.put("rule_black_list_cost", c722102l6.LJI.LJI / 1000);
                        }
                        c720902ku2.LIZJ = new JSONObject(linkedHashMap);
                        return Unit.INSTANCE;
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.EventCenter", "le", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
