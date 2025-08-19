package com.ss.android.ugc.aweme.search.common.result;

import X.C0Y5X;
import X.C0YET;
import X.C0YEU;
import X.C1171180gTR;
import X.C889810Yoi;
import X.C890440Ypj;
import X.C898610Z6y;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.utils.ECSearchCardMobHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class ECSearchResultListPresenter$initListViewModel$1$3 extends FunctionReferenceImpl implements Function3<C890440Ypj, SearchAggregateCommodity, Integer, ECSearchMobParam> {
    public ECSearchResultListPresenter$initListViewModel$1$3(Object obj) {
        super(3, obj, ECSearchCardMobHelper.class, "itemMobParam", "itemMobParam(Lcom/ss/android/ugc/aweme/search/common/list/viewmodel/ESCommonListViewModel;Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;I)Lcom/ss/android/ugc/aweme/search/common/bean/ECSearchMobParam;", 0);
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
        String ecomSceneId;
        String aid;
        String enterFromSecond;
        float floatScreen;
        String gid;
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParam;
        List<String> keywordList;
        SearchResultParam searchResultParam2;
        List<String> keywordList2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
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
        String commonCardInfo = p1.getCommonCardInfo();
        if (commonCardInfo != null && Intrinsics.areEqual(commonCardInfo, "live_inner_order_center")) {
            ECSearchHelper.LIZ.getClass();
            if (ECSearchHelper.LJ(eCSearchParam) && C898610Z6y.LIZ) {
                String str3 = C898610Z6y.LIZLLL;
                if (str3 != null) {
                    searchId = str3;
                }
                String str4 = C898610Z6y.LIZJ;
                if (str4 != null) {
                    enterFrom = str4;
                }
            }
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
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(7);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(7);
        if (eCSearchParam != null && (searchEnterParam = eCSearchParam.getSearchEnterParam()) != null) {
            ecomSceneId = searchEnterParam.getEcomSceneId();
        } else {
            ecomSceneId = null;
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
        eCSearchMobParam.setSearchType(7);
        eCSearchMobParam.setSearchTypeStr(strLIZ);
        eCSearchMobParam.setSearchLabel(strLIZ2);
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
