package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchPoiIntermediateSuggestDataAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile SearchPoiIntermediateSuggestDataAbilityFactory LIZJ;
    public final int LIZ = 1;
    public final String LIZIZ = "SearchPoiIntermediateSuggestDataAbility";

    public static SearchPoiIntermediateSuggestDataAbilityFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchPoiIntermediateSuggestDataAbilityFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchPoiIntermediateSuggestDataAbilityFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new SearchIntermediateSuggestDataAbility() { // from class: X.0gOu
            public final String i = "SearchPoiIntermediateSuggestDataAbility";

            @Override // com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateSuggestDataAbility, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return this.i;
            }

            @Override // com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateSuggestDataAbility
            public final void LJIILL(Map<String, Object> performanceMap, C1167880gO7 result) {
                String intermediatePageParams;
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                long j8;
                long j9;
                long j10;
                long j11;
                long j12;
                long j13;
                long j14;
                long j15;
                long j16;
                long j17;
                long j18;
                long j19;
                long j20;
                long j21;
                long j22;
                long j23;
                long j24;
                BaseHttpRequestInfo<?> requestInfo;
                BaseHttpRequestInfo<?> requestInfo2;
                BaseHttpRequestInfo<?> requestInfo3;
                BaseHttpRequestInfo<?> requestInfo4;
                Intrinsics.checkNotNullParameter(performanceMap, "performanceMap");
                Intrinsics.checkNotNullParameter(result, "result");
                SearchEnterParam searchEnterParamLJIILLIIL = LJIILLIIL();
                if (searchEnterParamLJIILLIIL != null) {
                    intermediatePageParams = searchEnterParamLJIILLIIL.getIntermediatePageParams();
                } else {
                    intermediatePageParams = null;
                }
                int i = 0;
                if (intermediatePageParams != null && intermediatePageParams.length() != 0) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C02JM.LIZ(intermediatePageParams);
                    Object obj = linkedHashMap.get("clientTouchStartMagnifyingGlassTime");
                    if (obj != null) {
                        performanceMap.put("clientTouchStartMagnifyingGlassTime", obj);
                    }
                    Object obj2 = linkedHashMap.get("clientTouchEndMagnifyingGlassTime");
                    if (obj2 != null) {
                        performanceMap.put("clientTouchEndMagnifyingGlassTime", obj2);
                    }
                }
                performanceMap.put("clientClickMagnifyingGlassTime", C1168500gP7.LIZIZ(LJIILLIIL()));
                C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
                long j25 = 0;
                if (c1168380gOv != null) {
                    j = c1168380gOv.LJIILIIL;
                } else {
                    j = 0;
                }
                performanceMap.put("clientIntentStartTime", Long.valueOf(j));
                C1168380gOv c1168380gOv2 = C1168440gP1.LIZIZ;
                if (c1168380gOv2 != null) {
                    j2 = c1168380gOv2.LJIILLIIL;
                } else {
                    j2 = 0;
                }
                performanceMap.put("clientActivityStartTime", Long.valueOf(j2));
                C1168380gOv c1168380gOv3 = C1168440gP1.LIZIZ;
                if (c1168380gOv3 != null) {
                    j3 = c1168380gOv3.LJIJ;
                } else {
                    j3 = 0;
                }
                performanceMap.put("clientActivityResumeTime", Long.valueOf(j3));
                C1168380gOv c1168380gOv4 = C1168440gP1.LIZIZ;
                if (c1168380gOv4 != null) {
                    j4 = c1168380gOv4.LJIILJJIL;
                } else {
                    j4 = 0;
                }
                performanceMap.put("clientActivityCreateStartTime", Long.valueOf(j4));
                C1168380gOv c1168380gOv5 = C1168440gP1.LIZIZ;
                if (c1168380gOv5 != null) {
                    j5 = c1168380gOv5.LJIJJ;
                } else {
                    j5 = 0;
                }
                performanceMap.put("clientIntermediateFragmentStartTime", Long.valueOf(j5));
                C1168380gOv c1168380gOv6 = C1168440gP1.LIZIZ;
                if (c1168380gOv6 != null) {
                    j6 = c1168380gOv6.LJIIZILJ;
                } else {
                    j6 = 0;
                }
                performanceMap.put("client_activity_start_cost", Long.valueOf(j6));
                C1168380gOv c1168380gOv7 = C1168440gP1.LIZIZ;
                if (c1168380gOv7 != null) {
                    j7 = c1168380gOv7.LJIJI;
                } else {
                    j7 = 0;
                }
                performanceMap.put("client_activity_resume_cost", Long.valueOf(j7));
                C1168380gOv c1168380gOv8 = C1168440gP1.LIZIZ;
                if (c1168380gOv8 != null) {
                    j8 = c1168380gOv8.LJIILL;
                } else {
                    j8 = 0;
                }
                performanceMap.put("client_activity_create_cost", Long.valueOf(j8));
                C1168380gOv c1168380gOv9 = C1168440gP1.LIZIZ;
                if (c1168380gOv9 != null) {
                    j9 = c1168380gOv9.LJIJJLI;
                } else {
                    j9 = 0;
                }
                performanceMap.put("client_Intermediate_fragment_cost", Long.valueOf(j9));
                C1168380gOv c1168380gOv10 = C1168440gP1.LIZIZ;
                if (c1168380gOv10 != null) {
                    j10 = c1168380gOv10.LJIILJJIL;
                } else {
                    j10 = 0;
                }
                performanceMap.put("clientStartSearchFrameWorkTime", Long.valueOf(j10));
                C1168380gOv c1168380gOv11 = C1168440gP1.LIZIZ;
                if (c1168380gOv11 != null) {
                    j11 = c1168380gOv11.LJIIJJI;
                } else {
                    j11 = 0;
                }
                performanceMap.put("clientFirstFrameTime", Long.valueOf(j11));
                performanceMap.put("clientPlaceholderDrawEndTime", Long.valueOf(SearchAdvanceNetRequestPresenter.LJIIIZ));
                C1168380gOv c1168380gOv12 = C1168440gP1.LIZIZ;
                if (c1168380gOv12 != null) {
                    j12 = c1168380gOv12.LJ;
                } else {
                    j12 = 0;
                }
                performanceMap.put("clientCachalotInitStartTime", Long.valueOf(j12));
                C1168380gOv c1168380gOv13 = C1168440gP1.LIZIZ;
                if (c1168380gOv13 != null) {
                    j13 = c1168380gOv13.LJI;
                } else {
                    j13 = 0;
                }
                performanceMap.put("clientCachalotEngineInitStartTime", Long.valueOf(j13));
                C1168380gOv c1168380gOv14 = C1168440gP1.LIZIZ;
                if (c1168380gOv14 != null) {
                    j14 = c1168380gOv14.LJII;
                } else {
                    j14 = 0;
                }
                performanceMap.put("clientCachalotEngineInitEndTime", Long.valueOf(j14));
                C1168380gOv c1168380gOv15 = C1168440gP1.LIZIZ;
                if (c1168380gOv15 != null) {
                    j15 = c1168380gOv15.LJFF;
                } else {
                    j15 = 0;
                }
                performanceMap.put("clientCachalotInitEndTime", Long.valueOf(j15));
                C1168380gOv c1168380gOv16 = C1168440gP1.LIZIZ;
                if (c1168380gOv16 != null) {
                    j16 = c1168380gOv16.LJFF;
                } else {
                    j16 = 0;
                }
                performanceMap.put("clientFinishSearchFrameWorkTime", Long.valueOf(j16));
                C1168380gOv c1168380gOv17 = C1168440gP1.LIZIZ;
                if (c1168380gOv17 != null) {
                    j17 = c1168380gOv17.LJIIJ;
                } else {
                    j17 = 0;
                }
                performanceMap.put("clientStartLynxContainerTime", Long.valueOf(j17));
                C1168380gOv c1168380gOv18 = C1168440gP1.LIZIZ;
                if (c1168380gOv18 != null) {
                    j18 = c1168380gOv18.LJIIIIZZ;
                } else {
                    j18 = 0;
                }
                performanceMap.put("clientGlobalPropsStartTime", Long.valueOf(j18));
                C1168380gOv c1168380gOv19 = C1168440gP1.LIZIZ;
                if (c1168380gOv19 != null) {
                    j19 = c1168380gOv19.LJIIIZ;
                } else {
                    j19 = 0;
                }
                performanceMap.put("clientGlobalPropsEndTime", Long.valueOf(j19));
                C1168380gOv c1168380gOv20 = C1168440gP1.LIZIZ;
                if (c1168380gOv20 != null) {
                    j20 = c1168380gOv20.LIZIZ;
                } else {
                    j20 = 0;
                }
                performanceMap.put("clientFinishLynxModelTime", Long.valueOf(j20));
                C1168380gOv c1168380gOv21 = C1168440gP1.LIZIZ;
                if (c1168380gOv21 != null) {
                    j21 = c1168380gOv21.LIZJ;
                } else {
                    j21 = 0;
                }
                performanceMap.put("clientFinishKitViewCreateTime", Long.valueOf(j21));
                performanceMap.put("clientFinishLynxContainerTime", Long.valueOf(System.currentTimeMillis()));
                if (Intrinsics.areEqual(result.LIZJ, "sse")) {
                    performanceMap.put("clientStartNetworkTime", Long.valueOf(C1189510gx0.LJIIIZ));
                    performanceMap.put("clientReceiveGSDataTime", Long.valueOf(C1189510gx0.LJIIL));
                } else {
                    SuggestWordResponse suggestWordResponseLIZ = result.LIZ();
                    performanceMap.put("clientStartNetworkTime", Long.valueOf(SearchAdvanceNetRequestPresenter.LIZIZ));
                    if (suggestWordResponseLIZ != null && (requestInfo4 = suggestWordResponseLIZ.getRequestInfo()) != null) {
                        j22 = requestInfo4.requestStart;
                    } else {
                        j22 = 0;
                    }
                    performanceMap.put("networkServerRequestTime", Long.valueOf(j22));
                    if (suggestWordResponseLIZ != null && (requestInfo3 = suggestWordResponseLIZ.getRequestInfo()) != null) {
                        j23 = requestInfo3.requestEnd;
                    } else {
                        j23 = 0;
                    }
                    performanceMap.put("networkServerResponseTime", Long.valueOf(j23));
                    performanceMap.put("clientReceiveGSDataTime", Long.valueOf(SearchAdvanceNetRequestPresenter.LJ));
                    if (suggestWordResponseLIZ != null && (requestInfo2 = suggestWordResponseLIZ.getRequestInfo()) != null) {
                        j24 = requestInfo2.sentByteCount;
                    } else {
                        j24 = 0;
                    }
                    performanceMap.put("networkRequestSize", Long.valueOf(j24));
                    if (suggestWordResponseLIZ != null && (requestInfo = suggestWordResponseLIZ.getRequestInfo()) != null) {
                        j25 = requestInfo.receivedByteCount;
                    }
                    performanceMap.put("networkResponseSize", Long.valueOf(j25));
                }
                performanceMap.put("clientStartRequestParams", Long.valueOf(SearchAdvanceNetRequestPresenter.LIZJ));
                performanceMap.put("clientFinishRequestParams", Long.valueOf(SearchAdvanceNetRequestPresenter.LIZLLL));
                performanceMap.put("clientPostGSDataTime", String.valueOf(System.currentTimeMillis()));
                if (Intrinsics.areEqual(result.LIZJ, "sse")) {
                    i = 2;
                } else if (result.LJ) {
                    i = 1;
                }
                performanceMap.put("networkGSRequestType", Integer.valueOf(i));
            }
        };
    }
}
