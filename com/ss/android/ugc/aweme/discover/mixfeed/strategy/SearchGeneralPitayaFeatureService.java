package com.ss.android.ugc.aweme.discover.mixfeed.strategy;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaAsyncConfigEpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService;
import com.ss.android.ugc.aweme.discover.model.SubSearchMixFeed;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchGeneralPitayaFeatureService {
    public static long LIZ;
    public static IKVStore LIZIZ;
    public static volatile String LIZJ;
    public static final AtomicLong LIZLLL = new AtomicLong(0);
    public static final AtomicLong LJ = new AtomicLong(0);
    public static final AtomicLong LJFF = new AtomicLong(0);
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(264));

    public static boolean LIZJ() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static IKVStore LIZIZ() {
        IKVStore iKVStoreCreateInMemoryKVStore;
        IKVStore iKVStore = LIZIZ;
        if (iKVStore != null) {
            return iKVStore;
        }
        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (featureCore != null) {
            iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("search_inside_stream");
        } else {
            iKVStoreCreateInMemoryKVStore = null;
        }
        LIZIZ = iKVStoreCreateInMemoryKVStore;
        return iKVStoreCreateInMemoryKVStore;
    }

    public static void LJ() {
        Integer asyncFeature;
        long jLongValue;
        Long updateDuration;
        if (!LIZJ()) {
            return;
        }
        Lazy lazy = SearchGeneralPitayaAsyncConfigEpt.LIZ;
        SearchGeneralPitayaAsyncConfigEpt.Config config = (SearchGeneralPitayaAsyncConfigEpt.Config) lazy.getValue();
        if (config != null && (asyncFeature = config.getAsyncFeature()) != null && asyncFeature.intValue() == 1) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - LJ.get();
            SearchGeneralPitayaAsyncConfigEpt.Config config2 = (SearchGeneralPitayaAsyncConfigEpt.Config) lazy.getValue();
            if (config2 != null && (updateDuration = config2.getUpdateDuration()) != null) {
                jLongValue = updateDuration.longValue();
            } else {
                jLongValue = 500;
            }
            if (j < jLongValue) {
                return;
            }
            LIZLLL.set(jCurrentTimeMillis);
            ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0ZKH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object valueForKey;
                    IKVStore iKVStoreLIZIZ = SearchGeneralPitayaFeatureService.LIZIZ();
                    String string = null;
                    if (iKVStoreLIZIZ != null && (valueForKey = iKVStoreLIZIZ.getValueForKey("search_history_send_back")) != null) {
                        string = valueForKey.toString();
                    }
                    SearchGeneralPitayaFeatureService.LIZJ = string;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    SearchGeneralPitayaFeatureService.LJFF.set(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    SearchGeneralPitayaFeatureService.LJ.set(jCurrentTimeMillis2);
                }
            });
        }
    }

    public static String LIZ() {
        boolean z;
        Object valueForKey;
        boolean z2;
        long jLongValue;
        boolean z3;
        String str;
        boolean z4;
        int i;
        int i2;
        Long expiredDuration;
        Integer asyncFeature;
        String strTryGetValuesForRequest = null;
        if (!LIZJ()) {
            return null;
        }
        Lazy lazy = SearchGeneralPitayaAsyncConfigEpt.LIZ;
        SearchGeneralPitayaAsyncConfigEpt.Config config = (SearchGeneralPitayaAsyncConfigEpt.Config) lazy.getValue();
        int i3 = 1;
        if (config != null && (asyncFeature = config.getAsyncFeature()) != null && asyncFeature.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str2 = LIZJ;
            if (str2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            SearchGeneralPitayaAsyncConfigEpt.Config config2 = (SearchGeneralPitayaAsyncConfigEpt.Config) lazy.getValue();
            if (config2 != null && (expiredDuration = config2.getExpiredDuration()) != null) {
                jLongValue = expiredDuration.longValue();
            } else {
                jLongValue = 1000;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - LJ.get() > jLongValue) {
                z3 = true;
            } else {
                z3 = false;
            }
            long j = jCurrentTimeMillis - LIZLLL.get();
            if (!z2 && !z3) {
                str = "cache";
            } else {
                IKVStore iKVStoreLIZIZ = LIZIZ();
                if (iKVStoreLIZIZ != null) {
                    strTryGetValuesForRequest = iKVStoreLIZIZ.tryGetValuesForRequest(CollectionsKt__CollectionsJVMKt.listOf("search_history_send_back"));
                }
                str = "no_lock";
                str2 = strTryGetValuesForRequest;
            }
            long j2 = LJFF.get();
            if (str2 == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            JSONObject jSONObject = new JSONObject();
            if (z2) {
                i = 1;
            } else {
                i = 0;
            }
            try {
                jSONObject.put("is_cache_empty", i);
                jSONObject.put("total_duration", j);
                jSONObject.put("cache_duration", j2);
                if (z4) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("is_result_empty", i2);
                if (!z3) {
                    i3 = 0;
                }
                jSONObject.put("is_expired", i3);
                jSONObject.put("expire_duration", jLongValue);
                jSONObject.put("data_source", str);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_general_feature_obtain", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService", "com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService", "obtainEvent", "(ZJJZZJLjava/lang/String;)V", "0");
                Result.m1866constructorimpl(Unit.INSTANCE);
                return str2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sea142", "obte", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return str2;
            }
        }
        IKVStore iKVStoreLIZIZ2 = LIZIZ();
        if (iKVStoreLIZIZ2 == null || (valueForKey = iKVStoreLIZIZ2.getValueForKey("search_history_send_back")) == null) {
            return null;
        }
        return valueForKey.toString();
    }

    public static void LIZLLL(String str, final String str2, String str3, String str4, String str5, List list) {
        Map<String, String> serverLogData;
        String str6;
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ISearchData iSearchData = (ISearchData) it.next();
                if (!(iSearchData instanceof SubSearchMixFeed) && (serverLogData = iSearchData.getServerLogData()) != null && (str6 = serverLogData.get("search_result_id")) != null && str6.length() != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", str6);
                    jSONObject.put("doc_type", iSearchData.getDocType());
                    jSONArray.put(jSONObject.put("ala_src", iSearchData.getAlaSrc()));
                }
            }
        }
        core.runTask("search_inside_stream", new PTYTaskData(new JSONObject(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("run_type", str), TuplesKt.to("curr_search_id", str3), TuplesKt.to("search_result_list", jSONArray), TuplesKt.to(Scene.SCENE_SERVICE, "smart_page"), TuplesKt.to("is_single_column", 1), TuplesKt.to("query", str4), TuplesKt.to("source", str5), TuplesKt.to("search_time", Long.valueOf(LIZ))))), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService$runTaskInner$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                Integer numValueOf;
                int i;
                JSONObject params;
                String summary = null;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success=");
                    sb.append(z);
                    sb.append(", outputData=");
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    sb.append(params);
                    sb.append(", packageInfo=");
                    sb.append(pTYPackageInfo);
                    StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("success=");
                    sb2.append(z);
                    sb2.append(", error=");
                    sb2.append(pTYError);
                    sb2.append(", packageInfo=");
                    sb2.append(pTYPackageInfo);
                    StringBuilderCache.release(sb2);
                }
                IKVStore iKVStore = SearchGeneralPitayaFeatureService.LIZIZ;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                    summary = pTYError.getSummary();
                } else {
                    numValueOf = null;
                }
                String str7 = str2;
                JSONObject jSONObject2 = new JSONObject();
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                try {
                    jSONObject2.put("is_success", i);
                    jSONObject2.put("error_code", numValueOf);
                    jSONObject2.put("error_msg", summary);
                    jSONObject2.put("request_type", str7);
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_general_feature_task_result", jSONObject2, "com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService", "com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService", "resultEvent", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sea142", "rese", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
