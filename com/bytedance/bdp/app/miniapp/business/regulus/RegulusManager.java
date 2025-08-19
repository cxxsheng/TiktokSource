package com.bytedance.bdp.app.miniapp.business.regulus;

import X.C477680IhX;
import X.C477710Iha;
import X.C477740Ihd;
import X.C477780Ihh;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.util.ChannelUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS40S0300100_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS80S0200100_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RegulusManager {
    public static final C477680IhX LIZ = new C477680IhX();
    public static volatile AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final ConcurrentHashMap<String, C477710Iha> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AtomicInteger> LIZLLL = new ConcurrentHashMap<>();
    public static volatile String LJ = "";
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(58));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(60));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(61));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(59));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(62));
    public static boolean LJIIJ;

    public enum Timing {
        LCP("onLCP"),
        PAGE_EXIT("onPageExit"),
        MP_EXIT("onMpExit");

        public static final C477780Ihh Companion = new Object() { // from class: X.0Ihh
        };
        public final String time;

        public final String getTime() {
            return this.time;
        }

        Timing(String str) {
            this.time = str;
        }
    }

    public static C477740Ihd LIZIZ() {
        return (C477740Ihd) LJI.getValue();
    }

    static {
        boolean z = false;
        if ((DebugUtil.debug() || ChannelUtil.isLocalTest()) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_debug_config", 1).getBoolean("enable", false)) {
            z = true;
        }
        LJIIJ = z;
    }

    public static void LIZLLL(final BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (LIZIZ().LIZ && LIZIZ.get() <= 0) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnOWN();
            chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager$init$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) throws JSONException {
                    JSONObject jSONObjectOptJSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    Flow map = flow;
                    Intrinsics.checkNotNullParameter(map, "$this$map");
                    BdpLogger.i("RegulusManager", "regulus init start");
                    JSONObject jSONObjectLJ = MiniAppCloudSync.LJ("regulus");
                    C477680IhX c477680IhX = RegulusManager.LIZ;
                    c477680IhX.LIZ.clear();
                    if (jSONObjectLJ != null) {
                        Iterator<String> itKeys = jSONObjectLJ.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "rulesJson.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectLJ.optJSONObject(key);
                            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("config")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("src")) != null && jSONArrayOptJSONArray.length() != 0) {
                                JsonUtils.Companion companion = JsonUtils.Companion;
                                ArrayList<String> arrayListJsonArray2List = companion.jsonArray2List(jSONArrayOptJSONArray, true);
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("load_time");
                                if (jSONArrayOptJSONArray2 != null) {
                                    ArrayList<String> arrayListJsonArray2List2 = companion.jsonArray2List(jSONArrayOptJSONArray2, true);
                                    String strOptString = jSONObjectOptJSONObject.optString("id");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "item.optString(PARAM_ID)");
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("version");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "item.optString(PARAM_VERSION)");
                                    String strOptString3 = jSONObjectOptJSONObject.optString("md5");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "item.optString(PARAM_MD5)");
                                    C477710Iha c477710Iha = new C477710Iha(strOptString, key, strOptString2, arrayListJsonArray2List, arrayListJsonArray2List2, strOptString3);
                                    Iterator<String> it = arrayListJsonArray2List2.iterator();
                                    while (it.hasNext()) {
                                        String next = it.next();
                                        c477680IhX.LIZ.putIfAbsent(next, new HashMap<>());
                                        HashMap<String, C477710Iha> map2 = c477680IhX.LIZ.get(next);
                                        if (map2 != null) {
                                            map2.put(c477710Iha.LIZ, c477710Iha);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Map<String, ?> all = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_preview_rules", 1).getAll();
                    Intrinsics.checkNotNullExpressionValue(all, "getRepo(KEVA_REPO, MODE_MULTI_PROCESS).all");
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String id = entry.getKey();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                        JSONObject jSONObject = new JSONObject((String) value);
                        Intrinsics.checkNotNullExpressionValue(id, "id");
                        String strOptString4 = jSONObject.optString("name");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "ruleJson.optString(PARAM_NAME)");
                        String strOptString5 = jSONObject.optString("version");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "ruleJson.optString(PARAM_VERSION)");
                        JsonUtils.Companion companion2 = JsonUtils.Companion;
                        ArrayList<String> arrayListJsonArray2List3 = companion2.jsonArray2List(jSONObject.optJSONArray("src"), true);
                        String strOptString6 = jSONObject.optString("md5");
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "ruleJson.optString(PARAM_MD5)");
                        c477680IhX.LIZ(new C477710Iha(id, strOptString4, strOptString5, arrayListJsonArray2List3, companion2.jsonArray2List(jSONObject.optJSONArray("load_time"), true), strOptString6), false);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("regulus mapping init success: cloud: ");
                    sb.append(c477680IhX.LIZ);
                    sb.append("; preview: ");
                    sb.append(c477680IhX.LIZIZ);
                    BdpLogger.i("RegulusMapping", StringBuilderCache.release(sb));
                    C477680IhX c477680IhX2 = RegulusManager.LIZ;
                    if (c477680IhX2.LIZ.isEmpty() && c477680IhX2.LIZIZ.isEmpty()) {
                        BdpLogger.i("RegulusManager", "regulus mapping is empty");
                        RegulusManager.LIZIZ.set(2);
                    } else {
                        RegulusManager.LJ(appContext, true);
                        final HashSet hashSet = new HashSet();
                        c477680IhX2.LIZ.forEach(new BiConsumer() { // from class: X.0IhV
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj2, Object obj3) {
                                HashMap rules = (HashMap) obj3;
                                Intrinsics.checkNotNullParameter(obj2, "<anonymous parameter 0>");
                                Intrinsics.checkNotNullParameter(rules, "rules");
                                hashSet.addAll(rules.keySet());
                            }
                        });
                        File[] fileArrListFiles = ((File) RegulusManager.LJIIIIZZ.getValue()).listFiles();
                        if (fileArrListFiles != null) {
                            for (File file : fileArrListFiles) {
                                String name = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "it.name");
                                if (!StringsKt__StringsJVMKt.endsWith$default(name, "preview.js", false, 2, null)) {
                                    String name2 = file.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                                    if (!hashSet.contains(StringsKt__StringsKt.substringBefore$default(name2, "_", (String) null, 2, (Object) null))) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                }
                            }
                        }
                        File[] fileArrListFiles2 = ((File) RegulusManager.LJIIIZ.getValue()).listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file2 : fileArrListFiles2) {
                                IOUtils.delete(file2);
                            }
                        }
                        RegulusManager.LIZLLL.clear();
                    }
                    return Unit.INSTANCE;
                }
            }).start();
        }
    }

    public static File LIZJ(C477710Iha c477710Iha) {
        File[] fileArrListFiles = ((File) LJIIIIZZ.getValue()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c477710Iha.LIZ);
                sb.append("_preview");
                if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb), false, 2, null)) {
                    String name2 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                    if (!StringsKt__StringsJVMKt.startsWith$default(name2, c477710Iha.LIZ(), false, 2, null)) {
                    }
                }
                return file;
            }
        }
        return null;
    }

    public static void LJ(BdpAppContext appContext, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!LIZIZ().LIZ) {
            return;
        }
        int i = LIZIZ.get();
        if (!z ? i == 1 : i != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppStrategyInit allowExecute: ");
        sb.append(z2);
        BdpLogger.i("RegulusManager", StringBuilderCache.release(sb));
        if (!z2) {
            return;
        }
        JsWorker jsWorkerTakeJsWorker = JsRuntimeCache.takeJsWorker("", null);
        jsWorkerTakeJsWorker.workerReady().join(new ALambdaS587S0200000_11(jsWorkerTakeJsWorker, appContext, 31)).certain((RegulusManager$onAppStrategyInit$2) new Function3<Flow, Throwable, Throwable, Unit>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager$onAppStrategyInit$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th, Throwable th2) {
                Flow certain = flow;
                Throwable th3 = th;
                Throwable th4 = th2;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                final List<String> list = RegulusManager.LIZIZ().LIZIZ;
                if (list != null) {
                    RegulusManager.LIZJ.forEach(new BiConsumer() { // from class: X.0Ihc
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object id, Object obj) {
                            Intrinsics.checkNotNullParameter(id, "id");
                            Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 1>");
                            if (!list.contains(id)) {
                                RegulusManager.LIZJ.remove(id);
                            }
                        }
                    });
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAppStrategyInit: ");
                sb2.append(th3);
                sb2.append(", ");
                sb2.append(th4);
                BdpLogger.i("RegulusManager", StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        }).start();
    }

    public static void LJI(String str, final Timing timing, JSONObject jSONObject) {
        LJ = str;
        JsWorker jsWorkerTakeJsWorker = JsRuntimeCache.takeJsWorker("", null);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.asList(new Function2<Flow, Object, List<? extends C477710Iha>>() { // from class: com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager$triggerTime$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends C477710Iha> invoke(Flow flow, Object obj) {
                Flow asList = flow;
                Intrinsics.checkNotNullParameter(asList, "$this$asList");
                final C477680IhX c477680IhX = RegulusManager.LIZ;
                final String loadTime = timing.getTime();
                c477680IhX.getClass();
                Intrinsics.checkNotNullParameter(loadTime, "loadTime");
                final ArrayList arrayList = new ArrayList();
                HashMap<String, C477710Iha> map = c477680IhX.LIZIZ.get(loadTime);
                if (map != null) {
                    map.forEach(new BiConsumer() { // from class: X.0Ihb
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object id, Object rule) {
                            Intrinsics.checkNotNullParameter(id, "id");
                            Intrinsics.checkNotNullParameter(rule, "rule");
                            arrayList.add(rule);
                        }
                    });
                }
                HashMap<String, C477710Iha> map2 = c477680IhX.LIZ.get(loadTime);
                if (map2 != null) {
                    map2.forEach(new BiConsumer() { // from class: X.0IhZ
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object id, Object rule) {
                            Intrinsics.checkNotNullParameter(id, "id");
                            Intrinsics.checkNotNullParameter(rule, "rule");
                            HashMap<String, C477710Iha> map3 = c477680IhX.LIZIZ.get(loadTime);
                            if (map3 != null && map3.containsKey(id)) {
                                return;
                            }
                            arrayList.add(rule);
                        }
                    });
                }
                return arrayList;
            }
        }).eachJoin(new ALambdaS587S0200000_11(timing, jsWorkerTakeJsWorker, 32)).join(new ALambdaS331S0300000_11(jsWorkerTakeJsWorker, timing, jSONObject, 6)).certain(new ALambdaS998S0100000_11(timing, 6)).start();
    }

    public static Chain LIZ(Timing timing, C477710Iha c477710Iha, JsWorker jsWorker) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureRuleReady for ");
        sb.append(c477710Iha.LIZ());
        BdpLogger.i("RegulusManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Chain<Object> chainCreate = Chain.Companion.create();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ensureRuleReady: ");
        sb2.append(c477710Iha.LIZ());
        chainCreate.trace(StringBuilderCache.release(sb2));
        chainCreate.lock(c477710Iha.LIZ);
        Chain chainJoin = chainCreate.map(new ALambdaS587S0200000_11(c477710Iha, timing, 30)).join(new ALambdaS40S0300100_11(jsWorker, timing, c477710Iha, jCurrentTimeMillis, 0));
        chainJoin.unlock(c477710Iha.LIZ);
        return chainJoin.certain(new ALambdaS80S0200100_11(timing, c477710Iha, jCurrentTimeMillis, 0));
    }

    public static void LJFF(Timing timing, C477710Iha c477710Iha, boolean z, String str, long j) {
        AtomicInteger atomicIntegerPutIfAbsent;
        if (!z) {
            ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = LIZLLL;
            String str2 = c477710Iha.LIZ;
            AtomicInteger atomicInteger = concurrentHashMap.get(str2);
            if (atomicInteger == null && (atomicIntegerPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (atomicInteger = new AtomicInteger(0)))) != null) {
                atomicInteger = atomicIntegerPutIfAbsent;
            }
            atomicInteger.incrementAndGet();
        }
        if (timing == null) {
            return;
        }
        Event.Builder builder = Event.builder("mp_regulus_metric", null, null, null);
        builder.kv("mp_id", LJ);
        builder.kv("stage", TrackLoadSettingsAtom.TYPE);
        builder.kv("rule_id", c477710Iha.LIZ);
        builder.kv("rule_version", c477710Iha.LIZJ);
        builder.kv("timing", timing.getTime());
        builder.kv("duration", Long.valueOf(System.currentTimeMillis() - j));
        builder.kv("success", Boolean.valueOf(z));
        builder.kv("error", str);
        builder.flush();
    }
}
