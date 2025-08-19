package com.ss.android.ugc.aweme.discover.commodity;

import X.C0ZJR;
import X.C0ZK9;
import X.C895310Yxa;
import X.C901840ZJj;
import Y.AContinuationS670S0100000_21;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public /* synthetic */ class SearchGridCommodityFragment$initPresenter$2$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public SearchGridCommodityFragment$initPresenter$2$1(Object obj) {
        super(1, obj, SearchGridCommodityFragment.class, "requestRealTimePush", "requestRealTimePush(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject jSONObject) {
        int i;
        String str;
        String str2;
        String enterFromSecond;
        int i2;
        String format;
        UIInfoStatus uIInfoStatusLw;
        String clientEngineExtra;
        String strLJJZZI;
        String strLJJZZIII;
        SearchGridCommodityFragment searchGridCommodityFragment = (SearchGridCommodityFragment) this.receiver;
        if (searchGridCommodityFragment.MW(true)) {
            RealTimePushTriggerInfo realTimePushTriggerInfo = new RealTimePushTriggerInfo();
            C901840ZJj c901840ZJj = searchGridCommodityFragment.L4;
            if (c901840ZJj != null) {
                i = c901840ZJj.h;
            } else {
                i = -1;
            }
            realTimePushTriggerInfo.LIZ(i);
            C901840ZJj c901840ZJj2 = searchGridCommodityFragment.L4;
            String str3 = "";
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
            C901840ZJj c901840ZJj3 = searchGridCommodityFragment.L4;
            if (c901840ZJj3 != null) {
                str2 = c901840ZJj3.k;
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = null;
            }
            realTimePushTriggerInfo.LIZIZ(str2);
            C0ZJR c0zjrFX = searchGridCommodityFragment.fX();
            if (c0zjrFX != null) {
                SearchResultParam searchResultParam = c0zjrFX.b;
                if (searchResultParam != null) {
                    SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) c0zjrFX.mData;
                    if (searchCommodityAggregateResponse != null) {
                        strLJJZZIII = searchCommodityAggregateResponse.LJJZZIII();
                    } else {
                        strLJJZZIII = null;
                    }
                    searchResultParam.setEcomSearchPassThrough(strLJJZZIII);
                }
                SearchResultParam searchResultParam2 = c0zjrFX.b;
                if (searchResultParam2 != null) {
                    SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = (SearchCommodityAggregateResponse) c0zjrFX.mData;
                    if (searchCommodityAggregateResponse2 != null) {
                        strLJJZZI = searchCommodityAggregateResponse2.LJJZZI();
                    } else {
                        strLJJZZI = null;
                    }
                    searchResultParam2.setEcomSearchAllPassThrough(strLJJZZI);
                }
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZ = C895310Yxa.LIZ();
                SearchResultParam searchResultParam3 = c0zjrFX.b;
                int cursor = ((SearchCommodityAggregateResponse) c0zjrFX.mData).getCursor();
                String strLJIL = c0zjrFX.LJIL();
                String str4 = c0zjrFX.i;
                String strLJJ = c0zjrFX.LJJ();
                String strLJJI = c0zjrFX.LJJI();
                String str5 = c0zjrFX.q;
                SearchEnterParam searchEnterParam = c0zjrFX.l;
                if (searchEnterParam != null) {
                    enterFromSecond = searchEnterParam.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                SearchResultParam searchResultParam4 = c0zjrFX.b;
                if (searchResultParam4 != null && (clientEngineExtra = searchResultParam4.getClientEngineExtra()) != null) {
                    str3 = clientEngineExtra;
                }
                GlobalDoodleConfig globalDoodleConfig = c0zjrFX.e;
                if (globalDoodleConfig != null) {
                    i2 = globalDoodleConfig.shownCount;
                } else {
                    i2 = 0;
                }
                C0ZK9 c0zk9 = c0zjrFX.f2661m;
                if (c0zk9 != null && (uIInfoStatusLw = c0zk9.Lw()) != null) {
                    format = uIInfoStatusLw.getFormat();
                } else {
                    format = null;
                }
                Task<SearchCommodityAggregateResponse> taskLIZLLL = ecommerceServiceLIZ.LJ(searchResultParam3, cursor, 1, strLJIL, str4, strLJJ, strLJJI, 1, str5, enterFromSecond, "result_page", str3, null, i2, format, 1, realTimePushTriggerInfo, null, null, null, null, null, null, null, false, 0).LIZLLL();
                if (taskLIZLLL != null) {
                    taskLIZLLL.continueWith(new AContinuationS670S0100000_21(c0zjrFX, 1));
                }
            }
        }
    }
}
