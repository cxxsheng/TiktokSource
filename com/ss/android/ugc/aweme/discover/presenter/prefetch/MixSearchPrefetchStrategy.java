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
import X.C3183015e;
import X.C867790XuI;
import X.C886210Yiu;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchPredictApi;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartPostFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.hubble.SearchHubbleResultPredictSettings;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.hubble.SearchHybridInfo;
import com.ss.android.ugc.aweme.search.model.hubble.SearchQueryImageInfo;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MixSearchPrefetchStrategy extends AbstractC1172210gV6 {
    public static final MixSearchPrefetchStrategy LIZJ = new MixSearchPrefetchStrategy();
    public static final boolean LIZLLL = ((Boolean) SearchPerformanceHelper.LIZ.getValue()).booleanValue();

    public MixSearchPrefetchStrategy() {
        super("general_search");
    }

    public static final class MixPrefetchContext extends AbstractC1172400gVP<ChunkDataStream<?>> {
        public final C1172120gUx<C1172020gUn> LJIIZILJ;
        public final C1172020gUn LJIJ;

        @Override // X.AbstractC1172400gVP
        public final Task<ChunkDataStream<?>> LIZJ(boolean z) {
            C1172020gUn c1172020gUnLIZIZ;
            String str;
            if (NewGeneralSmartFeatureOpt.LIZ()) {
                ISearchSmartPagingService.Companion.instance().updateGeneralFeature("general");
            } else {
                SearchGeneralPitayaFeatureService.LJ();
            }
            if (NewGeneralSmartPostFeatureOpt.LIZ()) {
                ISearchSmartPostService.LIZ.getClass();
                ISearchSmartPostService.Companion.LIZ().updateGeneralFeature("general");
            }
            if (z) {
                C1172030gUo c1172030gUoLIZIZ = this.LJIJ.LIZIZ(SearchRequestTrigger.PREDICT_DOWNGRADE_RETRY);
                c1172030gUoLIZIZ.LJ = null;
                c1172030gUoLIZIZ.LJFF = null;
                c1172020gUnLIZIZ = c1172030gUoLIZIZ.LIZIZ();
            } else {
                c1172020gUnLIZIZ = this.LJIJ;
            }
            Map<String, String> mapLIZ = this.LJIIZILJ.LIZ(c1172020gUnLIZIZ);
            this.LJIIL = mapLIZ;
            if (NewHubbleHomePageSearchPlan.LIZ()) {
                str = "/aweme/v2/search/multi/query/";
            } else {
                str = "/aweme/v2/search/general/stream/";
            }
            this.LJIIJ = System.currentTimeMillis();
            return SearchNiceRequestTools.LJI(str, mapLIZ, true, new ALambdaS910S0100000_26(this, 66), 8);
        }

        @Override // X.AbstractC1172400gVP
        public final void LIZLLL(long j, String predictId, String ackResult, String searchSource, String str) {
            Intrinsics.checkNotNullParameter(predictId, "predictId");
            Intrinsics.checkNotNullParameter(ackResult, "ackResult");
            Intrinsics.checkNotNullParameter(searchSource, "searchSource");
            String str2 = SearchApi.LIZ;
            try {
                ((SearchPredictApi) SearchApi.LJI().create(SearchPredictApi.class)).searchPredictAckV2(predictId, ackResult, searchSource, str, j);
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchPredictAckV2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw ModelChecker.getCompatibleException(e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MixPrefetchContext(String scene, String keyword, String searchSource, C1172120gUx<C1172020gUn> paramsCollector, C1172020gUn requestParamsEnv, long j, String prefetchType, String str) {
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
        boolean z;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        if (!LIZLLL) {
            CachalotALog.LJ("MixSearchPrefetchStrategy", "skip specificPrefetch, not enableSearchMixFeedChunk");
            return false;
        }
        if (NewHubbleHomePageSearchPlan.LIZ() && SearchHubbleResultPredictSettings.LIZ()) {
            CachalotALog.LJ("MixSearchPrefetchStrategy", "skip hubble scene");
            return false;
        }
        if (C867790XuI.LIZ()) {
            CachalotALog.LJ("MixSearchPrefetchStrategy", "skip ai douyin new framework scene");
            return false;
        }
        String str = searchResultParam.targetTab;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !Intrinsics.areEqual(str, "general")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip specificPrefetch, targetTab is not general, ");
            sb.append(str);
            CachalotALog.LJ("MixSearchPrefetchStrategy", StringBuilderCache.release(sb));
            return false;
        }
        SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
        if (searchEnterParam != null) {
            String targetTabName = searchEnterParam.getTargetTabName();
            if (targetTabName != null && targetTabName.length() != 0 && !Intrinsics.areEqual(targetTabName, "general")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip specificPrefetch, targetTabName is not general, ");
                sb2.append(targetTabName);
                CachalotALog.LJ("MixSearchPrefetchStrategy", StringBuilderCache.release(sb2));
                return false;
            }
            if (searchEnterParam != null && !C1168140gOX.LJIIJJI(searchEnterParam)) {
                CachalotALog.LJ("MixSearchPrefetchStrategy", "skip predictPrefetch, not from normal search");
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:
    
        if (r0.getPrefetchSupportResearch() == true) goto L62;
     */
    @Override // X.InterfaceC1172230gV8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam r8, X.C0ZHL r9, androidx.fragment.app.FragmentActivity r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.prefetch.MixSearchPrefetchStrategy.LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam, X.0ZHL, androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String):boolean");
    }

    @Override // X.InterfaceC1172230gV8
    public final AbstractC1172400gVP<?> LIZIZ(SearchResultParam searchResultParam, C0ZHL c0zhl, FragmentActivity activity, String prefetchType, String str, String keyword, String searchSource, long j) {
        int iBl1;
        SearchHybridInfo searchHybridInfo;
        UrlModel urlModel;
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
        c1172030gUo.LJIILLIIL = "general";
        NewRequestType newRequestType = NewRequestType.FIRST_BRUSH;
        c1172030gUo.LJII = newRequestType;
        c1172030gUo.LJIILJJIL = SearchToken.LIZJ;
        c1172030gUo.LJIILL = Integer.valueOf(C1165780gKj.LIZIZ("general"));
        c1172030gUo.LJIIZILJ = activity;
        c1172030gUo.LIZLLL(keyword);
        c1172030gUo.LJ(searchSource);
        c1172030gUo.LJIJ = searchResultParam;
        c1172030gUo.LJIJI = searchResultParam.getSearchEnterParam();
        c1172030gUo.LJJIJIIJIL = Long.valueOf(System.currentTimeMillis());
        c1172030gUo.LJJJJL = Integer.valueOf(C3183015e.LIZ() ? 1 : 0);
        c1172030gUo.LJIJJ = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, null, "a1128.b9768.c0.d0", "xiaodian.supermarket_pop", 1, null);
        if (str != null) {
            c1172030gUo.LJ = prefetchType;
            c1172030gUo.LJFF = str;
        }
        Lazy<PassThroughParamsHolder> lazy2 = PassThroughParamsHolder.LJII;
        c1172030gUo.LJJII = C1168260gOj.LIZ().LIZLLL("general", newRequestType, searchSource);
        SearchParamsRefactorHelper.LIZ(c1172030gUo, RequestType.REFRESH, c0zhl);
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            c1172030gUo.LJIILIIL = "search_in_hubble_result_page";
            SearchEnterParam searchEnterParam = c1172030gUo.LJIJI;
            if (searchEnterParam != null && (searchHybridInfo = searchEnterParam.getSearchHybridInfo()) != null) {
                if (searchHybridInfo.isDeepThink()) {
                    c1172030gUo.LIZJ(true);
                }
                if (searchHybridInfo.getImageInfo() != null) {
                    SearchQueryImageInfo imageInfo = searchHybridInfo.getImageInfo();
                    if (imageInfo != null) {
                        urlModel = imageInfo.toUrlModel();
                    } else {
                        urlModel = null;
                    }
                    c1172030gUo.LJJIJIIJI = urlModel;
                    c1172030gUo.LIZJ(false);
                }
            }
        }
        C1172020gUn c1172020gUnLIZIZ = c1172030gUo.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do predict, keyword: ");
        sb.append(keyword);
        sb.append(", predictId: ");
        sb.append(str);
        CachalotALog.LJ("MixSearchPrefetchStrategy", StringBuilderCache.release(sb));
        return new MixPrefetchContext(this.LIZ, keyword, searchSource, this.LIZIZ, c1172020gUnLIZIZ, j, prefetchType, str);
    }
}
