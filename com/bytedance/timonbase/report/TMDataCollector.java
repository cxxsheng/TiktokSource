package com.bytedance.timonbase.report;

import X.C1243490iM4;
import X.C1243670iMM;
import X.C1243680iMN;
import X.C1243690iMO;
import X.C1243700iMP;
import X.C1243720iMR;
import X.C471530IUi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.foundation.interfaces.IEventMonitor;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS2S4100000_20;
import kotlin.jvm.internal.ALambdaS360S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TMDataCollector {
    public static Map<String, String> customParams;
    public static final Map<String, JsonObject> internalDefaultSampleRate;
    public static final TMDataCollector INSTANCE = new TMDataCollector();
    public static int APP_LOG_CACHE_SIZE = 100;
    public static Function0<? extends Map<String, Object>> extraParamsBuilder = AFLambdaS307S0000000_11.get$arr$(299);
    public static final Lazy isMainProcess$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(300));
    public static final ConcurrentLinkedQueue<Function0<Unit>> appLogCache = new ConcurrentLinkedQueue<>();
    public static boolean shouldReport = true;

    public final boolean isMainProcess() {
        return ((Boolean) isMainProcess$delegate.getValue()).booleanValue();
    }

    public final int getAPP_LOG_CACHE_SIZE() {
        return APP_LOG_CACHE_SIZE;
    }

    public final Map<String, String> getCustomParams() {
        return customParams;
    }

    public final Function0<Map<String, Object>> getExtraParamsBuilder() {
        return extraParamsBuilder;
    }

    static {
        Pair[] pairArr = new Pair[11];
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("is_agreed_privacy");
        jsonArray.add("is_basic_mode");
        jsonArray.add("is_teen_mode");
        jsonObject.add("tags", jsonArray);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("default", (Number) 1000);
        jsonObject2.addProperty("is_agreed_privacy=false", (Number) 1);
        jsonObject2.addProperty("is_basic_mode=true", (Number) 1);
        jsonObject2.addProperty("is_teen_mode=true", (Number) 1);
        jsonObject.add("sample_rate", jsonObject2);
        pairArr[0] = TuplesKt.to("timon_init", jsonObject);
        JsonObject jsonObject3 = new JsonObject();
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty("default", (Number) 1000);
        jsonObject3.add("sample_rate", jsonObject4);
        pairArr[1] = TuplesKt.to("timon_service_init", jsonObject3);
        JsonObject jsonObject5 = new JsonObject();
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.addProperty("default", (Number) 1);
        jsonObject5.add("sample_rate", jsonObject6);
        pairArr[2] = TuplesKt.to("timon_action_log", jsonObject5);
        JsonObject jsonObject7 = new JsonObject();
        JsonObject jsonObject8 = new JsonObject();
        jsonObject8.addProperty("default", (Number) 1);
        jsonObject7.add("sample_rate", jsonObject8);
        pairArr[3] = TuplesKt.to("timon_permission_dialog", jsonObject7);
        JsonObject jsonObject9 = new JsonObject();
        JsonObject jsonObject10 = new JsonObject();
        jsonObject10.addProperty("default", (Number) 1);
        jsonObject9.add("sample_rate", jsonObject10);
        pairArr[4] = TuplesKt.to("timon_permission_manager", jsonObject9);
        JsonObject jsonObject11 = new JsonObject();
        JsonObject jsonObject12 = new JsonObject();
        jsonObject12.addProperty("default", (Number) 1);
        jsonObject11.add("sample_rate", jsonObject12);
        pairArr[5] = TuplesKt.to("timon_dye_mark", jsonObject11);
        JsonObject jsonObject13 = new JsonObject();
        JsonObject jsonObject14 = new JsonObject();
        jsonObject14.addProperty("default", (Number) 1);
        jsonObject13.add("sample_rate", jsonObject14);
        pairArr[6] = TuplesKt.to("timon_effective_read_pasteboard_feedback", jsonObject13);
        JsonObject jsonObject15 = new JsonObject();
        JsonObject jsonObject16 = new JsonObject();
        jsonObject16.addProperty("default", (Number) 1);
        jsonObject15.add("sample_rate", jsonObject16);
        pairArr[7] = TuplesKt.to("timon_read_pasteboard_event", jsonObject15);
        JsonObject jsonObject17 = new JsonObject();
        JsonObject jsonObject18 = new JsonObject();
        jsonObject18.addProperty("default", (Number) 1);
        jsonObject17.add("sample_rate", jsonObject18);
        pairArr[8] = TuplesKt.to("timon_calendar_event", jsonObject17);
        JsonObject jsonObject19 = new JsonObject();
        JsonObject jsonObject20 = new JsonObject();
        boolean z = TMEnv.LIZ;
        if (TMEnv.LIZ) {
            jsonObject20.addProperty("default", (Number) 1);
        } else {
            jsonObject20.addProperty("default", (Number) 100);
        }
        jsonObject19.add("sample_rate", jsonObject20);
        pairArr[9] = TuplesKt.to("timon_process_killer", jsonObject19);
        JsonObject jsonObject21 = new JsonObject();
        JsonObject jsonObject22 = new JsonObject();
        if (TMEnv.LIZ) {
            jsonObject22.addProperty("default", (Number) 1);
        } else {
            jsonObject22.addProperty("default", (Number) 10);
        }
        jsonObject21.add("sample_rate", jsonObject22);
        pairArr[10] = TuplesKt.to("timon_process_report", jsonObject21);
        internalDefaultSampleRate = MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static final /* synthetic */ ConcurrentLinkedQueue access$getAppLogCache$p(TMDataCollector tMDataCollector) {
        return appLogCache;
    }

    public final void setAPP_LOG_CACHE_SIZE(int i) {
        APP_LOG_CACHE_SIZE = i;
    }

    public final void setCustomParams(Map<String, String> map) {
        customParams = map;
    }

    public final void setExtraParamsBuilder(Function0<? extends Map<String, Object>> function0) {
        extraParamsBuilder = function0;
    }

    public final synchronized void addDefaultSampleRate(String str, JsonObject jsonObject) {
        internalDefaultSampleRate.put(str, jsonObject);
    }

    public final void addDefaultSampleRate(String str, Function0<JsonObject> function0) {
        addDefaultSampleRate(str, function0.invoke());
    }

    public final Triple<Boolean, Integer, String> getSampleResult$timonbase_release(JSONObject jSONObject, JsonObject jsonObject) {
        Integer numValueOf;
        int iIntValue;
        C471530IUi c471530IUiSelectRateKeyAndItemRateByPriorityV2;
        JsonElement jsonElement;
        JsonObject asJsonObject = jsonObject.getAsJsonObject("sample_rate");
        String str = "default";
        if (asJsonObject != null && (jsonElement = asJsonObject.get("default")) != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        } else {
            numValueOf = null;
        }
        if (jsonObject.has("tags")) {
            if (!C1243680iMN.LIZ) {
                c471530IUiSelectRateKeyAndItemRateByPriorityV2 = selectRateKeyAndItemRateByPriority(jSONObject, (C1243670iMM) GsonProtectorUtils.fromJson(TMInjection.LIZ(), (JsonElement) jsonObject, C1243670iMM.class));
            } else {
                c471530IUiSelectRateKeyAndItemRateByPriorityV2 = selectRateKeyAndItemRateByPriorityV2(jSONObject, jsonObject);
            }
            str = c471530IUiSelectRateKeyAndItemRateByPriorityV2.LIZ;
            iIntValue = Math.max(Integer.MIN_VALUE, c471530IUiSelectRateKeyAndItemRateByPriorityV2.LIZIZ);
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        boolean z = false;
        if (iIntValue == Integer.MIN_VALUE) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                return new Triple<>(Boolean.FALSE, 0, str);
            }
        }
        if (iIntValue == 0) {
            return new Triple<>(Boolean.FALSE, 0, str);
        }
        if (Random.Default.nextDouble(0.0d, iIntValue) <= 1.0d) {
            z = true;
        }
        return new Triple<>(Boolean.valueOf(z), Integer.valueOf(iIntValue), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C471530IUi selectRateKeyAndItemRateByPriority(JSONObject jSONObject, C1243670iMM c1243670iMM) {
        List<String> listEmptyList;
        int iIntValue;
        int iIntValue2;
        Map<String, Integer> mapLIZIZ;
        Integer num;
        Object objOpt;
        if (c1243670iMM == null || (listEmptyList = c1243670iMM.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            String str = (String) obj;
            if (jSONObject != null && jSONObject.has(str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('=');
            if (jSONObject != null) {
                objOpt = jSONObject.opt(str2);
            } else {
                objOpt = null;
            }
            sb.append(objOpt);
            arrayList2.add(StringBuilderCache.release(sb));
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        if (listEmptyList.size() > 1) {
            StringBuilder sb2 = new StringBuilder();
            CollectionsKt.joinTo$default(mutableList, sb2, "&", null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(26), 60, null);
            String string = sb2.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "conditions.joinTo(String…), \"&\") { it }.toString()");
            mutableList.add(string);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (c1243670iMM != null && (mapLIZIZ = c1243670iMM.LIZIZ()) != null && (num = mapLIZIZ.get("default")) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        intRef.element = iIntValue;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "default";
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = 0;
        ALambdaS360S0300000_4 aLambdaS360S0300000_4 = new ALambdaS360S0300000_4(objectRef, intRef, intRef2, 0);
        if (c1243670iMM != null) {
            for (String str3 : mutableList) {
                Integer num2 = c1243670iMM.LIZ().get(str3);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = c1243670iMM.LIZIZ().get(str3);
                if (num3 != null) {
                    int i = intRef2.element;
                    if (iIntValue2 > i) {
                        aLambdaS360S0300000_4.invoke$0(str3, num3.intValue(), iIntValue2);
                    } else if (iIntValue2 == i) {
                        if (Intrinsics.areEqual(objectRef.element, "default")) {
                            aLambdaS360S0300000_4.invoke$0(str3, num3.intValue(), iIntValue2);
                        } else {
                            if (num3.intValue() != 0) {
                                int iIntValue3 = num3.intValue();
                                int i2 = intRef.element;
                                if (iIntValue3 <= i2 || i2 == 0) {
                                }
                            }
                            aLambdaS360S0300000_4.invoke$0(str3, num3.intValue(), iIntValue2);
                        }
                    }
                }
            }
        }
        return new C471530IUi((String) objectRef.element, intRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C471530IUi selectRateKeyAndItemRateByPriorityV2(JSONObject jSONObject, JsonObject jsonObject) {
        JsonArray jsonArray;
        JsonObject asJsonObject;
        int asInt;
        int asInt2;
        JsonElement jsonElement;
        Integer numValueOf;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        if (jsonObject == null || (jsonArray = jsonObject.getAsJsonArray("tags")) == null) {
            jsonArray = new JsonArray(0);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement it2 = it.next();
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            arrayList.add(it2.getAsString());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            String str = (String) next;
            if (jSONObject != null && jSONObject.has(str)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (true) {
            asJsonObject = null;
            Object objOpt = null;
            if (!it4.hasNext()) {
                break;
            }
            String str2 = (String) it4.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('=');
            if (jSONObject != null) {
                objOpt = jSONObject.opt(str2);
            }
            sb.append(objOpt);
            arrayList3.add(StringBuilderCache.release(sb));
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        if (jsonArray.size() > 1) {
            StringBuilder sb2 = new StringBuilder();
            CollectionsKt.joinTo$default(mutableList, sb2, "&", null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(27), 60, null);
            String string = sb2.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "conditions.joinTo(String…), \"&\") { it }.toString()");
            mutableList.add(string);
        }
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("sample_rate");
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (asJsonObject != null && (jsonElement3 = asJsonObject.get("default")) != null) {
            asInt = jsonElement3.getAsInt();
        } else {
            asInt = 0;
        }
        intRef.element = asInt;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "default";
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = 0;
        ALambdaS360S0300000_4 aLambdaS360S0300000_4 = new ALambdaS360S0300000_4(objectRef, intRef, intRef2, 1);
        if (jsonObject != null) {
            JsonObject asJsonObject2 = jsonObject.getAsJsonObject("priority");
            for (String str3 : mutableList) {
                if (asJsonObject2 != null && (jsonElement2 = asJsonObject2.get(str3)) != null) {
                    asInt2 = jsonElement2.getAsInt();
                } else {
                    asInt2 = 0;
                }
                if (asJsonObject != null && (jsonElement = asJsonObject.get(str3)) != null && (numValueOf = Integer.valueOf(jsonElement.getAsInt())) != null) {
                    int i = intRef2.element;
                    if (asInt2 > i) {
                        aLambdaS360S0300000_4.invoke$1(str3, numValueOf.intValue(), asInt2);
                    } else if (asInt2 == i) {
                        if (Intrinsics.areEqual(objectRef.element, "default")) {
                            aLambdaS360S0300000_4.invoke$1(str3, numValueOf.intValue(), asInt2);
                        } else {
                            if (numValueOf.intValue() != 0) {
                                int iIntValue = numValueOf.intValue();
                                int i2 = intRef.element;
                                if (iIntValue <= i2 || i2 == 0) {
                                }
                            }
                            aLambdaS360S0300000_4.invoke$1(str3, numValueOf.intValue(), asInt2);
                        }
                    }
                }
            }
        }
        return new C471530IUi((String) objectRef.element, intRef.element);
    }

    public final void reportMonitorStatus(String str, int i, boolean z) {
        reportMonitorEvent(str, null, null, null, i, z);
    }

    private final Map<String, String> getExtraParams(int i, String str, boolean z) {
        Object obj;
        String string;
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("extra_timon_sample_rate", String.valueOf(i));
        pairArr[1] = TuplesKt.to("sample_rate_strategy", str);
        pairArr[2] = TuplesKt.to("extra_timon_version", "4.0.28");
        pairArr[3] = TuplesKt.to("extra_host_version_name", TMEnv.LJII);
        pairArr[4] = TuplesKt.to("extra_host_version_code", String.valueOf(TMEnv.LJIIIIZZ));
        pairArr[5] = TuplesKt.to("extra_host_update_version_code", String.valueOf(TMEnv.LJIIIZ));
        if (!isMainProcess()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[6] = TuplesKt.to("extra_main_process", obj);
        pairArr[7] = TuplesKt.to("extra_host_app_id", String.valueOf(TMEnv.LJFF));
        pairArr[8] = TuplesKt.to("extra_timon_timestamp", String.valueOf(System.currentTimeMillis()));
        pairArr[9] = TuplesKt.to("extra_mark", TMEnv.LJJI);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<String, String> map = customParams;
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        if (z) {
            Map<String, Object> mapInvoke = extraParamsBuilder.invoke();
            String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), mapInvoke);
            Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(envParams)");
            mapMutableMapOf.put("rule_engine_params", json);
            for (Map.Entry<String, Object> entry : mapInvoke.entrySet()) {
                if (entry.getValue() instanceof Boolean) {
                    Object value = entry.getValue();
                    if (value != null) {
                        if (!((Boolean) value).booleanValue()) {
                            string = "0";
                        } else {
                            string = ProfileManager.VERSION;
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
                mapMutableMapOf.put(StringBuilderCache.release(sb), string);
            }
        }
        return mapMutableMapOf;
    }

    public final boolean reportAppLog(String str, JSONObject jSONObject, boolean z, Map<String, String> map) {
        return reportAppLog(str, jSONObject, z, map, true, 0, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041 A[PHI: r1
      0x0041: PHI (r1v2 com.google.gson.JsonObject) = (r1v1 com.google.gson.JsonObject), (r1v7 com.google.gson.JsonObject) binds: [B:8:0x0015, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.String> doSimpling(java.lang.String r6, java.lang.String r7, org.json.JSONObject r8, java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            r5 = this;
            java.lang.String r4 = "data_collect_config"
            com.google.gson.JsonObject r0 = X.C1243460iM1.LIZ(r4)
            r3 = 0
            if (r0 == 0) goto L34
            com.google.gson.JsonObject r0 = r0.getAsJsonObject(r6)
            if (r0 == 0) goto L34
            com.google.gson.JsonObject r1 = r0.getAsJsonObject(r7)
        L13:
            java.lang.String r2 = "app_log"
            if (r1 != 0) goto L41
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r0 == 0) goto L2d
            java.util.Map<java.lang.String, com.google.gson.JsonObject> r1 = com.bytedance.timonbase.report.TMDataCollector.internalDefaultSampleRate
            boolean r0 = r1.containsKey(r7)
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r1.get(r7)
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            if (r1 != 0) goto L41
        L2d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r0 == 0) goto L36
            return r3
        L34:
            r1 = r3
            goto L13
        L36:
            com.google.gson.JsonObject r0 = X.C1243460iM1.LIZ(r4)
            if (r0 != 0) goto L3d
            return r3
        L3d:
            java.lang.String r2 = "null"
            r0 = -1
            goto L6d
        L41:
            if (r9 == 0) goto L4e
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L4e
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>(r9)
        L4e:
            kotlin.Triple r1 = r5.getSampleResult$timonbase_release(r8, r1)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5f
            return r3
        L5f:
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r2 = r1.getThird()
        L6d:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timonbase.report.TMDataCollector.doSimpling(java.lang.String, java.lang.String, org.json.JSONObject, java.util.Map):kotlin.Pair");
    }

    public final boolean reportException(String str, Throwable th, String str2, Map<String, String> map, boolean z) {
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "user_exception", str, new JSONObject(map), z, null, new ALambdaS102S1200000_20(map, th, str2, 3));
    }

    public final boolean reportMonitorDuration(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final int i, boolean z) throws JSONException {
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null && (itKeys2 = jSONObject.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                jSONObject3.put(next, jSONObject.get(next));
            }
        }
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                jSONObject3.put(next2, jSONObject2.get(next2));
            }
        }
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "monitor", str, jSONObject3, z, null, new Function1<Map<String, ? extends String>, Unit>() { // from class: com.bytedance.timonbase.report.TMDataCollector.reportMonitorDuration.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map) throws JSONException {
                Map<String, ? extends String> map2 = map;
                JSONObject jSONObject4 = jSONObject2;
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                for (Map.Entry<String, ? extends String> entry : map2.entrySet()) {
                    jSONObject4.put(entry.getKey(), entry.getValue());
                }
                IEventMonitor iEventMonitor = C1243490iM4.LIZLLL;
                if (iEventMonitor == null) {
                    Object service = ServiceManager.get().getService(IEventMonitor.class);
                    iEventMonitor = (IEventMonitor) service;
                    C1243490iM4.LIZLLL = iEventMonitor;
                    Intrinsics.checkExpressionValueIsNotNull(service, "ServiceManager.get().get…va).also { monitor = it }");
                }
                iEventMonitor.monitorStatusAndDuration(str, i, jSONObject, jSONObject4);
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean doSamplerCall(String str, String str2, JSONObject jSONObject, boolean z, Map<String, String> map, Function1<? super Map<String, String>, Unit> function1) {
        try {
            Pair<Integer, String> pairDoSimpling = doSimpling(str, str2, jSONObject, map);
            if (pairDoSimpling == null) {
                return false;
            }
            function1.invoke(getExtraParams(pairDoSimpling.getFirst().intValue(), pairDoSimpling.getSecond(), z));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.rep1.TMDataCollector", "doSamplerCall", "java/lang/Exception", ProfileManager.VERSION);
            C1243720iMR.LIZLLL("TMDataCollector", "sampler call failed.", e);
            return false;
        }
    }

    public final boolean reportMonitorEvent(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final int i, boolean z) {
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        Iterator<String> itKeys3;
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject != null && (itKeys3 = jSONObject.keys()) != null) {
            while (itKeys3.hasNext()) {
                String next = itKeys3.next();
                jSONObject4.put(next, jSONObject.opt(next));
            }
        }
        if (jSONObject2 != null && (itKeys2 = jSONObject2.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject4.put(next2, jSONObject2.opt(next2));
            }
        }
        if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
            while (itKeys.hasNext()) {
                String next3 = itKeys.next();
                jSONObject4.put(next3, jSONObject3.opt(next3));
            }
        }
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "monitor", str, jSONObject4, z, null, new Function1<Map<String, ? extends String>, Unit>() { // from class: com.bytedance.timonbase.report.TMDataCollector.reportMonitorEvent.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map) throws JSONException {
                Map<String, ? extends String> map2 = map;
                JSONObject jSONObject5 = jSONObject3;
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                }
                for (Map.Entry<String, ? extends String> entry : map2.entrySet()) {
                    jSONObject5.put(entry.getKey(), entry.getValue());
                }
                IEventMonitor iEventMonitor = C1243490iM4.LIZLLL;
                if (iEventMonitor == null) {
                    Object service = ServiceManager.get().getService(IEventMonitor.class);
                    iEventMonitor = (IEventMonitor) service;
                    C1243490iM4.LIZLLL = iEventMonitor;
                    Intrinsics.checkExpressionValueIsNotNull(service, "ServiceManager.get().get…va).also { monitor = it }");
                }
                iEventMonitor.monitorStatusAndEvent(str, i, jSONObject, jSONObject2, jSONObject5);
                return Unit.INSTANCE;
            }
        });
    }

    public static boolean INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(TMDataCollector tMDataCollector, String str, String str2, JSONObject jSONObject, boolean z, Map map, Function1 function1) {
        C1243700iMP c1243700iMPPollFirst;
        if (C1243690iMO.LIZ && !C1243690iMO.LIZIZ) {
            C1243690iMO.LIZ(new C1243700iMP(str, str2, jSONObject, z, map, function1));
            return true;
        }
        while (true) {
            synchronized (C1243690iMO.class) {
                c1243700iMPPollFirst = C1243690iMO.LIZJ.pollFirst();
            }
            if (c1243700iMPPollFirst == null) {
                Boolean boolValueOf = Boolean.valueOf(tMDataCollector.doSamplerCall(str, str2, jSONObject, z, map, function1));
                Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
                return boolValueOf.booleanValue();
            }
            C1243690iMO.LIZIZ(c1243700iMPPollFirst);
        }
    }

    public final boolean reportNativeException(String str, String str2, String str3, String str4, String str5, Map<String, String> map, boolean z) {
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "user_exception", str, new JSONObject(map), z, null, new ALambdaS2S4100000_20(map, str2, str3, str4, str5, 0));
    }

    public final boolean reportAppLog(String str, JSONObject jSONObject, boolean z, Map<String, String> map, boolean z2, int i, String str2) throws JSONException {
        Map<String, String> extraParams;
        try {
            if (z2) {
                Pair<Integer, String> pairDoSimpling = doSimpling("app_log", str, jSONObject, map);
                if (pairDoSimpling == null) {
                    return false;
                }
                extraParams = getExtraParams(pairDoSimpling.getFirst().intValue(), pairDoSimpling.getSecond(), z);
            } else {
                extraParams = getExtraParams(i, str2, z);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            for (Map.Entry<String, String> entry : extraParams.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            boolean z3 = ScenesDetector.LIZ;
            if (!ScenesDetector.LJI()) {
                ConcurrentLinkedQueue<Function0<Unit>> concurrentLinkedQueue = appLogCache;
                if (concurrentLinkedQueue.size() < APP_LOG_CACHE_SIZE) {
                    concurrentLinkedQueue.add(new ALambdaS203S1100000_27(str, jSONObject, 6));
                    shouldReport = true;
                    return true;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("EventType", str);
                jSONObject2.put("mutableParams", jSONObject);
                reportMonitorEvent("timon_appLog_before_privacy", jSONObject2, null, null, 0, false);
                return true;
            }
            if (shouldReport && (!appLogCache.isEmpty())) {
                shouldReport = false;
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LJ(5000L, (AnonymousClass4) new Function0<Unit>() { // from class: com.bytedance.timonbase.report.TMDataCollector.reportAppLog.4
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Iterator it = TMDataCollector.access$getAppLogCache$p(TMDataCollector.INSTANCE).iterator();
                        while (it.hasNext()) {
                            ((Function0) it.next()).invoke();
                        }
                        TMDataCollector.access$getAppLogCache$p(TMDataCollector.INSTANCE).clear();
                        return Unit.INSTANCE;
                    }
                });
            }
            C1243490iM4.LIZ().log(str, jSONObject);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.rep1.TMDataCollector", "rappl", "java/lang/Exception", ProfileManager.VERSION);
            C1243720iMR.LIZLLL("TMDataCollector", "sampler call failed.", e);
            return false;
        }
    }

    public final boolean reportException(String str, final Function0<String> function0, final String str2, final String str3, final String str4, final String str5, final boolean z, final Map<String, String> map, final Map<String, String> map2, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map2);
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "user_exception", str, new JSONObject(MapsKt__MapsKt.toMap(linkedHashMap)), z2, null, new Function1<Map<String, ? extends String>, Unit>() { // from class: com.bytedance.timonbase.report.TMDataCollector.reportException.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map3) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
                mutableMap.putAll(map3);
                C1243490iM4.LIZIZ().LIZJ((String) function0.invoke(), str2, str3, str4, str5, z, mutableMap, map2);
                return Unit.INSTANCE;
            }
        });
    }

    public final boolean reportException(String str, final String str2, final String str3, final String str4, final String str5, final String str6, final boolean z, final Map<String, String> map, final Map<String, String> map2, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map2);
        return INVOKESPECIAL_com_bytedance_timonbase_report_TMDataCollector_com_ss_android_ugc_aweme_lancet_TMDataCollectorLancet_doSamplerCall(this, "user_exception", str, new JSONObject(MapsKt__MapsKt.toMap(linkedHashMap)), z2, null, new Function1<Map<String, ? extends String>, Unit>() { // from class: com.bytedance.timonbase.report.TMDataCollector.reportException.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends String> map3) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
                mutableMap.putAll(map3);
                C1243490iM4.LIZIZ().LIZJ(str2, str3, str4, str5, str6, z, mutableMap, map2);
                return Unit.INSTANCE;
            }
        });
    }
}
