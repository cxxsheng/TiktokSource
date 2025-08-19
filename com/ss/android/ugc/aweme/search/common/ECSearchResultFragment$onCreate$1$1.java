package com.ss.android.ugc.aweme.search.common;

import X.C1171180gTR;
import X.C895310Yxa;
import X.C901840ZJj;
import Y.AContinuationS307S0200000_21;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public /* synthetic */ class ECSearchResultFragment$onCreate$1$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public ECSearchResultFragment$onCreate$1$1(Object obj) {
        super(1, obj, ECSearchResultFragment.class, "requestRealTimePush", "requestRealTimePush(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject jSONObject) {
        int i;
        String str;
        SearchResultParam searchResultParam;
        ECSearchResultFragment eCSearchResultFragment = (ECSearchResultFragment) this.receiver;
        if (Intrinsics.areEqual(eCSearchResultFragment.getTabType(), "goods")) {
            RealTimePushTriggerInfo realTimePushTriggerInfo = new RealTimePushTriggerInfo();
            C901840ZJj c901840ZJj = eCSearchResultFragment.B;
            if (c901840ZJj != null) {
                i = c901840ZJj.h;
            } else {
                i = -1;
            }
            realTimePushTriggerInfo.LIZ(i);
            C901840ZJj c901840ZJj2 = eCSearchResultFragment.B;
            String str2 = "";
            String str3 = null;
            if (c901840ZJj2 != null) {
                str = c901840ZJj2.j;
                if (str == null) {
                    str = "";
                }
            } else {
                str = null;
            }
            realTimePushTriggerInfo.LIZJ(str);
            realTimePushTriggerInfo.setPtyAlgInfo(jSONObject);
            C901840ZJj c901840ZJj3 = eCSearchResultFragment.B;
            if (c901840ZJj3 != null && (str3 = c901840ZJj3.k) == null) {
                str3 = "";
            }
            realTimePushTriggerInfo.LIZIZ(str3);
            ECSearchParam eCSearchParamAV = eCSearchResultFragment.AV();
            ECSearchRequestParam eCSearchRequestParam = eCSearchResultFragment.FV().f3009m;
            SearchCommodityAggregateResponse searchCommodityAggregateResponse = eCSearchResultFragment.FV().p;
            if (searchCommodityAggregateResponse != null && eCSearchRequestParam != null && eCSearchParamAV != null && (searchResultParam = eCSearchParamAV.getSearchResultParam()) != null) {
                searchResultParam.setEcomSearchPassThrough(searchCommodityAggregateResponse.LJJZZIII());
                searchResultParam.setEcomSearchAllPassThrough(searchCommodityAggregateResponse.LJJZZI());
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZ = C895310Yxa.LIZ();
                int i2 = eCSearchRequestParam.cursor;
                String str4 = eCSearchRequestParam.keyword;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = eCSearchRequestParam.searchSource;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = eCSearchRequestParam.enterFrom;
                if (str6 == null) {
                    str6 = "";
                }
                String strLIZIZ = C1171180gTR.LIZIZ(0);
                int i3 = eCSearchRequestParam.correctType;
                String str7 = eCSearchRequestParam.searchChannel;
                String str8 = eCSearchRequestParam.enterFromSecond;
                String str9 = eCSearchRequestParam.clientEngineExtra;
                if (str9 != null) {
                    str2 = str9;
                }
                Task<SearchCommodityAggregateResponse> taskLIZLLL = ecommerceServiceLIZ.LJ(searchResultParam, i2, 1, str4, str5, str6, strLIZIZ, i3, str7, str8, "result_page", str2, null, eCSearchRequestParam.shownCount, eCSearchRequestParam.format, 1, realTimePushTriggerInfo, null, null, null, null, null, null, null, false, 0).LIZLLL();
                if (taskLIZLLL != null) {
                    taskLIZLLL.continueWith(new AContinuationS307S0200000_21(eCSearchResultFragment, eCSearchRequestParam, 5));
                }
            }
        }
    }
}
