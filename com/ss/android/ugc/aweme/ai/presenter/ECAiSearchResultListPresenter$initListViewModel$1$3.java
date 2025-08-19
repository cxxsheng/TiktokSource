package com.ss.android.ugc.aweme.ai.presenter;

import X.C1171180gTR;
import X.C889810Yoi;
import X.C890440Ypj;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ai.mob.ECAiSearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class ECAiSearchResultListPresenter$initListViewModel$1$3 extends FunctionReferenceImpl implements Function3<C890440Ypj, SearchAggregateCommodity, Integer, ECSearchMobParam> {
    public ECAiSearchResultListPresenter$initListViewModel$1$3(Object obj) {
        super(3, obj, ECAiSearchCardMobHelper.class, "itemMobParam", "itemMobParam(Lcom/ss/android/ugc/aweme/search/common/list/viewmodel/ESCommonListViewModel;Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;I)Lcom/ss/android/ugc/aweme/search/common/bean/ECSearchMobParam;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ECSearchMobParam invoke(C890440Ypj c890440Ypj, SearchAggregateCommodity searchAggregateCommodity, Integer num) {
        return invoke(c890440Ypj, searchAggregateCommodity, num.intValue());
    }

    public final ECSearchMobParam invoke(C890440Ypj c890440Ypj, SearchAggregateCommodity p1, int i) {
        ECSearchParam eCSearchParam;
        String str;
        String str2;
        String enterFrom;
        ArrayList arrayList;
        String imprId;
        String originAiProductInfo;
        String str3;
        String aid;
        String enterFromSecond;
        float floatScreen;
        String gid;
        SearchResultParam searchResultParam;
        List<String> keywordList;
        SearchResultParam searchResultParam2;
        List<String> keywordList2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        String ecomSceneId = null;
        if (c890440Ypj != null) {
            eCSearchParam = c890440Ypj.e;
            str = c890440Ypj.g;
            str2 = c890440Ypj.h;
        } else {
            eCSearchParam = null;
            str = null;
            str2 = null;
        }
        String searchId = p1.getCurrentSearchId();
        if (searchId == null) {
            searchId = C1171180gTR.LIZIZ(0);
        }
        if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String searchKeyword = p1.getSearchKeyword();
        if (searchKeyword == null) {
            searchKeyword = "";
        }
        if ((eCSearchParam == null || (searchResultParam2 = eCSearchParam.getSearchResultParam()) == null || (keywordList2 = searchResultParam2.getKeywordList()) == null || keywordList2.size() == 0) && !TextUtils.isEmpty(searchKeyword)) {
            arrayList = new ArrayList();
            arrayList.add(searchKeyword);
        } else if (eCSearchParam != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null && (keywordList = searchResultParam.getKeywordList()) != null) {
            arrayList = new ArrayList(keywordList);
        } else {
            arrayList = null;
        }
        LogPbBean logPbBean = p1.getLogPbBean();
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (eCSearchParam != null) {
            originAiProductInfo = eCSearchParam.getOriginAiProductInfo();
        } else {
            originAiProductInfo = null;
        }
        if (StringExtKt.isNotNullOrEmpty(originAiProductInfo)) {
            str3 = "product_inquiry";
        } else {
            str3 = "normal_search";
        }
        if (eCSearchParam != null) {
            ecomSceneId = eCSearchParam.getEcomSceneId();
        }
        ECSearchMobParam eCSearchMobParam = new ECSearchMobParam();
        eCSearchMobParam.LJII = i;
        LogPbBean logPbBean2 = p1.getLogPbBean();
        if (logPbBean2 == null) {
            logPbBean2 = new LogPbBean();
        }
        eCSearchMobParam.LJFF = logPbBean2;
        eCSearchMobParam.LIZ = searchKeyword;
        if (arrayList != null) {
            eCSearchMobParam.setSearchKeywordList(arrayList);
        }
        ECSearchHelper.LIZ.getClass();
        if (ECSearchHelper.LJ(eCSearchParam)) {
            Commodity commodity = p1.getCommodity();
            if (commodity == null || (gid = commodity.getGid()) == null) {
                gid = "";
            }
            eCSearchMobParam.LJIIJ = gid;
        } else {
            Aweme aweme = p1.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eCSearchMobParam.LJIIJ = aid;
        }
        eCSearchMobParam.setInMixSearch(false);
        eCSearchMobParam.setTabIndex(0);
        String json = GsonProtectorUtils.toJson(new Gson(), p1.getLogPbBean());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        eCSearchMobParam.setLogPbBeanStr(json);
        eCSearchMobParam.setSearchTypeStr(str3);
        eCSearchMobParam.setSearchLabel("ai_search");
        eCSearchMobParam.setEcommerceSubTabName("ecommerce_synthesis");
        eCSearchMobParam.setEcomSceneId(ecomSceneId);
        if (eCSearchParam == null || (enterFromSecond = eCSearchParam.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        eCSearchMobParam.setEnterFromSecond(enterFromSecond);
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        eCSearchMobParam.LIZLLL = searchId;
        if (imprId == null) {
            imprId = "";
        }
        eCSearchMobParam.LJ = imprId;
        p1.getGroupId();
        eCSearchMobParam.LJI = "commodity";
        eCSearchMobParam.LIZJ = enterFrom;
        eCSearchMobParam.LJIIIZ = 0;
        String resultSource = C889810Yoi.LIZ(p1);
        Intrinsics.checkNotNullParameter(resultSource, "resultSource");
        eCSearchMobParam.LJIIJJI = resultSource;
        eCSearchMobParam.LJIILIIL = str2;
        if (str == null) {
            str = "";
        }
        eCSearchMobParam.LJIIL = str;
        if (eCSearchParam != null) {
            floatScreen = eCSearchParam.getFloatScreen();
        } else {
            floatScreen = 0.73f;
        }
        eCSearchMobParam.LJIJI = (int) (floatScreen * 100);
        eCSearchMobParam.LJIJJ = true;
        return eCSearchMobParam;
    }
}
