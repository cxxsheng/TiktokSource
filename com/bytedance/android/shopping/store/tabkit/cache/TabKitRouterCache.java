package com.bytedance.android.shopping.store.tabkit.cache;

import X.C028F;
import X.C0CVP;
import X.C603870Nfa;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.store.tabkit.drainageprefetch.ECMallDrainagePreloadHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TabKitRouterCache {
    public static final List<String> LIZ;
    public static final Lazy LIZIZ;

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    static {
        Object objListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lifecycle_listener_id", "native_mall_launch_time", "native_mall_launch_type", "mall_open_page_time", "mall_homepage_open_time", "mall_click_enter_time", "source_btm_token", "fe_flag"});
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("tabkit_deeplink_ignore_parameter", List.class, objListOf, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objListOf = OptSettingManager.getShopSetting("tabkit_deeplink_ignore_parameter", obj, objListOf);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("tabkit_deeplink_ignore_parameter", List.class, objListOf, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objListOf = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ab.tab43", "getTABKIT_DEEPLINK_IGNORE_PARAMETER", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = (List) objListOf;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(439));
    }

    public static JSONObject LIZLLL(String str) {
        String strLIZ;
        C603870Nfa c603870Nfa;
        if (LIZIZ().isEmpty() || str == null || (strLIZ = C028F.LIZ(str)) == null || (c603870Nfa = (C603870Nfa) LIZIZ().get(strLIZ)) == null) {
            return null;
        }
        return c603870Nfa.LIZIZ;
    }

    public static C0CVP LIZ(String url) {
        String strLIZ;
        C603870Nfa c603870Nfa;
        UrlInfo urlInfo;
        ConcurrentHashMap<String, String> data;
        String strOptString;
        int i;
        int i2;
        PrefetchRequestState prefetchRequestState;
        Intrinsics.checkNotNullParameter(url, "url");
        int value = PrefetchRequestState.NO_STORE.getValue();
        String str = null;
        if (!LIZIZ().isEmpty() && (strLIZ = C028F.LIZ(url)) != null && (c603870Nfa = (C603870Nfa) LIZIZ().get(strLIZ)) != null && (urlInfo = c603870Nfa.LIZ) != null) {
            UrlInfo urlInfo2 = new UrlInfo(url);
            boolean zHasExpired = urlInfo.hasExpired();
            boolean zIsSame = urlInfo.isSame(urlInfo2);
            if (zIsSame) {
                if (zHasExpired) {
                    prefetchRequestState = PrefetchRequestState.MATCH_SUCCESS_EXPIRED;
                } else {
                    prefetchRequestState = PrefetchRequestState.MATCH_SUCCESS_NORMAL;
                }
                value = prefetchRequestState.getValue();
            } else {
                value = PrefetchRequestState.MATCH_QUERY_FAILED.getValue();
            }
            String path = urlInfo.getPath();
            if (path == null) {
                path = "";
            }
            int iLIZLLL = ECMallDrainagePreloadHelper.LIZLLL(url);
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("anchor_url", path);
                jSONObject.putOpt("na_prefetch_strategy", Integer.valueOf(iLIZLLL));
                JSONObject jSONObjectLIZLLL = LIZLLL(path);
                if (jSONObjectLIZLLL == null) {
                    strOptString = null;
                } else {
                    strOptString = jSONObjectLIZLLL.optString("request_from");
                }
                jSONObject.putOpt("request_from", strOptString);
                if (zIsSame) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.putOpt("match_request", Integer.valueOf(i));
                if (zHasExpired) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                Result.m1866constructorimpl(jSONObject.putOpt("is_expired", Integer.valueOf(i2)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ca.tab45", "r", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            eCEventService.logV3("ec_tabkit_deeplink_prefetch_status", jSONObject);
            if (!zHasExpired && zIsSame && (data = urlInfo.getData()) != null) {
                str = data.get("ec_request_id_placeholder");
            }
        }
        return new C0CVP(str, value);
    }

    public static JSONObject LIZJ(String str) {
        boolean z;
        Map<String, String> map;
        JSONObject jSONObjectLIZLLL;
        String strLIZ;
        C603870Nfa c603870Nfa;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z && ECMallDrainagePreloadHelper.LJFF(str)) {
            if (!LIZIZ().isEmpty() && (strLIZ = C028F.LIZ(str)) != null && (c603870Nfa = (C603870Nfa) LIZIZ().get(strLIZ)) != null) {
                map = c603870Nfa.LIZJ;
            } else {
                map = null;
            }
            if (map != null) {
                if ((!Intrinsics.areEqual(map.get("prefetch_request_state"), String.valueOf(PrefetchRequestState.MATCH_SUCCESS_NORMAL.getValue())) && !Intrinsics.areEqual(map.get("prefetch_request_state"), String.valueOf(PrefetchRequestState.MATCH_SUCCESS_EXPIRED.getValue()))) || (jSONObjectLIZLLL = LIZLLL(str)) == null) {
                    jSONObjectLIZLLL = new JSONObject();
                }
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObjectLIZLLL.put(entry.getKey(), entry.getValue());
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return jSONObjectLIZLLL;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ca.tab45", "getDeliveryPrefetchTimeInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return jSONObjectLIZLLL;
                }
            }
        }
        return null;
    }

    public static void LJ(String str, JSONObject jSONObject) {
        UrlInfo urlInfo;
        String path;
        C603870Nfa c603870Nfa;
        if (jSONObject != null && str != null && (path = (urlInfo = new UrlInfo(str)).getPath()) != null && (c603870Nfa = (C603870Nfa) LIZIZ().get(path)) != null && !c603870Nfa.LIZ.hasExpired() && c603870Nfa.LIZ.isSame(urlInfo)) {
            c603870Nfa.LIZIZ = jSONObject;
            LIZIZ().put(path, c603870Nfa);
        }
    }

    public static void LJFF(String url, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        UrlInfo urlInfo = new UrlInfo(url);
        String path = urlInfo.getPath();
        if (path == null) {
            return;
        }
        C603870Nfa c603870Nfa = (C603870Nfa) LIZIZ().get(path);
        if (c603870Nfa == null || c603870Nfa.LIZ.hasExpired() || !c603870Nfa.LIZ.isSame(urlInfo)) {
            c603870Nfa = new C603870Nfa(urlInfo);
        }
        c603870Nfa.LIZ.getData().put("ec_request_id_placeholder", value);
        LIZIZ().put(path, c603870Nfa);
    }
}
