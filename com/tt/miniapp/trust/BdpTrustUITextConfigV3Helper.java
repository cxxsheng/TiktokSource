package com.tt.miniapp.trust;

import X.C1C09;
import X.C1C0C;
import X.C1C0D;
import X.C2227851C1k;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsQueryTaskTemplatesByAppid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpTrustUITextConfigV3Helper {
    public static JSONObject bdpIndustryV3Config;
    public static String enable;
    public static JSONObject interceptConfigHelper;
    public static HashMap<String, Integer> pageCodePriority;
    public static HashMap<String, HashSet<BdpTrustModelV3>> templateIdsConfig;
    public static final BdpTrustUITextConfigV3Helper INSTANCE = new BdpTrustUITextConfigV3Helper();
    public static final Lazy isRequest$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(926));
    public static final Lazy version2Data$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(927));
    public static final Lazy version2OriginData$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(928));
    public static final Lazy ctx$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(626));
    public static final Lazy version2V3Codes$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(929));

    public interface GetContentListener {
        void fail(Integer num, String str);

        void onV2Continue();

        void onV3Success(ArrayList<String> arrayList);
    }

    /* loaded from: classes40.dex */
    public interface GetTaskTemplatesListener {
        void fail(Integer num, String str);

        void sendStage(String str);

        void success(ArrayList<C1C0C> arrayList, ArrayList<String> arrayList2);
    }

    private final void clearAllRecord() {
        getSp().edit().clear().apply();
    }

    private final JSONObject getBdpIndustryConfig() {
        JSONObject jSONObject = bdpIndustryV3Config;
        if (jSONObject == null) {
            return initBdpIndustryConfig();
        }
        return jSONObject;
    }

    private final Application getCtx() {
        return (Application) ctx$delegate.getValue();
    }

    private final JSONObject getInterceptConfigHelper() {
        JSONObject jSONObject = interceptConfigHelper;
        if (jSONObject == null) {
            return initInterceptConfigHelper();
        }
        return jSONObject;
    }

    private final HashMap<String, Integer> getPageCodePriority() {
        HashMap<String, Integer> map = pageCodePriority;
        if (map == null) {
            return initPageCodePriority();
        }
        return map;
    }

    private final HashMap<String, HashSet<BdpTrustModelV3>> getTaskTemplateIdsConfig() {
        HashMap<String, HashSet<BdpTrustModelV3>> map = templateIdsConfig;
        if (map == null) {
            return initTaskTemplateIdsConfig();
        }
        return map;
    }

    public final ConcurrentHashMap<String, ArrayList<C1C0C>> getVersion2Data() {
        return (ConcurrentHashMap) version2Data$delegate.getValue();
    }

    public final ConcurrentHashMap<String, ArrayList<String>> getVersion2OriginData() {
        return (ConcurrentHashMap) version2OriginData$delegate.getValue();
    }

    public final ConcurrentHashMap<String, CopyOnWriteArraySet<String>> getVersion2V3Codes() {
        return (ConcurrentHashMap) version2V3Codes$delegate.getValue();
    }

    public final ConcurrentHashMap<String, CountDownLatch> isRequest() {
        return (ConcurrentHashMap) isRequest$delegate.getValue();
    }

    private final SharedPreferences getSp() {
        SharedPreferences processSafeSp = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(getCtx(), "bdp_trust_config");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInst().getService(Bdp…        SP_NAME\n        )");
        return processSafeSp;
    }

    private final JSONObject initBdpIndustryConfig() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(getCtx(), Settings.BDP_INDUSTRY_CONFIG_V3);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(ctx, Setti…s.BDP_INDUSTRY_CONFIG_V3)");
        bdpIndustryV3Config = jSONObject;
        return jSONObject;
    }

    private final String initEnable() {
        String str;
        if (getBdpIndustryConfig().optBoolean("enable", true)) {
            str = "true";
        } else {
            str = "false";
        }
        enable = str;
        return str;
    }

    private final JSONObject initInterceptConfigHelper() {
        JSONObject jSONObjectOptJSONObject = getBdpIndustryConfig().optJSONObject("intercept_config");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        interceptConfigHelper = jSONObjectOptJSONObject;
        return jSONObjectOptJSONObject;
    }

    public final boolean enableRecord() {
        boolean zAreEqual;
        String str = enable;
        if (str == null) {
            zAreEqual = Intrinsics.areEqual(initEnable(), "true");
        } else {
            zAreEqual = Intrinsics.areEqual(str, "true");
        }
        if (!zAreEqual) {
            clearAllRecord();
        }
        return zAreEqual;
    }

    private final HashMap<String, Integer> initPageCodePriority() {
        Iterator<String> itKeys;
        HashMap<String, Integer> map = null;
        try {
            pageCodePriority = new HashMap<>();
            JSONObject jSONObjectOptJSONObject = getBdpIndustryConfig().optJSONObject("page_code_priority");
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String pageCode = itKeys.next();
                    HashMap<String, Integer> map2 = pageCodePriority;
                    if (map2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageCodePriority");
                        map2 = null;
                    }
                    if (!map2.containsKey(pageCode)) {
                        HashMap<String, Integer> map3 = pageCodePriority;
                        if (map3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageCodePriority");
                            map3 = null;
                        }
                        Intrinsics.checkNotNullExpressionValue(pageCode, "pageCode");
                        map3.put(pageCode, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, pageCode)));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp9", "inpagcodpri2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pageCodePriority:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigV2Helper", StringBuilderCache.release(sb));
        }
        HashMap<String, Integer> map4 = pageCodePriority;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCodePriority");
        } else {
            map = map4;
        }
        Set<Map.Entry<String, Integer>> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "pageCodePriority.entries");
        List<Map.Entry> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper$initPageCodePriority$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t3).getValue(), (Integer) ((Map.Entry) t2).getValue());
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
        for (Map.Entry entry : listSortedWith) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    private final HashMap<String, HashSet<BdpTrustModelV3>> initTaskTemplateIdsConfig() {
        HashMap<String, HashSet<BdpTrustModelV3>> map = new HashMap<>();
        try {
            Gson gson = new Gson();
            JSONArray jSONArrayOptJSONArray = getInterceptConfigHelper().optJSONArray("intercept_list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("intercept_task_id", "");
                        Intrinsics.checkNotNull(strOptString);
                        if (!map.containsKey(strOptString)) {
                            map.put(strOptString, new HashSet<>());
                        }
                        HashSet hashSet = map.get(strOptString);
                        if (hashSet != null) {
                            hashSet.add(gson.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), new TypeToken<BdpTrustModelV3>() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper$initTaskTemplateIdsConfig$1$1$1
                            }.getType()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp9", "intatemidscon", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("templateIdsConfig:");
            sb.append(e.getMessage());
            BdpLogger.e("BdpTrustUITextConfigV2Helper", StringBuilderCache.release(sb));
        }
        templateIdsConfig = map;
        return map;
    }

    private final void removeRecord(String str) {
        getSp().edit().remove(str).apply();
    }

    public final boolean getIsV3(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        CopyOnWriteArraySet<String> copyOnWriteArraySet = getVersion2V3Codes().get(code);
        if (copyOnWriteArraySet != null) {
            return copyOnWriteArraySet.contains(code);
        }
        return false;
    }

    private final String exchange(String str) {
        if (str == null || (!StringsKt__StringsJVMKt.startsWith$default(str, "bdp_industry_sdk/", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "bdp_dynamic_plugins/", false, 2, null))) {
            if (TextUtils.isEmpty(str)) {
                if (str == null) {
                    return "";
                }
            } else {
                return "firstPage";
            }
        }
        return str;
    }

    public final void setBdpIndustryConfig(JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (bdpIndustryV3Config != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config);
            JSONObject jSONObject = bdpIndustryV3Config;
            if (jSONObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdpIndustryV3Config");
                jSONObject = null;
            }
            if (!Intrinsics.areEqual(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                bdpIndustryV3Config = config;
                initBdpIndustryConfig();
                initInterceptConfigHelper();
                initTaskTemplateIdsConfig();
                initPageCodePriority();
                BdpLogger.i("BdpTrustUITextConfigV2Helper", "setBdpIndustryConfig", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(config));
            }
        }
    }

    private final ArrayList<String> getRecord(String str, String str2) {
        String string = getSp().getString(str, "");
        ArrayList<String> arrayList = null;
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (!Intrinsics.areEqual(jSONObject.optString("version"), str2)) {
                removeRecord(str);
                return null;
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            try {
                arrayList2.add(jSONObject.optString("data", null));
                arrayList2.add(jSONObject.optString("cConfig", null));
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                CatcherTrace.reportThrowable(th, "c.tt.m.tru.bdp9", "grec", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BdpTrustUITextConfigV2Helper", th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean forceRequest(BdpAppContext appContext, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject bdpLog;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null) {
            strOptString = bdpLog.optString("entrance_form");
            strOptString3 = bdpLog.optString("enter_from_merge");
            strOptString2 = bdpLog.optString("enter_position");
        } else {
            strOptString = "";
            strOptString2 = "";
            strOptString3 = "";
        }
        try {
            for (GetStrategosResponseForceRequestModel getStrategosResponseForceRequestModel : BdpDynamicContainerSettingsHelper.INSTANCE.getStrategosResponseForceRequest()) {
                if (getStrategosResponseForceRequestModel.getEntranceForms() != null) {
                    Set<String> entranceForms = getStrategosResponseForceRequestModel.getEntranceForms();
                    Intrinsics.checkNotNull(entranceForms);
                    if (!CollectionsKt___CollectionsKt.contains(entranceForms, strOptString)) {
                        continue;
                    }
                }
                if (getStrategosResponseForceRequestModel.getEnterFromMerges() != null) {
                    Set<String> enterFromMerges = getStrategosResponseForceRequestModel.getEnterFromMerges();
                    Intrinsics.checkNotNull(enterFromMerges);
                    if (!CollectionsKt___CollectionsKt.contains(enterFromMerges, strOptString3)) {
                        continue;
                    }
                }
                if (getStrategosResponseForceRequestModel.getEnterPositions() != null) {
                    Set<String> enterPositions = getStrategosResponseForceRequestModel.getEnterPositions();
                    Intrinsics.checkNotNull(enterPositions);
                    if (!CollectionsKt___CollectionsKt.contains(enterPositions, strOptString2)) {
                        continue;
                    }
                }
                if ((getStrategosResponseForceRequestModel.getHasVersion() == 0 && TextUtils.isEmpty(str)) || ((getStrategosResponseForceRequestModel.getHasVersion() == 1 && !TextUtils.isEmpty(str)) || getStrategosResponseForceRequestModel.getHasVersion() == 2)) {
                    if (getStrategosResponseForceRequestModel.getVersion() != 0 && !TextUtils.isEmpty(str)) {
                        Intrinsics.checkNotNull(str);
                        if (Long.parseLong(str) < getStrategosResponseForceRequestModel.getVersion()) {
                        }
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp9", "for2re", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final void recordTrustV3ConfigInfo(String appId, String version, ArrayList<String> arrayList) throws JSONException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(version, "version");
        try {
            JSONObject jSONObject = new JSONObject();
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    jSONObject.put("data", arrayList.get(0));
                }
                if (arrayList.size() > 1) {
                    jSONObject.put("cConfig", arrayList.get(1));
                }
            }
            jSONObject.put("version", version);
            INSTANCE.getSp().edit().putString(appId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.tru.bdp9", "rectru4v3coni", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpTrustUITextConfigV2Helper", e);
        }
    }

    public final void queryTaskTemplatesByAppIdAndSave(String str, String str2, final String str3, GetTaskTemplatesListener getTaskTemplatesListener) {
        Chain<NetResult<C1C09>> chainRequestQueryTaskTemplatesByAppid = new AbsQueryTaskTemplatesByAppid() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper$queryTaskTemplatesByAppIdAndSave$queryTaskTemplatesByAppid$1
            @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsQueryTaskTemplatesByAppid
            public String getVersionTypeParam() {
                return str3;
            }

            @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsQueryTaskTemplatesByAppid
            public String getTmaJsSdkVersionParam() {
                return String.valueOf(MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt());
            }
        }.requestQueryTaskTemplatesByAppid(new C1C0D(new C2227851C1k(str, str2)));
        chainRequestQueryTaskTemplatesByAppid.runOnIO();
        Chain<N> map = chainRequestQueryTaskTemplatesByAppid.map(new ALambdaS983S0100000_47(getTaskTemplatesListener, 16));
        final ALambdaS983S0100000_47 aLambdaS983S0100000_47 = new ALambdaS983S0100000_47(getTaskTemplatesListener, 17);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper$queryTaskTemplatesByAppIdAndSave$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS983S0100000_47;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<java.lang.String> getTextConfigIfCanShowTrustUIBefore(java.lang.String r8, com.tt.miniapp.trust.DistrustUIType r9, java.lang.String r10, java.lang.String r11) {
        /*
            r7 = this;
            java.lang.String r0 = "taskTemplateId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r6 = ""
            r1 = 0
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L1c
            r0.<init>(r8)     // Catch: java.lang.Exception -> L1c
            java.lang.String r4 = r0.optString(r1)     // Catch: java.lang.Exception -> L1c
            java.lang.String r0 = "JSONArray(taskTemplateId).optString(0)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L1c
            goto L29
        L1c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.tru.bdp9"
            java.lang.String r0 = "gteconifcanstru4uibe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r4 = r6
        L29:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r3 = 0
            if (r0 == 0) goto L31
            return r3
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r10 != 0) goto Ldf
            r1 = r6
        L39:
            java.lang.String r0 = "--"
            if (r11 != 0) goto L3e
            r11 = r6
        L3e:
            java.lang.String r2 = O.O.C(r1, r0, r11)
            java.util.HashMap r0 = r7.getTaskTemplateIdsConfig()
            java.lang.Object r0 = r0.get(r4)
            java.util.HashSet r0 = (java.util.HashSet) r0
            if (r0 == 0) goto Le2
            java.util.Iterator r5 = r0.iterator()
        L52:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r4 = r5.next()
            com.tt.miniapp.trust.BdpTrustModelV3 r4 = (com.tt.miniapp.trust.BdpTrustModelV3) r4
            java.lang.String r1 = r4.getCode()
            java.lang.String r0 = r9.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L52
            java.util.Set r0 = r4.getEnableValue()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ldd
            java.util.Set r1 = r4.getEnableValue()
            if (r10 != 0) goto Ldb
            r0 = r6
        L7d:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Ldd
            java.util.Set r0 = r4.getEnableValue()
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto Ldd
            r1 = 0
        L8e:
            boolean r0 = r4.getIncluded()
            if (r0 == 0) goto Lb7
            if (r1 == 0) goto L52
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r0 = r4.getTitle()
            if (r0 == 0) goto La4
            r3.add(r0)
        La4:
            java.lang.String r0 = r4.getSubTitle()
            if (r0 == 0) goto Lad
            r3.add(r0)
        Lad:
            java.lang.String r0 = r4.getContent()
            if (r0 == 0) goto L52
            r3.add(r0)
            goto L52
        Lb7:
            if (r1 != 0) goto L52
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r0 = r4.getTitle()
            if (r0 == 0) goto Lc7
            r3.add(r0)
        Lc7:
            java.lang.String r0 = r4.getSubTitle()
            if (r0 == 0) goto Ld0
            r3.add(r0)
        Ld0:
            java.lang.String r0 = r4.getContent()
            if (r0 == 0) goto L52
            r3.add(r0)
            goto L52
        Ldb:
            r0 = r10
            goto L7d
        Ldd:
            r1 = 1
            goto L8e
        Ldf:
            r1 = r10
            goto L39
        Le2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.getTextConfigIfCanShowTrustUIBefore(java.lang.String, com.tt.miniapp.trust.DistrustUIType, java.lang.String, java.lang.String):java.util.ArrayList");
    }

    private final void mpTrustRequestInvalid(final BdpAppContext bdpAppContext, final String str, final String str2, final Boolean bool, final String str3) {
        BdpPool.execute(BdpTask.TaskType.CPU, new Function0<Unit>() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.mpTrustRequestInvalid.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_trust_request_invalid", bdpAppContext.getAppInfo().getSchemeInfo(), bdpAppContext.getAppInfo().getMetaInfo());
                builder.kv("pageCode", str);
                builder.kv("code", str2);
                builder.kv("included", Integer.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0));
                builder.kv("enableValues", str3);
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e2, code lost:
    
        if (r2 != null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getTaskTemplates(final com.bytedance.bdp.appbase.context.BdpAppContext r22, final java.lang.String r23, boolean r24, final java.lang.String r25, final java.lang.String r26, final com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener r27) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.getTaskTemplates(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String, boolean, java.lang.String, java.lang.String, com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper$GetTaskTemplatesListener):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<java.lang.String> canShowTrustUIAndGetTextConfig(com.bytedance.bdp.appbase.context.BdpAppContext r14, java.util.ArrayList<X.C1C0C> r15, java.lang.String r16, java.lang.String r17, com.tt.miniapp.trust.DistrustUIType r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.canShowTrustUIAndGetTextConfig(com.bytedance.bdp.appbase.context.BdpAppContext, java.util.ArrayList, java.lang.String, java.lang.String, com.tt.miniapp.trust.DistrustUIType, java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final void getTextConfigIfCanShowTrustUIInner(final BdpAppContext context, String str, String str2, final String pageCode, final String str3, final DistrustUIType style, final String str4, final String str5, final GetContentListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageCode, "pageCode");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (TextUtils.isEmpty(str)) {
            listener.fail(-1, "empty");
            return;
        }
        if (!TextUtils.isEmpty(str2) && enableRecord()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("--");
            sb.append(str2);
            final String strRelease = StringBuilderCache.release(sb);
            if (getVersion2V3Codes().get(strRelease) != null) {
                CopyOnWriteArraySet<String> copyOnWriteArraySet = getVersion2V3Codes().get(strRelease);
                Intrinsics.checkNotNull(copyOnWriteArraySet);
                if (!copyOnWriteArraySet.contains(style.getType())) {
                    listener.onV2Continue();
                    return;
                }
            }
            String type = style.getType();
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            getTaskTemplates(context, type, false, str, str2, new GetTaskTemplatesListener() { // from class: com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.getTextConfigIfCanShowTrustUIInner.1
                @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                public void sendStage(String stage) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                public void fail(Integer num, String str6) {
                    listener.fail(num, str6);
                }

                @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                public void success(ArrayList<C1C0C> arrayList, ArrayList<String> arrayList2) {
                    BdpTrustUITextConfigV3Helper bdpTrustUITextConfigV3Helper = BdpTrustUITextConfigV3Helper.INSTANCE;
                    CopyOnWriteArraySet<String> copyOnWriteArraySet2 = bdpTrustUITextConfigV3Helper.getVersion2V3Codes().get(strRelease);
                    if (copyOnWriteArraySet2 != null && copyOnWriteArraySet2.contains(style.getType())) {
                        listener.onV3Success(bdpTrustUITextConfigV3Helper.canShowTrustUIAndGetTextConfig(context, arrayList, pageCode, str3, style, str4, str5));
                    } else {
                        listener.onV2Continue();
                    }
                }
            });
            return;
        }
        listener.onV2Continue();
    }
}
