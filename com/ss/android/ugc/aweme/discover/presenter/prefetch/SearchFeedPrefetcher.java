package com.ss.android.ugc.aweme.discover.presenter.prefetch;

import X.AbstractC1172400gVP;
import X.C0ZHL;
import X.C1172240gV9;
import X.C1172250gVA;
import X.C1172270gVC;
import X.InterfaceC1172230gV8;
import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.press.SearchPressDiffAckMissFix;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.abtest.SearchHubbleSuperAgentExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictEnableExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictRequestAckTimeoutExperiment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.hubble.SearchHybridInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchFeedPrefetcher {
    public static final SearchFeedPrefetcher LIZ = new SearchFeedPrefetcher();
    public static final boolean LIZIZ = ((Boolean) SearchPredictEnableExperiment.LIZ.getValue()).booleanValue();
    public static final Map<String, C1172240gV9> LIZJ = new LinkedHashMap();
    public static final List<InterfaceC1172230gV8> LIZLLL;
    public static final ConcurrentHashMap<String, AbstractC1172400gVP<?>> LJ;
    public static int LJFF;
    public static String LJI;
    public static final ConcurrentHashMap<String, C1172250gVA> LJII;

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    static {
        List<InterfaceC1172230gV8> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(MixSearchPrefetchStrategy.LIZJ, SearchLifeService.LJIIJ().LJFF());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LIZLLL = listMutableListOf;
        LJ = new ConcurrentHashMap<>();
        LJII = new ConcurrentHashMap<>();
    }

    public static String LIZIZ(String predictId) {
        Intrinsics.checkNotNullParameter(predictId, "predictId");
        if (LJI == null) {
            String serverDeviceId = TeaAgent.getServerDeviceId();
            if (serverDeviceId == null) {
                serverDeviceId = "";
            }
            LJI = serverDeviceId;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI);
        sb.append('_');
        sb.append(predictId);
        return StringBuilderCache.release(sb);
    }

    public static void LJI(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueuePruneTimeoutTask, delay: ");
        sb.append(j);
        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0gVB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchFeedPrefetcher.LIZ.LJ("timer");
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prunePrefetchContext, ");
        sb.append(str);
        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            for (Map.Entry<String, AbstractC1172400gVP<?>> entry : LJ.entrySet()) {
                String key = entry.getKey();
                AbstractC1172400gVP<?> value = entry.getValue();
                if (jUptimeMillis > value.LIZLLL && !value.LJIILIIL) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prefetchContext is expired, predictId: ");
                    sb2.append(value.LJFF);
                    CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb2));
                    LJ.remove(key);
                    if (value.LJFF != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(value.LIZ);
                        sb3.append("_clearExpired");
                        LJFF(StringBuilderCache.release(sb3), value.LIZIZ, value.LIZJ, null);
                        value.LJFF("timeout");
                    }
                } else if (jUptimeMillis > value.LIZLLL + 60000) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("prefetchContext is wiped out, predictId: ");
                    sb4.append(value.LJFF);
                    CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb4));
                    LJ.remove(key);
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("prefetchContext is survived, predictId: ");
                    sb5.append(value.LJFF);
                    CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb5));
                }
            }
        }
    }

    public static void LIZJ(String missedPredictId, String missReason) {
        Object next;
        Intrinsics.checkNotNullParameter(missedPredictId, "missedPredictId");
        Intrinsics.checkNotNullParameter(missReason, "missReason");
        Collection<AbstractC1172400gVP<?>> collectionValues = LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractC1172400gVP) next).LJFF, missedPredictId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC1172400gVP abstractC1172400gVP = (AbstractC1172400gVP) next;
        if (abstractC1172400gVP != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyPredictMiss, predictId: ");
            sb.append(missedPredictId);
            sb.append(", missReason: ");
            sb.append(missReason);
            CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
            LJ.remove(LIZ(abstractC1172400gVP.LIZ, abstractC1172400gVP.LIZIZ, abstractC1172400gVP.LIZJ));
            abstractC1172400gVP.LJFF(missReason);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyPredictMiss, prefetchContext not found, predictId: ");
        sb2.append(missedPredictId);
        sb2.append(", missReason: ");
        sb2.append(missReason);
        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb2));
    }

    public final void LJII(String searchSource, SearchResultParam searchResultParam) {
        FragmentActivity fragmentActivity;
        Object next;
        SearchEnterParam searchEnterParam;
        SearchHybridInfo searchHybridInfo;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String keyword = searchResultParam.getKeyword();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try specificPrefetchData, keyword: ");
        sb.append(keyword);
        sb.append(", searchSource: ");
        sb.append(searchSource);
        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
        if (((Boolean) SearchHubbleSuperAgentExperiment.LIZ.getValue()).booleanValue() && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null && (searchHybridInfo = searchEnterParam.getSearchHybridInfo()) != null && searchHybridInfo.isSuperAgent()) {
            CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, hubble super agent", new Throwable());
            return;
        }
        if (keyword != null && !StringsKt__StringsKt.isBlank(keyword)) {
            if (StringsKt__StringsKt.isBlank(searchSource)) {
                CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, searchSource is null or blank", new Throwable());
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, isGuestMode", null);
                return;
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                LJ("specificPrefetch");
                Iterator<T> it = LIZLLL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((InterfaceC1172230gV8) next).LIZJ(searchResultParam, fragmentActivity, searchSource)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC1172230gV8 interfaceC1172230gV8 = (InterfaceC1172230gV8) next;
                if (interfaceC1172230gV8 == null) {
                    CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, no available prefetchStrategy is found", null);
                    return;
                }
                if (!(interfaceC1172230gV8 instanceof MixSearchPrefetchStrategy)) {
                    searchResultParam.setDeepThink(0);
                }
                String scene = interfaceC1172230gV8.getScene();
                String strLIZ = LIZ(scene, keyword, searchSource);
                ConcurrentHashMap<String, AbstractC1172400gVP<?>> concurrentHashMap = LJ;
                AbstractC1172400gVP<?> abstractC1172400gVP = concurrentHashMap.get(strLIZ);
                if (abstractC1172400gVP != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("skip specificPrefetchData, hit prefetch cache, scene: ");
                    sb2.append(scene);
                    sb2.append(", predictId: ");
                    sb2.append(abstractC1172400gVP.LJFF);
                    CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb2));
                    abstractC1172400gVP.LJIILIIL = true;
                    if (!((Boolean) SearchPressDiffAckMissFix.LIZ.getValue()).booleanValue()) {
                        abstractC1172400gVP.LJ();
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("do specificPrefetch, scene: ");
                sb3.append(scene);
                sb3.append(", keyword: ");
                sb3.append(keyword);
                sb3.append(", searchSource: ");
                sb3.append(searchSource);
                CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb3));
                long jLIZ = 1000 * SearchPredictRequestAckTimeoutExperiment.LIZ("specific", searchSource);
                AbstractC1172400gVP<?> abstractC1172400gVPLIZIZ = interfaceC1172230gV8.LIZIZ(searchResultParam, null, fragmentActivity, "specific", null, keyword, searchSource, SystemClock.uptimeMillis() + jLIZ);
                abstractC1172400gVPLIZIZ.LJIILIIL = true;
                if (abstractC1172400gVPLIZIZ.LIZ(jCurrentTimeMillis)) {
                    AbstractC1172400gVP<?> abstractC1172400gVPPut = concurrentHashMap.put(strLIZ, abstractC1172400gVPLIZIZ);
                    if (abstractC1172400gVPPut != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("specificPrefetch overwrite prefetchContext, old predictId: ");
                        sb4.append(abstractC1172400gVPPut.LJFF);
                        CachalotALog.LJII("SearchFeedPrefetcher", StringBuilderCache.release(sb4), null);
                        abstractC1172400gVPPut.LJFF("timeout");
                    }
                    LJI(jLIZ + 1);
                    LJI(60001L);
                    return;
                }
                return;
            }
            CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, currentActivity is null", new Throwable());
            return;
        }
        CachalotALog.LIZJ("SearchFeedPrefetcher", "skip specificPrefetchData, keyword is null or blank", new Throwable());
    }

    public final void LIZLLL(SearchResultParam searchResultParam, C0ZHL c0zhl) {
        FragmentActivity fragmentActivity;
        Throwable th;
        int i;
        Object next;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        long jCurrentTimeMillis = System.currentTimeMillis();
        final String prefetchType = searchResultParam.getPrefetchType();
        String uniquePredictId = searchResultParam.getUniquePredictId();
        String keyword = searchResultParam.getKeyword();
        String searchSource = searchResultParam.getSearchSource();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try predictPrefetch, keyword: ");
        sb.append(keyword);
        sb.append(", searchSource: ");
        sb.append(searchSource);
        sb.append(", moduleContext: ");
        sb.append(c0zhl);
        sb.append(", prefetchType: ");
        sb.append(prefetchType);
        sb.append(", predictId: ");
        sb.append(uniquePredictId);
        CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb));
        if (prefetchType == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skip predictPrefetch, predictType is null, keyword: ");
            sb2.append(keyword);
            CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb2), new Throwable());
            return;
        }
        if (uniquePredictId == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("skip predictPrefetch, predictId is null, keyword: ");
            sb3.append(keyword);
            CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb3), new Throwable());
            return;
        }
        if (keyword != null && !StringsKt__StringsKt.isBlank(keyword)) {
            if (searchSource != null && !StringsKt__StringsKt.isBlank(searchSource)) {
                if (!LIZIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("skip predictPrefetch, settings not enable, keyword: ");
                    sb4.append(keyword);
                    CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb4), null);
                    return;
                }
                if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("skip predictPrefetch, isGuestMode, keyword: ");
                    sb5.append(keyword);
                    CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb5), null);
                    return;
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                    C1172250gVA c1172250gVA = LJII.get(prefetchType);
                    if (c1172250gVA != null) {
                        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
                        if (SystemClock.uptimeMillis() < c1172250gVA.LIZIZ && (c1172250gVA.LIZ.isEmpty() || c1172250gVA.LIZ.contains(searchSource))) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("skip predictPrefetch, hit downgrade, left time: ");
                            sb6.append(c1172250gVA.LIZIZ - SystemClock.uptimeMillis());
                            sb6.append(", predictDowngradeSearchSources: ");
                            sb6.append(c1172250gVA.LIZ);
                            CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb6));
                            return;
                        }
                    }
                    LJ("predictPrefetch");
                    Iterator<T> it = LIZLLL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            th = null;
                            i = 0;
                            if (((InterfaceC1172230gV8) next).LIZ(searchResultParam, c0zhl, fragmentActivity, prefetchType, searchSource)) {
                                break;
                            }
                        } else {
                            th = null;
                            i = 0;
                            next = null;
                            break;
                        }
                    }
                    InterfaceC1172230gV8 interfaceC1172230gV8 = (InterfaceC1172230gV8) next;
                    if (interfaceC1172230gV8 == null) {
                        CachalotALog.LIZJ("SearchFeedPrefetcher", "skip predictPrefetch, no available prefetchStrategy is found", th);
                        return;
                    }
                    if (!(interfaceC1172230gV8 instanceof MixSearchPrefetchStrategy)) {
                        searchResultParam.setDeepThink(i);
                    }
                    String scene = interfaceC1172230gV8.getScene();
                    String strLIZ = LIZ(scene, keyword, searchSource);
                    ConcurrentHashMap<String, AbstractC1172400gVP<?>> concurrentHashMap = LJ;
                    if (concurrentHashMap.get(strLIZ) != null) {
                        CachalotALog.LJ("SearchFeedPrefetcher", "skip predictPrefetch, context of the same keyword and searchSource already exists");
                        return;
                    }
                    Map<String, C1172240gV9> map = LIZJ;
                    C1172240gV9 c1172240gV9 = (C1172240gV9) ((LinkedHashMap) map).get(uniquePredictId);
                    C1172240gV9 c1172240gV92 = new C1172240gV9(System.currentTimeMillis(), prefetchType, keyword, searchSource);
                    map.put(uniquePredictId, c1172240gV92);
                    if (c1172240gV9 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("prev_timestamp", c1172240gV9.LIZ);
                        jSONObject.put("prev_prefetch_type", c1172240gV9.LIZIZ);
                        jSONObject.put("prev_keyword", c1172240gV9.LIZJ);
                        jSONObject.put("prev_search_source", c1172240gV9.LIZLLL);
                        jSONObject.put("cur_timestamp", c1172240gV92.LIZ);
                        jSONObject.put("cur_prefetch_type", c1172240gV92.LIZIZ);
                        jSONObject.put("cur_keyword", c1172240gV92.LIZJ);
                        jSONObject.put("cur_search_source", c1172240gV92.LIZLLL);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("searchPredictIdOverlap, predictId: ");
                        sb7.append(uniquePredictId);
                        CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb7), new Throwable());
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_prefetch_id_overlap", jSONObject, "com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher", "com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher", "checkPredictRecordOverlap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("do predictPrefetch, scene: ");
                    sb8.append(scene);
                    sb8.append(", keyword: ");
                    sb8.append(keyword);
                    sb8.append(", searchSource: ");
                    sb8.append(searchSource);
                    CachalotALog.LJ("SearchFeedPrefetcher", StringBuilderCache.release(sb8));
                    long jLIZ = SearchPredictRequestAckTimeoutExperiment.LIZ(prefetchType, searchSource) * 1000;
                    AbstractC1172400gVP<?> abstractC1172400gVPLIZIZ = interfaceC1172230gV8.LIZIZ(searchResultParam, c0zhl, fragmentActivity, prefetchType, uniquePredictId, keyword, searchSource, SystemClock.uptimeMillis() + jLIZ);
                    Function2<Long, String, Unit> function2 = new Function2<Long, String, Unit>() { // from class: com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher$predictPrefetch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Long l, String str) {
                            long jLongValue = l.longValue();
                            String downgradeSearchSources = str;
                            Intrinsics.checkNotNullParameter(downgradeSearchSources, "downgradeSearchSources");
                            SearchFeedPrefetcher.LJII.put(prefetchType, new C1172250gVA(StringsKt__StringsKt.split$default((CharSequence) downgradeSearchSources, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), SystemClock.uptimeMillis() + (jLongValue * 1000)));
                            return Unit.INSTANCE;
                        }
                    };
                    abstractC1172400gVPLIZIZ.getClass();
                    if (abstractC1172400gVPLIZIZ.LJIILL == null) {
                        abstractC1172400gVPLIZIZ.LJIILL = new ArrayList();
                    }
                    List<Function2<Long, String, Unit>> list = abstractC1172400gVPLIZIZ.LJIILL;
                    if (list != null) {
                        ((ArrayList) list).add(function2);
                    }
                    if (abstractC1172400gVPLIZIZ.LIZ(jCurrentTimeMillis)) {
                        AbstractC1172400gVP<?> abstractC1172400gVPPut = concurrentHashMap.put(strLIZ, abstractC1172400gVPLIZIZ);
                        if (abstractC1172400gVPPut != null) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("predictPrefetch overwrite prefetchContext, old predictId: ");
                            sb9.append(abstractC1172400gVPPut.LJFF);
                            CachalotALog.LJII("SearchFeedPrefetcher", StringBuilderCache.release(sb9), null);
                            abstractC1172400gVPPut.LJFF("timeout");
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append(scene);
                            sb10.append("_sameKeyWord");
                            LJFF(StringBuilderCache.release(sb10), keyword, searchSource, null);
                        }
                        LJI(jLIZ + 1);
                        LJI(60001L);
                        return;
                    }
                    CachalotALog.LIZJ("SearchFeedPrefetcher", "do predict failed, response task is null", null);
                    return;
                }
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("skip predictPrefetch, currentActivity is null, keyword: ");
                sb11.append(keyword);
                CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb11), new Throwable());
                return;
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("skip predictPrefetch, searchSource is ");
            sb12.append(searchSource);
            CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb12), new Throwable());
            return;
        }
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("skip predictPrefetch, keyword is ");
        sb13.append(keyword);
        CachalotALog.LIZJ("SearchFeedPrefetcher", StringBuilderCache.release(sb13), new Throwable());
    }

    public static String LIZ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('#');
        sb.append(str2);
        sb.append('#');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(String str, String str2, String str3, C1172270gVC c1172270gVC) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", str);
        jSONObject.put("keyword", str2);
        jSONObject.put("search_source", str3);
        if (c1172270gVC != null) {
            jSONObject.put("time_cost", c1172270gVC.LIZIZ);
            Iterator<Map.Entry<String, Pair<String, String>>> it = c1172270gVC.LIZ.entrySet().iterator();
            int i = 1;
            do {
                if (it.hasNext()) {
                    Map.Entry<String, Pair<String, String>> next = it.next();
                    jSONObject.put("diff_key_" + i, next.getKey());
                    jSONObject.put("diff_value_" + i, StringsKt___StringsKt.take(next.getValue().toString(), 100));
                    CachalotALog.LJ("SearchFeedPrefetcher", "request cache miss, diffKey: " + next.getKey());
                }
                i++;
            } while (i < 4);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_prefetch_cache_miss", jSONObject, "com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher", "com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher", "reportCacheMiss", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/utils/DiffResult;)V", "0");
    }
}
