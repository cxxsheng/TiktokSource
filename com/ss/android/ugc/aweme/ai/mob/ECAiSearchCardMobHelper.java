package com.ss.android.ugc.aweme.ai.mob;

import X.C1171180gTR;
import X.C890440Ypj;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECAiSearchCardMobHelper {
    public static final ECAiSearchCardMobHelper LIZ = new ECAiSearchCardMobHelper();

    public static ItemMobParam LIZ(C890440Ypj c890440Ypj, SearchAggregateCommodity commodity, int i) {
        ECSearchParam eCSearchParam;
        String str;
        String str2;
        String enterFrom;
        ArrayList arrayList;
        String originAiProductInfo;
        String str3;
        String enterFromSecond;
        float floatScreen;
        SearchResultParam searchResultParam;
        List<String> keywordList;
        SearchResultParam searchResultParam2;
        List<String> keywordList2;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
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
        String searchId = C1171180gTR.LIZIZ(0);
        if (eCSearchParam == null || (enterFrom = eCSearchParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String searchKeyword = commodity.getSearchKeyword();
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
        LogPbBean logPbBean = commodity.getLogPbBean();
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        String imprId = logPbBean.getImprId();
        if (imprId == null) {
            imprId = "";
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
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LIZ = false;
        itemMobParam.LJII = enterFrom;
        if (eCSearchParam == null || (enterFromSecond = eCSearchParam.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        itemMobParam.LJJLIIIJJI = enterFromSecond;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        itemMobParam.LJIIL = searchId;
        itemMobParam.LJIILJJIL = imprId;
        itemMobParam.LJIILL = logPbBean;
        String json = GsonProtectorUtils.toJson(new Gson(), logPbBean);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIILL(json);
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJFF = searchKeyword;
        if (arrayList != null) {
            itemMobParam.LJI = arrayList;
        }
        itemMobParam.LJJJZ = ecomSceneId;
        itemMobParam.LIZLLL = str3;
        itemMobParam.LJ = "ai_search";
        if (str == null) {
            str = "";
        }
        itemMobParam.LJJJJIZL = str;
        if (str2 == null) {
            str2 = "";
        }
        itemMobParam.LJJJJJ = str2;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(74));
        itemMobParam.LJJL = "ecommerce_synthesis";
        if (eCSearchParam != null) {
            floatScreen = eCSearchParam.getFloatScreen();
        } else {
            floatScreen = 0.73f;
        }
        itemMobParam.LJJLIIJ = (int) (floatScreen * 100);
        return itemMobParam;
    }
}
