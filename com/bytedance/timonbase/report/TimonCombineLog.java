package com.bytedance.timonbase.report;

import X.InterfaceC1243630iMI;
import Y.AComparatorS80S0000000_27;
import android.os.Handler;
import com.amap.api.col.s.cj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.report.TimonCombineLog;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TimonCombineLog {
    public static double LJFF;
    public static volatile boolean LJI;
    public static PthreadTimer LJIIJJI;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(302));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(303));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(304));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(305));
    public static String LJ = "";
    public static volatile boolean LJII = true;
    public static final List<String> LJIIIIZZ = new ArrayList();
    public static int LJIIIZ = 6;
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(306));

    public static Map LIZIZ() {
        return (Map) LIZ.getValue();
    }

    public static List LIZJ() {
        return (List) LIZIZ.getValue();
    }

    public static Handler LIZLLL() {
        return (Handler) LJIIJ.getValue();
    }

    public static void LJ() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(362));
    }

    public static void LJI(final String str) {
        if (LJI) {
            boolean z = ScenesDetector.LIZ;
            if (ScenesDetector.LJI()) {
                LIZLLL().post(new Runnable() { // from class: X.0iMG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        Lazy lazy = TimonCombineLog.LIZ;
                        String str2 = str;
                        JSONObject jSONObject = new JSONObject();
                        for (String str3 : TimonCombineLog.LIZIZ().keySet()) {
                            Lazy lazy2 = TimonCombineLog.LIZ;
                            if (TimonCombineLog.LIZIZ().get(str3) != null) {
                                jSONObject.putOpt(str3, TimonCombineLog.LIZIZ().get(str3));
                            }
                        }
                        List<C1243620iMH> listLIZJ = TimonCombineLog.LIZJ();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                        for (C1243620iMH c1243620iMH : listLIZJ) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.putOpt("ts", Long.valueOf(c1243620iMH.LIZ));
                            jSONObject2.putOpt(cj.k, c1243620iMH.LIZIZ);
                            jSONObject2.putOpt("v", c1243620iMH.LIZJ);
                            arrayList.add(jSONObject2);
                        }
                        List list = (List) TimonCombineLog.LIZJ.getValue();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((C1243580iMD) it.next()).LJII());
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("report_type", str2);
                        jSONObject3.put("app_info", jSONObject);
                        jSONObject3.put("context_info", new JSONArray((Collection) arrayList));
                        jSONObject3.put("data_info", new JSONArray((Collection) arrayList2));
                        Lazy lazy3 = TimonCombineLog.LIZ;
                        Lazy lazy4 = TimonCombineLog.LIZJ;
                        if (!((List) lazy4.getValue()).isEmpty()) {
                            C1243490iM4.LIZ().log("timon_log_v2", jSONObject3);
                            ((List) lazy4.getValue()).clear();
                            TimonCombineLog.LJFF = 0.0d;
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        ArrayList arrayList3 = new ArrayList();
                        for (C1243620iMH c1243620iMH2 : CollectionsKt___CollectionsKt.sortedWith(TimonCombineLog.LIZJ(), new AComparatorS80S0000000_27(15))) {
                            if (!linkedHashSet.contains(c1243620iMH2.LIZIZ)) {
                                linkedHashSet.add(c1243620iMH2.LIZIZ);
                                arrayList3.add(c1243620iMH2);
                            }
                        }
                        TimonCombineLog.LIZJ().clear();
                        TimonCombineLog.LIZJ().addAll(arrayList3);
                    }
                });
            }
        }
    }

    public static void LIZ(final String str, final String str2) {
        if (!LJII) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZLLL().post(new Runnable() { // from class: X.0iME
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = TimonCombineLog.LIZ;
                TimonCombineLog.LIZJ().add(new C1243620iMH(jCurrentTimeMillis, str, str2));
            }
        });
    }

    public static void LJFF(final String str, final InterfaceC1243630iMI interfaceC1243630iMI, Map map, boolean z, int i, String str2, Long l, int i2) {
        final long jCurrentTimeMillis;
        String string;
        final int i3 = i;
        final boolean z2 = z;
        final String str3 = str2;
        final Map map2 = map;
        Long l2 = null;
        if ((i2 & 4) != 0) {
            map2 = null;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        final String str4 = null;
        if ((i2 & 32) != 0) {
            i3 = 0;
        }
        if ((i2 & 64) != 0) {
            str3 = "";
        }
        if ((i2 & 128) == 0) {
            l2 = l;
        }
        if (LJII && interfaceC1243630iMI != null) {
            if (l2 != null) {
                jCurrentTimeMillis = l2.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            final JSONObject jSONObject = new JSONObject();
            if (Intrinsics.areEqual(TMEnv.LJI, "local_test")) {
                for (Map.Entry<String, Object> entry : TMDataCollector.INSTANCE.getExtraParamsBuilder().invoke().entrySet()) {
                    if (entry.getValue() instanceof Boolean) {
                        Object value = entry.getValue();
                        if (value != null) {
                            if (((Boolean) value).booleanValue()) {
                                string = ProfileManager.VERSION;
                            } else {
                                string = "0";
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    } else {
                        string = entry.getValue().toString();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rule_engine_param_");
                    sb.append(entry.getKey());
                    jSONObject.putOpt(StringBuilderCache.release(sb), string);
                }
            }
            LIZLLL().post(new Runnable() { // from class: X.0iMC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Pair<Integer, String> pair;
                    Lazy lazy = TimonCombineLog.LIZ;
                    if (((ArrayList) TimonCombineLog.LJIIIIZZ).contains(str)) {
                        return;
                    }
                    if (z2) {
                        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
                        String str5 = str4;
                        if (str5 == null) {
                            str5 = str;
                        }
                        pair = tMDataCollector.doSimpling("app_log", str5, null, map2);
                        if (pair == null) {
                            return;
                        }
                    } else {
                        pair = new Pair<>(Integer.valueOf(i3), str3);
                    }
                    JSONObject jSONObject2 = jSONObject;
                    jSONObject2.putOpt("extra_timon_sample_rate", String.valueOf(pair.getFirst().intValue()));
                    jSONObject2.putOpt("sample_rate_strategy", pair.getSecond());
                    try {
                        C1243580iMD c1243580iMD = new C1243580iMD(0L, "", null, null, null, false);
                        c1243580iMD.LJI(jCurrentTimeMillis);
                        c1243580iMD.LIZLLL(str);
                        if (interfaceC1243630iMI.LIZJ()) {
                            String strLIZIZ = interfaceC1243630iMI.LIZIZ();
                            Map map3 = (Map) TimonCombineLog.LIZLLL.getValue();
                            String str6 = str;
                            Object linkedHashSet = map3.get(str6);
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet();
                                map3.put(str6, linkedHashSet);
                            }
                            Set set = (Set) linkedHashSet;
                            if (set.contains(strLIZIZ)) {
                                interfaceC1243630iMI.LIZLLL();
                                c1243580iMD.LIZJ(strLIZIZ);
                                c1243580iMD.LIZIZ(true);
                            } else {
                                set.add(strLIZIZ);
                                interfaceC1243630iMI.LIZLLL();
                                c1243580iMD.LIZJ(strLIZIZ);
                                c1243580iMD.LIZIZ(false);
                                c1243580iMD.LJ(interfaceC1243630iMI.LIZ());
                                c1243580iMD.LJFF(jSONObject);
                            }
                        } else {
                            c1243580iMD.LJ(interfaceC1243630iMI.LIZ());
                            c1243580iMD.LJFF(jSONObject);
                        }
                        ((List) TimonCombineLog.LIZJ.getValue()).add(c1243580iMD);
                        System.nanoTime();
                        double dLIZ = TimonCombineLog.LJFF + (C02SA.LIZ(c1243580iMD.LJII()) / 1024.0d);
                        TimonCombineLog.LJFF = dLIZ;
                        if (dLIZ > TimonCombineLog.LJIIIZ) {
                            TimonCombineLog.LJI("oversize");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.timonbase.rep1.TimonCombineLog$reportAppLogV2$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        TMDataCollector.INSTANCE.reportException("TimonCombineLog", th, "reportAppLogV2上报过程发生异常", MapsKt__MapsKt.emptyMap(), false);
                    }
                }
            });
        }
    }
}
