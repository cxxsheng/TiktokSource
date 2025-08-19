package com.ss.android.ugc.aweme.discover.presenter.prefetch;

import X.AbstractC1172210gV6;
import X.AbstractC1172400gVP;
import X.C0ZHL;
import X.C1165780gKj;
import X.C1168140gOX;
import X.C1168260gOj;
import X.C1172020gUn;
import X.C1172030gUo;
import X.C1172120gUx;
import X.C1172270gVC;
import X.C1172410gVQ;
import X.C3139013m;
import X.C886210Yiu;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.press.SearchPoiLooseCompareParamsListSettings;
import com.ss.android.ugc.aweme.discover.absettings.press.SearchPoiParamsCompareEnable;
import com.ss.android.ugc.aweme.discover.absettings.press.SearchPoiStrictCompareParamsListSettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchPredictApi;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPoiIdaptPredictExpireTimeExperiment;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PoiSearchPrefetchStrategy extends AbstractC1172210gV6 {
    public static String LIZLLL;
    public static final String LJFF;
    public static final PoiSearchPrefetchStrategy LIZJ = new PoiSearchPrefetchStrategy();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(210));

    public PoiSearchPrefetchStrategy() {
        super("poi");
    }

    static {
        String businessName;
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfigLIZ = SearchGrouponSmartPredictConfigExp.LIZ();
        if (searchGrouponSmartPredictConfigLIZ == null || (businessName = searchGrouponSmartPredictConfigLIZ.getBusinessName()) == null) {
            businessName = "groupon_tab_search_predict";
        }
        LJFF = businessName;
    }

    public static boolean LIZLLL(SearchResultParam searchResultParam) {
        String targetTabName;
        if (!Intrinsics.areEqual(searchResultParam.targetTab, "poi")) {
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            if (searchEnterParam != null) {
                targetTabName = searchEnterParam.getTargetTabName();
            } else {
                targetTabName = null;
            }
            if (!Intrinsics.areEqual(targetTabName, "poi")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final class PoiPrefetchContext extends AbstractC1172400gVP<ChunkDataStream<?>> {
        public final C1172120gUx<C1172020gUn> LJIIZILJ;
        public final C1172020gUn LJIJ;

        /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
        @Override // X.AbstractC1172400gVP
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<?>> LIZJ(boolean r6) {
            /*
                r5 = this;
                com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy r0 = com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy.LIZJ
                r0.getClass()
                java.lang.String r1 = com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy.LIZLLL
                r3 = 0
                if (r1 != 0) goto L8f
                java.util.List r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings.LIZIZ()
                java.util.Iterator r4 = r0.iterator()
            L12:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L8d
                java.lang.Object r2 = r4.next()
                r0 = r2
                X.0ZHR r0 = (X.C0ZHR) r0
                java.lang.String r1 = r0.LJI()
                java.lang.String r0 = "poi"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L12
            L2b:
                X.0ZHR r2 = (X.C0ZHR) r2
                if (r2 == 0) goto L8b
                java.util.List r0 = r2.LJIIIIZZ()
                if (r0 == 0) goto L8b
                java.util.Iterator r4 = r0.iterator()
            L39:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L89
                java.lang.Object r2 = r4.next()
                r0 = r2
                com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig$RegisterModuleConfig r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig.RegisterModuleConfig) r0
                java.lang.String r1 = r0.getModuleType()
                java.lang.String r0 = "network"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L39
            L52:
                com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig$RegisterModuleConfig r2 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig.RegisterModuleConfig) r2
                if (r2 == 0) goto L8b
                java.lang.Object r1 = r2.getModuleConfig()
            L5a:
                boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig
                if (r0 == 0) goto L70
                com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig r1 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig) r1
                java.lang.String r1 = r1.getStreamPath()
            L64:
                com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy.LIZLLL = r1
                if (r1 != 0) goto L8f
                java.lang.String r1 = "PoiSearchPrefetchStrategy"
                java.lang.String r0 = "prefetch doCall failed, path is null"
                com.ss.ugc.android.cachalot.core.util.CachalotALog.LIZJ(r1, r0, r3)
                return r3
            L70:
                boolean r0 = r1 instanceof com.google.gson.internal.LinkedTreeMap
                if (r0 == 0) goto L87
                com.google.gson.internal.LinkedTreeMap r1 = (com.google.gson.internal.LinkedTreeMap) r1
                if (r1 == 0) goto L85
                java.lang.String r0 = "stream_path"
                java.lang.Object r1 = r1.get(r0)
            L7e:
                boolean r0 = r1 instanceof java.lang.String
                if (r0 == 0) goto L87
                java.lang.String r1 = (java.lang.String) r1
                goto L64
            L85:
                r1 = r3
                goto L7e
            L87:
                r1 = r3
                goto L64
            L89:
                r2 = r3
                goto L52
            L8b:
                r1 = r3
                goto L5a
            L8d:
                r2 = r3
                goto L2b
            L8f:
                if (r6 == 0) goto Lbe
                X.0gUn r2 = r5.LJIJ
                com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger.PREDICT_DOWNGRADE_RETRY
                X.0gUo r0 = r2.LIZIZ(r0)
                r0.LJ = r3
                r0.LJFF = r3
                X.0gUn r2 = r0.LIZIZ()
            La1:
                X.0gUx<X.0gUn> r0 = r5.LJIIZILJ
                java.util.Map r4 = r0.LIZ(r2)
                r5.LJIIL = r4
                long r2 = java.lang.System.currentTimeMillis()
                r5.LJIIJ = r2
                kotlin.jvm.internal.ALambdaS910S0100000_26 r3 = new kotlin.jvm.internal.ALambdaS910S0100000_26
                r0 = 67
                r3.<init>(r5, r0)
                r2 = 8
                r0 = 1
                bolts.Task r0 = com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools.LJI(r1, r4, r0, r3, r2)
                return r0
            Lbe:
                X.0gUn r2 = r5.LJIJ
                goto La1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy.PoiPrefetchContext.LIZJ(boolean):bolts.Task");
        }

        @Override // X.AbstractC1172400gVP
        public final C1172270gVC LIZIZ(Map<String, String> params) throws JSONException {
            int i;
            int length;
            int length2;
            String string;
            Intrinsics.checkNotNullParameter(params, "params");
            if (!((Boolean) SearchPoiParamsCompareEnable.LIZ.getValue()).booleanValue()) {
                return super.LIZIZ(params);
            }
            Map<String, String> mapEmptyMap = this.LJIIL;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1172410gVQ c1172410gVQ = new C1172410gVQ();
            Set setUnion = CollectionsKt___CollectionsKt.union(params.keySet(), mapEmptyMap.keySet());
            ArrayList arrayList = new ArrayList();
            Iterator it = setUnion.iterator();
            while (true) {
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                String[] strArr = SearchPoiLooseCompareParamsListSettings.LIZ;
                if (str != null && str.length() != 0) {
                    Lazy lazy = SearchPoiLooseCompareParamsListSettings.LIZIZ;
                    if (((List) lazy.getValue()).isEmpty() || (true ^ ((List) lazy.getValue()).contains(str))) {
                    }
                }
                arrayList.add(next);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                try {
                    String str3 = params.get(str2);
                    if (str3 != null) {
                        string = str3.toString();
                    } else {
                        string = null;
                    }
                    c1172410gVQ.LIZIZ(str2, string, mapEmptyMap.get(str2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.pre3.poi157", "loo3pch", "java/lang/Exception", ProfileManager.VERSION);
                    CachalotALog.LIZJ("PoiSearchPrefetchStrategy", "diffStrError", e);
                }
            }
            C1172270gVC c1172270gVCLIZ = c1172410gVQ.LIZ();
            JSONObject jSONObject = new JSONObject();
            if (Intrinsics.areEqual(mapEmptyMap.get("client_prefetch_type"), "press")) {
                jSONObject.put("prefetch_type", "press");
            } else {
                jSONObject.put("prefetch_type", "specific");
            }
            jSONObject.put("tab_type", params.get("nice_search_type"));
            jSONObject.put("keyword", params.get("keyword"));
            jSONObject.put("search_source", params.get("search_source"));
            jSONObject.put("time_cost", c1172270gVCLIZ.LIZIZ);
            if (!c1172270gVCLIZ.LIZ.isEmpty()) {
                jSONObject.put("has_diff", ProfileManager.VERSION);
                Iterator<Map.Entry<String, Pair<String, String>>> it3 = c1172270gVCLIZ.LIZ.entrySet().iterator();
                do {
                    if (it3.hasNext()) {
                        Map.Entry<String, Pair<String, String>> next2 = it3.next();
                        jSONObject.put("diff_key_" + i, next2.getKey());
                        jSONObject.put("diff_left_value_" + i, StringsKt___StringsKt.take(next2.getValue().getFirst(), 100));
                        jSONObject.put("diff_right_value_" + i, StringsKt___StringsKt.take(next2.getValue().getSecond(), 100));
                        CachalotALog.LJ("PoiSearchPrefetchStrategy", "diff_key_" + i + ": " + next2.getKey() + " , diff_value_" + i + ": " + next2.getValue());
                    }
                    i++;
                } while (i < 6);
            } else {
                jSONObject.put("has_diff", "0");
            }
            CachalotALog.LJ("PoiSearchPrefetchStrategy", "search_params_diff: " + jSONObject);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_params_loose_check_diff", jSONObject, "com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy", "com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy$PoiPrefetchContext", "looseParamsCheck", "(Ljava/util/Map;)V", "0");
            Map<String, String> mapEmptyMap2 = this.LJIIL;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            C1172410gVQ c1172410gVQ2 = new C1172410gVQ();
            for (String str4 : (List) SearchPoiStrictCompareParamsListSettings.LIZIZ.getValue()) {
                if (Intrinsics.areEqual(str4, "life_groupon_track_param")) {
                    String str5 = params.get(str4);
                    if (str5 != null) {
                        length = str5.length();
                    } else {
                        length = 0;
                    }
                    String str6 = mapEmptyMap2.get(str4);
                    if (str6 != null) {
                        length2 = str6.length();
                    } else {
                        length2 = 0;
                    }
                    if (Math.min(length, length2) <= 2) {
                        c1172410gVQ2.LIZIZ(str4, params.get(str4), mapEmptyMap2.get(str4));
                    }
                } else {
                    c1172410gVQ2.LIZIZ(str4, params.get(str4), mapEmptyMap2.get(str4));
                }
            }
            return c1172410gVQ2.LIZ();
        }

        @Override // X.AbstractC1172400gVP
        public final void LIZLLL(long j, String predictId, String ackResult, String searchSource, String str) {
            Intrinsics.checkNotNullParameter(predictId, "predictId");
            Intrinsics.checkNotNullParameter(ackResult, "ackResult");
            Intrinsics.checkNotNullParameter(searchSource, "searchSource");
            if (Intrinsics.areEqual(this.LJ, "smart")) {
                if (Intrinsics.areEqual(ackResult, "cancel")) {
                    PoiSearchPrefetchStrategy.LIZJ.getClass();
                    ((ISearchSmartMobService) PoiSearchPrefetchStrategy.LJ.getValue()).LIZ(0, PoiSearchPrefetchStrategy.LJFF, "poi_groupon_result_prefetch", str);
                } else if (Intrinsics.areEqual(ackResult, "hit")) {
                    PoiSearchPrefetchStrategy.LIZJ.getClass();
                    ((ISearchSmartMobService) PoiSearchPrefetchStrategy.LJ.getValue()).LIZ(1, PoiSearchPrefetchStrategy.LJFF, "poi_groupon_result_prefetch", null);
                }
            }
            String str2 = SearchApi.LIZ;
            try {
                ((SearchPredictApi) SearchApi.LJI().create(SearchPredictApi.class)).searchPoiPredictAckV2(predictId, ackResult, searchSource, str, j);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchPoiPredictAckV2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiPrefetchContext(String scene, String keyword, String searchSource, C1172120gUx<C1172020gUn> paramsCollector, C1172020gUn requestParamsEnv, long j, String prefetchType, String str) {
            super(j, scene, keyword, searchSource, prefetchType, str);
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(searchSource, "searchSource");
            Intrinsics.checkNotNullParameter(paramsCollector, "paramsCollector");
            Intrinsics.checkNotNullParameter(requestParamsEnv, "requestParamsEnv");
            Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
            this.LJIIZILJ = paramsCollector;
            this.LJIJ = requestParamsEnv;
        }
    }

    @Override // X.InterfaceC1172230gV8
    public final boolean LIZJ(SearchResultParam searchResultParam, FragmentActivity activity, String searchSource) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        if (C1168140gOX.LJJI(searchResultParam.getSearchEnterParam())) {
            CachalotALog.LJ("PoiSearchPrefetchStrategy", "skip specificPrefetch, getword page not allow press");
            return false;
        }
        if (!C1168140gOX.LJIILJJIL(searchResultParam.getSearchEnterParam()) && !LIZLLL(searchResultParam)) {
            CachalotALog.LJ("PoiSearchPrefetchStrategy", "skip specificPrefetch, not target poi search");
            return false;
        }
        if (!C3139013m.LIZ("poi")) {
            CachalotALog.LJ("PoiSearchPrefetchStrategy", "skip specificPrefetch, settings not enable");
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.hasTabSearchFragmentCreated.get(r4), java.lang.Boolean.TRUE) != false) goto L65;
     */
    @Override // X.InterfaceC1172230gV8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam r8, X.C0ZHL r9, androidx.fragment.app.FragmentActivity r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchPrefetchStrategy.LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam, X.0ZHL, androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String):boolean");
    }

    @Override // X.InterfaceC1172230gV8
    public final AbstractC1172400gVP<?> LIZIZ(SearchResultParam searchResultParam, C0ZHL c0zhl, FragmentActivity activity, String prefetchType, String str, String keyword, String searchSource, long j) {
        int iBl1;
        Map<String, String> lifeLogicExtra;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.PREFETCH);
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(activity);
        if (multiColumnViewModelLIZIZ != null) {
            iBl1 = multiColumnViewModelLIZIZ.bl1();
        } else {
            iBl1 = 0;
        }
        searchResultParam.setDoubleColumnMode(iBl1);
        if (multiColumnViewModelLIZIZ != null) {
            MultiColumnViewModel.cl1();
        }
        searchResultParam.setDoubleColumnModeScene("");
        c1172030gUo.LJIILLIIL = "poi";
        NewRequestType newRequestType = NewRequestType.FIRST_BRUSH;
        c1172030gUo.LJII = newRequestType;
        c1172030gUo.LJIILJJIL = SearchToken.LIZJ;
        c1172030gUo.LJIILL = Integer.valueOf(C1165780gKj.LIZIZ("poi"));
        c1172030gUo.LJIIZILJ = activity;
        c1172030gUo.LIZLLL(keyword);
        c1172030gUo.LJ(searchSource);
        c1172030gUo.LJIJ = searchResultParam;
        c1172030gUo.LJIJI = searchResultParam.getSearchEnterParam();
        if (str != null) {
            c1172030gUo.LJ = prefetchType;
            c1172030gUo.LJFF = str;
        }
        Lazy<PassThroughParamsHolder> lazy2 = PassThroughParamsHolder.LJII;
        c1172030gUo.LJJII = C1168260gOj.LIZ().LIZLLL("poi", newRequestType, searchSource);
        String str2 = null;
        if (((Boolean) PoiSearchSecondPredictEnableExperiment.LIZ.getValue()).booleanValue()) {
            SearchParamsRefactorHelper.LIZ(c1172030gUo, RequestType.REFRESH, c0zhl);
        } else {
            SearchParamsRefactorHelper.LIZ(c1172030gUo, RequestType.REFRESH, null);
        }
        C1172020gUn c1172020gUnLIZIZ = c1172030gUo.LIZIZ();
        SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
        if (searchEnterParam != null && (lifeLogicExtra = searchEnterParam.getLifeLogicExtra()) != null) {
            str2 = lifeLogicExtra.get("search_scene");
        }
        if (Intrinsics.areEqual(str2, "searchbar_to_fullpage_search")) {
            ((Number) SearchPoiIdaptPredictExpireTimeExperiment.LIZ.getValue()).longValue();
        }
        return new PoiPrefetchContext(this.LIZ, keyword, searchSource, this.LIZIZ, c1172020gUnLIZIZ, j, prefetchType, str);
    }
}
