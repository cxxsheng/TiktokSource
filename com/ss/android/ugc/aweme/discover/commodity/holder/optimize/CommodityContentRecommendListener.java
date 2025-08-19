package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C0YJ4;
import X.C0YJS;
import X.C0YKD;
import X.C0YL5;
import X.C0YNF;
import X.C0Z1B;
import X.C1176270gbe;
import X.C1178790gfi;
import X.C1178840gfn;
import X.C1B0H;
import X.C875510YGc;
import X.C877210YMq;
import X.InterfaceC869950Xxm;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.ICommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import com.ss.android.ugc.aweme.discover.model.CommonInfoCommonProp;
import com.ss.android.ugc.aweme.discover.model.CommonProp;
import com.ss.android.ugc.aweme.discover.model.IconRecommendendArea;
import com.ss.android.ugc.aweme.discover.model.LogInfo;
import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.RegionInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchWord;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.common.utils.CommonSearchHelper;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ClickProductRankingEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SchemaReportMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowBiddingInformationMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShowProductRankingEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.EcomSearchEntranceInfoSettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class CommodityContentRecommendListener implements ICommodityContentRecommendListener {
    public final Context LIZ;
    public final ISearchCommodityMobHelper LIZIZ;
    public final AbsSearchViewHolder LIZJ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZLLL;
    public final String LJ;
    public SearchAggregateCommodity LJFF;
    public SearchResultParam LJI;
    public final C0YKD LJII;
    public final C1178840gfn LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final String LJIILJJIL() {
        Commodity commodity;
        MarketRecommendInfo marketInfo;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (marketInfo = commodity.getMarketInfo()) != null && (tokenType = marketInfo.getTokenType()) != null) {
            if (Intrinsics.areEqual(tokenType, "good_supermarket_pop") || Intrinsics.areEqual(tokenType, "good_supermarket_retail")) {
                return tokenType;
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void onIconRecommendAreaShopShow() {
        ICommodityContentRecommendListener.DefaultImpls.onIconRecommendAreaShopShow(this);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LJ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        this.LJII.LJII(Boolean.TRUE, btmSDK.createReportParams("c6098.d717083", pageFinderVia)).post();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LJFF() {
        String gid;
        String str;
        String strRelease;
        Commodity commodity;
        C0YL5 c0yl5 = (C0YL5) this.LJIIJ.getValue();
        c0yl5.getClass();
        ShowBiddingInformationMobEvent showBiddingInformationMobEvent = new ShowBiddingInformationMobEvent();
        SearchAggregateCommodity searchAggregateCommodity = c0yl5.b;
        String str2 = "";
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (gid = commodity.getGid()) == null) {
            gid = "";
        }
        boolean zLJFF = CommonSearchHelper.LJFF(c0yl5.LJJJIL().LJII);
        showBiddingInformationMobEvent.LJJI("product_id", gid);
        ItemMobParam itemMobParamLJJJIL = c0yl5.LJJJIL();
        if (zLJFF) {
            str = itemMobParamLJJJIL.LJJLIIIJJI;
        } else {
            str = itemMobParamLJJJIL.LJII;
        }
        showBiddingInformationMobEvent.LJJI("source_page", str);
        if (zLJFF) {
            strRelease = CommonSearchHelper.LIZIZ(c0yl5.LJJJIL().LJII);
        } else {
            String str3 = c0yl5.LJJJIL().LJII;
            String str4 = c0yl5.LJJJIL().LJJIIZI;
            if (str3 == null) {
                str3 = "";
            }
            if (str4 != null) {
                str2 = str4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append('_');
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        showBiddingInformationMobEvent.LJJI("entrance_location", strRelease);
        showBiddingInformationMobEvent.post();
    }

    public final JSONObject LJIILIIL() throws JSONException {
        boolean z;
        String str = this.LIZJ.LJJJIL().LJIIL;
        String strLJIIIIZZ = C0YNF.LJIIIIZZ(this.LJFF);
        String strLIZLLL = C0YNF.LIZLLL(this.LIZ);
        String strLIZIZ = C0YNF.LIZIZ(this.LJFF);
        SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
        boolean z2 = false;
        if (!C0YNF.LJIIZILJ(searchAggregateCommodity) && !C0YNF.LJIJJ(searchAggregateCommodity) && !C0YNF.LJIILLIIL(searchAggregateCommodity)) {
            z = false;
        } else {
            z = true;
        }
        JSONObject jSONObjectLIZ = C0YJS.LIZ(null, str, null, strLJIIIIZZ, null, strLIZLLL, ProfileManager.VERSION, null, strLIZIZ, String.valueOf(z), 405);
        try {
            if (LJIILJJIL().length() > 0) {
                z2 = true;
            }
            if (z2) {
                jSONObjectLIZ.putOpt("is_search_supermarket", ProfileManager.VERSION);
                return jSONObjectLIZ;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.com106", "geseap", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("CommodityContentRecommendListener", e.toString());
        }
        return jSONObjectLIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LJ() {
        String commodityId;
        Commodity commodity;
        String name;
        Commodity commodity2;
        Commodity commodity3;
        ProductRecommendInfo recommendInfo;
        CommonInfo commonInfo;
        CommonInfoCommonProp commonProp;
        Map<String, Object> logInfo;
        C1178840gfn c1178840gfn = this.LJIIIIZZ;
        c1178840gfn.getClass();
        ShowProductRankingEntranceMobEvent showProductRankingEntranceMobEvent = new ShowProductRankingEntranceMobEvent();
        SearchAggregateCommodity searchAggregateCommodity = c1178840gfn.b;
        if (searchAggregateCommodity != null && (commodity3 = searchAggregateCommodity.getCommodity()) != null && (recommendInfo = commodity3.getRecommendInfo()) != null && (commonInfo = recommendInfo.getCommonInfo()) != null && (commonProp = commonInfo.getCommonProp()) != null && (logInfo = commonProp.getLogInfo()) != null) {
            for (Map.Entry<String, Object> entry : logInfo.entrySet()) {
                showProductRankingEntranceMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
            }
        }
        showProductRankingEntranceMobEvent.LJJI("EVENT_ORIGIN_FEATURE", "TEMAI");
        Intrinsics.checkNotNull(showProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
        SearchAggregateCommodity searchAggregateCommodity2 = c1178840gfn.b;
        String str = "";
        if (searchAggregateCommodity2 == null || (commodity2 = searchAggregateCommodity2.getCommodity()) == null || (commodityId = commodity2.getCommodityId()) == null) {
            commodityId = "";
        }
        showProductRankingEntranceMobEvent.LJJI("product_id", commodityId);
        Intrinsics.checkNotNull(showProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
        showProductRankingEntranceMobEvent.LJJI("page_name", "search");
        Intrinsics.checkNotNull(showProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
        showProductRankingEntranceMobEvent.LJJIJIIJI(c1178840gfn.LJJJIL().LJII);
        SearchAggregateCommodity searchAggregateCommodity3 = c1178840gfn.b;
        if (searchAggregateCommodity3 != null && (commodity = searchAggregateCommodity3.getCommodity()) != null && (name = commodity.getName()) != null) {
            str = name;
        }
        showProductRankingEntranceMobEvent.LJJI(MiPushMessage.KEY_TITLE, str);
        Intrinsics.checkNotNull(showProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
        showProductRankingEntranceMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void LIZIZ(MarketRecommendInfo marketInfo) {
        Intrinsics.checkNotNullParameter(marketInfo, "marketInfo");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void LJII(List<String> list) {
        this.LIZIZ.x0(list);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void LJIIJ(List<String> list) {
        this.LIZIZ.Q0(list);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LIZLLL(ShopInfo shopInfo) {
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        this.LJII.LJI(shopInfo).post();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LJIIIIZZ(ShopInfo shopInfo) {
        String str;
        PageFinder pageFinderVia;
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        if (shopInfo.getJumpType() == 2) {
            this.LJII.LJI(shopInfo).post();
            return;
        }
        if (Intrinsics.areEqual(LJIILJJIL(), "good_supermarket_retail")) {
            str = "c22851.d61360";
        } else {
            str = "c6098.d52246";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String str2 = this.LJ;
        if (str2 != null && str2.length() != 0) {
            pageFinderVia = PageFinder.via(this.LJ);
        } else {
            pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        this.LJII.LJII(null, btmSDK.createReportParams(str, pageFinderVia)).post();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LJIIIZ(ShopInfo shopInfo) {
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.LIZIZ, "click_compare_price", null, btmSDK.createReportParams("c6098.d105239", pageFinderVia), 2, null);
        this.LJII.LJ(shopInfo).post();
        Context context = this.LIZ;
        C1B0H c1b0h = new C1B0H(shopInfo.getSchema());
        c1b0h.LIZIZ("enter_from", C0YNF.LIZLLL(this.LIZ));
        SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void LJI(String str) throws JSONException {
        String commodityId;
        Commodity commodity;
        String name;
        Commodity commodity2;
        Commodity commodity3;
        ProductRecommendInfo recommendInfo;
        CommonInfo commonInfo;
        CommonInfoCommonProp commonProp;
        Map<String, Object> logInfo;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.LIZIZ, "click_ranking_list", null, btmSDK.createReportParams("c6098.d717083", pageFinderVia), 2, null);
        if (str != null) {
            C1178840gfn c1178840gfn = this.LJIIIIZZ;
            c1178840gfn.getClass();
            ClickProductRankingEntranceMobEvent clickProductRankingEntranceMobEvent = new ClickProductRankingEntranceMobEvent();
            SearchAggregateCommodity searchAggregateCommodity = c1178840gfn.b;
            if (searchAggregateCommodity != null && (commodity3 = searchAggregateCommodity.getCommodity()) != null && (recommendInfo = commodity3.getRecommendInfo()) != null && (commonInfo = recommendInfo.getCommonInfo()) != null && (commonProp = commonInfo.getCommonProp()) != null && (logInfo = commonProp.getLogInfo()) != null) {
                for (Map.Entry<String, Object> entry : logInfo.entrySet()) {
                    clickProductRankingEntranceMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                }
            }
            clickProductRankingEntranceMobEvent.LJJI("EVENT_ORIGIN_FEATURE", "TEMAI");
            Intrinsics.checkNotNull(clickProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
            SearchAggregateCommodity searchAggregateCommodity2 = c1178840gfn.b;
            String str2 = "";
            if (searchAggregateCommodity2 == null || (commodity2 = searchAggregateCommodity2.getCommodity()) == null || (commodityId = commodity2.getCommodityId()) == null) {
                commodityId = "";
            }
            clickProductRankingEntranceMobEvent.LJJI("product_id", commodityId);
            Intrinsics.checkNotNull(clickProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
            clickProductRankingEntranceMobEvent.LJJI("page_name", "search");
            Intrinsics.checkNotNull(clickProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
            clickProductRankingEntranceMobEvent.LJJIJIIJI(c1178840gfn.LJJJIL().LJII);
            SearchAggregateCommodity searchAggregateCommodity3 = c1178840gfn.b;
            if (searchAggregateCommodity3 != null && (commodity = searchAggregateCommodity3.getCommodity()) != null && (name = commodity.getName()) != null) {
                str2 = name;
            }
            clickProductRankingEntranceMobEvent.LJJI(MiPushMessage.KEY_TITLE, str2);
            Intrinsics.checkNotNull(clickProductRankingEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ProductRankingEntranceMobEvent");
            clickProductRankingEntranceMobEvent.post();
        }
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        PageFinder pageFinderVia2 = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", jSONObjectLJIILIIL);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectLJIILIIL);
        }
        String strCreateJumpSourceBtmToken = btmSDK2.createJumpSourceBtmToken("c6098.d717083", pageFinderVia2, bcmParams);
        Context context = this.LIZ;
        C1B0H c1b0h = new C1B0H(str);
        c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL));
        c1b0h.LIZIZ("previous_page", C0YNF.LIZLLL(this.LIZ));
        c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
        SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void onIconRecommendAreaShopClick(String str) throws JSONException {
        LogInfo logInfo;
        Commodity commodity;
        ProductRecommendInfo singleRecommendInfo;
        IconRecommendendArea iconRecommendendArea;
        String str2;
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String authorId;
        Integer numIsFromKolWindow;
        Commodity commodity2;
        ProductRecommendInfo recommendInfo;
        IconRecommendendArea iconRecommendendArea2;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c6098.d717083", pageFinderVia);
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.LIZIZ, "click_window", null, mapCreateReportParams, 2, null);
        this.LJII.LJFF(Boolean.TRUE, mapCreateReportParams).post();
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
        String entranceInfoString = null;
        if (searchAggregateCommodity == null || (commodity2 = searchAggregateCommodity.getCommodity()) == null || (recommendInfo = commodity2.getRecommendInfo()) == null || (iconRecommendendArea2 = recommendInfo.getIconRecommendendArea()) == null || (logInfo = iconRecommendendArea2.getLogInfo()) == null) {
            SearchAggregateCommodity searchAggregateCommodity2 = this.LJFF;
            if (searchAggregateCommodity2 != null && (commodity = searchAggregateCommodity2.getCommodity()) != null && (singleRecommendInfo = commodity.getSingleRecommendInfo()) != null && (iconRecommendendArea = singleRecommendInfo.getIconRecommendendArea()) != null) {
                logInfo = iconRecommendendArea.getLogInfo();
            } else {
                logInfo = null;
            }
        }
        if (logInfo != null && (numIsFromKolWindow = logInfo.isFromKolWindow()) != null && numIsFromKolWindow.intValue() == 1) {
            jSONObjectLJIILIIL.putOpt("window_outside_method", "mall_search_kol_product_card");
        }
        PageFinder pageFinderVia2 = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", jSONObjectLJIILIIL);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectLJIILIIL);
        }
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c6098.d717083", pageFinderVia2, bcmParams);
        boolean zLJFF = CommonSearchHelper.LJFF(this.LJII.LJJJIL().LJII);
        C1B0H c1b0h = new C1B0H(str);
        c1b0h.LIZIZ("entrance_location", C875510YGc.LIZ(this.LJII.LJJJIL().LJII, this.LJII.LJJJIL().LJJIIZI));
        c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL));
        c1b0h.LIZIZ("previous_page", C0YNF.LIZLLL(this.LIZ));
        c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
        ItemMobParam itemMobParamLJJJIL = this.LJII.LJJJIL();
        if (zLJFF) {
            str2 = itemMobParamLJJJIL.LJJLIIIJJI;
        } else {
            str2 = itemMobParamLJJJIL.LJII;
        }
        c1b0h.LIZIZ("store_source_page", str2);
        try {
            if (C0YJ4.LIZJ(this.LJFF)) {
                SearchAggregateCommodity searchAggregateCommodity3 = this.LJFF;
                JSONObject jSONObject = new JSONObject();
                C0YJ4.LIZLLL(searchAggregateCommodity3, jSONObject);
                c1b0h.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } else {
                IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                if (iEntranceInfoService != null && (iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("search", "enter_shop"), null)) != null) {
                    Pair<String, ? extends Object>[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("store_type", "window");
                    if (logInfo != null) {
                        authorId = logInfo.getAuthorId();
                    } else {
                        authorId = null;
                    }
                    pairArr[1] = TuplesKt.to("author_id", authorId);
                    if (logInfo != null) {
                        entranceInfoString = logInfo.getFollowStatus();
                    }
                    pairArr[2] = TuplesKt.to("follow_status", entranceInfoString);
                    pairArr[3] = TuplesKt.to("log_extra", C0YNF.LIZ(this.LJFF));
                    iEntranceInfoInitEntranceInfo.putAll(pairArr);
                    entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
                }
                c1b0h.LIZIZ("entrance_info", entranceInfoString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.com106", "oicrec2aresho1cl", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (zLJFF) {
            c1b0h.LIZIZ("entrance_location", CommonSearchHelper.LIZIZ(this.LJII.LJJJIL().LJII));
            c1b0h.LIZIZ("store_group_type", CommonSearchHelper.LJ(this.LJII.LJJJIL().LJII));
        }
        String strLIZJ = c1b0h.LIZJ();
        if (EcomSearchEntranceInfoSettings.isOpen()) {
            SchemaReportMobEvent schemaReportMobEvent = new SchemaReportMobEvent();
            schemaReportMobEvent.LJJIFFI = "enter_shop";
            strLIZJ.toString();
            Uri uri = Uri.parse(strLIZJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            schemaReportMobEvent.LJJIII = UriUtilKt.getQueryMap(uri);
            schemaReportMobEvent.post();
        }
        SmartRouter.buildRoute(this.LIZ, strLIZJ).open();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public void LIZJ(ShopInfo shopInfo) throws JSONException {
        String str;
        String str2;
        boolean z;
        String str3;
        String entranceInfoString;
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString2;
        IEntranceInfo iEntranceInfoInitEntranceInfo2;
        Intrinsics.checkNotNullParameter(shopInfo, "shopInfo");
        if (Intrinsics.areEqual(LJIILJJIL(), "good_supermarket_retail")) {
            str = "click_channel";
        } else if (shopInfo.getJumpType() != 2) {
            str = "click_shop";
        } else {
            str = "click_compare_price";
        }
        if (Intrinsics.areEqual(LJIILJJIL(), "good_supermarket_retail")) {
            str2 = "c22851.d61360";
        } else if (shopInfo.getJumpType() != 2) {
            str2 = "c6098.d52246";
        } else {
            str2 = "c6098.d105239";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, ? extends Object> mapCreateReportParams = btmSDK.createReportParams(str2, pageFinderVia);
        this.LIZIZ.mobClick(str, "click_shop", mapCreateReportParams);
        if (LJIILJJIL().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            JSONObject jSONObjectLJIILIIL = LJIILIIL();
            PageFinder pageFinderVia2 = PageFinder.via(this.LIZJ.itemView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("search_params", jSONObjectLJIILIIL);
            SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
            if (searchBcmServiceLIZJ != null) {
                searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectLJIILIIL);
            }
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c22851.d61360", pageFinderVia2, bcmParams);
            Context context = this.LIZ;
            Uri.Builder builderBuildUpon = Uri.parse(shopInfo.getSchema()).buildUpon();
            JSONObject jSONObjectLJIILIIL2 = LJIILIIL();
            builderBuildUpon.appendQueryParameter("source_page", C0YNF.LIZLLL(this.LIZ)).appendQueryParameter("carrier_source", C0YNF.LIZLLL(this.LIZ)).appendQueryParameter("search_keyword", this.LIZJ.LJJJIL().LJFF).appendQueryParameter("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL2)).appendQueryParameter("search_id", this.LIZJ.LJJJIL().LJIIL).appendQueryParameter("carrier_source", C0YNF.LIZLLL(this.LIZ)).appendQueryParameter("history_path", C0YNF.LIZLLL(this.LIZ));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("carrier_source", C0YNF.LIZLLL(this.LIZ));
            jSONObject.put("previous_page", C0YNF.LIZLLL(this.LIZ));
            jSONObject.put("source_method", "product_card");
            jSONObject.put("source_page", C0YNF.LIZLLL(this.LIZ));
            jSONObject.put("search_id", C1176270gbe.LIZLLL());
            jSONObject.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL2));
            if (EcomSearchEntranceInfoSettings.isOpen()) {
                IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                if (iEntranceInfoService != null && (iEntranceInfoInitEntranceInfo2 = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("search", "enter_shop"), null)) != null) {
                    iEntranceInfoInitEntranceInfo2.putAll(TuplesKt.to("carrier_source", C0YNF.LIZLLL(this.LIZ)), TuplesKt.to("previous_page", C0YNF.LIZLLL(this.LIZ)), TuplesKt.to("source_method", "product_card"), TuplesKt.to("source_page", C0YNF.LIZLLL(this.LIZ)), TuplesKt.to("search_id", C1176270gbe.LIZLLL()), TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL2)));
                    entranceInfoString2 = iEntranceInfoInitEntranceInfo2.getEntranceInfoString();
                } else {
                    entranceInfoString2 = null;
                }
                builderBuildUpon.appendQueryParameter("entrance_info", entranceInfoString2);
            } else {
                builderBuildUpon.appendQueryParameter("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            if (strCreateJumpSourceBtmToken != null) {
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
            }
            if (EcomSearchEntranceInfoSettings.isOpen()) {
                SchemaReportMobEvent schemaReportMobEvent = new SchemaReportMobEvent();
                schemaReportMobEvent.LJJIFFI = "enter_shop";
                Uri uri = Uri.parse(builderBuildUpon.toString());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                schemaReportMobEvent.LJJIII = UriUtilKt.getQueryMap(uri);
                schemaReportMobEvent.post();
            }
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SmartRouter.buildRoute(context, string).open();
        } else if (shopInfo.getJumpType() == 2) {
            Context context2 = this.LIZ;
            C1B0H c1b0h = new C1B0H(shopInfo.getSchema());
            c1b0h.LIZIZ("enter_from", C0YNF.LIZLLL(this.LIZ));
            SmartRouter.buildRoute(context2, c1b0h.LIZJ()).open();
        } else {
            JSONObject jSONObjectLJIILIIL3 = LJIILIIL();
            boolean zLJFF = CommonSearchHelper.LJFF(this.LJII.LJJJIL().LJII);
            PageFinder pageFinderVia3 = PageFinder.via(this.LIZJ.itemView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
            BcmParams bcmParams2 = new BcmParams();
            bcmParams2.put("search_params", jSONObjectLJIILIIL3);
            SearchBcmService searchBcmServiceLIZJ2 = SearchBcmServiceDelegate.LIZJ();
            if (searchBcmServiceLIZJ2 != null) {
                searchBcmServiceLIZJ2.appendStandardBcmParams(bcmParams2, jSONObjectLJIILIIL3);
            }
            String strCreateJumpSourceBtmToken2 = btmSDK.createJumpSourceBtmToken("c6098.d52246", pageFinderVia3, bcmParams2);
            C1B0H c1b0h2 = new C1B0H(shopInfo.getSchema());
            c1b0h2.LIZIZ("entrance_location", C875510YGc.LIZ(this.LJII.LJJJIL().LJII, this.LJII.LJJJIL().LJJIIZI));
            c1b0h2.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL3));
            c1b0h2.LIZIZ("previous_page", C0YNF.LIZLLL(this.LIZ));
            c1b0h2.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken2);
            ItemMobParam itemMobParamLJJJIL = this.LJII.LJJJIL();
            if (zLJFF) {
                str3 = itemMobParamLJJJIL.LJJLIIIJJI;
            } else {
                str3 = itemMobParamLJJJIL.LJII;
            }
            c1b0h2.LIZIZ("store_source_page", str3);
            try {
                if (C0YJ4.LIZJ(this.LJFF)) {
                    SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
                    JSONObject jSONObject2 = new JSONObject();
                    C0YJ4.LIZLLL(searchAggregateCommodity, jSONObject2);
                    c1b0h2.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                } else if (EcomSearchEntranceInfoSettings.isOpen()) {
                    IEntranceInfoService iEntranceInfoService2 = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                    if (iEntranceInfoService2 != null && (iEntranceInfoInitEntranceInfo = iEntranceInfoService2.initEntranceInfo(new EntranceInfoScene("search", "enter_shop"), null)) != null) {
                        iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("log_extra", C0YNF.LIZ(this.LJFF)));
                        entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
                    } else {
                        entranceInfoString = null;
                    }
                    c1b0h2.LIZIZ("entrance_info", entranceInfoString);
                } else {
                    c1b0h2.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("log_extra", C0YNF.LIZ(this.LJFF))));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.com106", "osho1cl", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (zLJFF) {
                c1b0h2.LIZIZ("entrance_location", CommonSearchHelper.LIZIZ(this.LJII.LJJJIL().LJII));
                c1b0h2.LIZIZ("store_group_type", CommonSearchHelper.LJ(this.LJII.LJJJIL().LJII));
            }
            String strLIZJ = c1b0h2.LIZJ();
            if (EcomSearchEntranceInfoSettings.isOpen()) {
                SchemaReportMobEvent schemaReportMobEvent2 = new SchemaReportMobEvent();
                schemaReportMobEvent2.LJJIFFI = "enter_shop";
                strLIZJ.toString();
                Uri uri2 = Uri.parse(strLIZJ);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                schemaReportMobEvent2.LJJIII = UriUtilKt.getQueryMap(uri2);
                schemaReportMobEvent2.post();
            }
            SmartRouter.buildRoute(this.LIZ, strLIZJ).open();
        }
        if (shopInfo.getJumpType() == 2) {
            this.LJII.LJ(shopInfo).post();
        } else {
            this.LJII.LJFF(null, mapCreateReportParams).post();
        }
    }

    public final void LJIIL(SearchAggregateCommodity commodity, SearchResultParam searchResultParam) {
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        this.LJFF = commodity;
        this.LJI = searchResultParam;
        AbsSearchViewHolder absSearchViewHolder = this.LIZJ;
        if (!(absSearchViewHolder instanceof InterfaceC869950Xxm) || absSearchViewHolder == null || (itemMobParam = absSearchViewHolder.LJJJIL()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        String strLJIILL = C0YNF.LJIILL(commodity);
        Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
        itemMobParam.LJJIIZI = strLJIILL;
        this.LJII.LIZ(this.LIZJ.getAdapterPosition(), commodity, itemMobParam);
        LIZ(this.LIZJ.getAdapterPosition(), commodity, itemMobParam);
        ((C0YL5) this.LJIIIZ.getValue()).LIZ(this.LIZJ.getAdapterPosition(), commodity, itemMobParam);
        ((C0YL5) this.LJIIJ.getValue()).LIZ(this.LIZJ.getAdapterPosition(), commodity, itemMobParam);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LIZ(SearchWord searchWord, int i) {
        String commodityId;
        Map<String, Object> logInfo;
        Commodity commodity;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C0YL5 c0yl5 = (C0YL5) this.LJIIIZ.getValue();
        String searchResultId = C0YNF.LJIIIIZZ(this.LJFF);
        SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
            commodityId = commodity.getCommodityId();
        } else {
            commodityId = null;
        }
        c0yl5.getClass();
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        CommonProp commonProp = searchWord.getCommonProp();
        if (commonProp != null && (logInfo = commonProp.getLogInfo()) != null) {
            for (Map.Entry<String, Object> entry : logInfo.entrySet()) {
                trendingWordsShowMobEvent.LJJI(entry.getKey(), entry.getValue().toString());
            }
        }
        trendingWordsShowMobEvent.LJJLIIIJ(c0yl5.LJJJIL().LJIILJJIL);
        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsShowMobEvent.LJJIJIL(searchResultId);
        trendingWordsShowMobEvent.LJJI("product_id", String.valueOf(commodityId));
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJLL(c0yl5.LJJJIL().LJIIL);
        trendingWordsShowMobEvent.LJLJLJ();
        trendingWordsShowMobEvent.LJJIJIIJI(C1178790gfi.LJFF(c0yl5.a.getContext()));
        trendingWordsShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener
    public final void LJIIJJI(SearchWord searchWord, int i) {
        String commodityId;
        SearchEnterParam searchEnterParam;
        String str;
        String showContent;
        String keyword;
        String keyword2;
        FragmentActivity fragmentActivity;
        RegionInfo regionInfo;
        RegionInfo regionInfo2;
        String queryWord;
        List<String> keywordList;
        RegionInfo regionInfo3;
        Map<String, Object> logInfo;
        Commodity commodity;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C0YL5 c0yl5 = (C0YL5) this.LJIIIZ.getValue();
        String searchResultId = C0YNF.LJIIIIZZ(this.LJFF);
        SearchAggregateCommodity searchAggregateCommodity = this.LJFF;
        String queryWord2 = null;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
            commodityId = commodity.getCommodityId();
        } else {
            commodityId = null;
        }
        c0yl5.getClass();
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        CommonProp commonProp = searchWord.getCommonProp();
        if (commonProp != null && (logInfo = commonProp.getLogInfo()) != null) {
            for (Map.Entry<String, Object> entry : logInfo.entrySet()) {
                trendingWordsClickMobEvent.LJJI(entry.getKey(), entry.getValue().toString());
            }
        }
        trendingWordsClickMobEvent.LJJLIIIJ(c0yl5.LJJJIL().LJIILJJIL);
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsClickMobEvent.LJJIJIL(searchResultId);
        trendingWordsClickMobEvent.LJJI("product_id", String.valueOf(commodityId));
        Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsClickMobEvent.LJJLL(c0yl5.LJJJIL().LJIIL);
        trendingWordsClickMobEvent.LJLJLJ();
        trendingWordsClickMobEvent.LJJIJIIJI(C1178790gfi.LJFF(c0yl5.a.getContext()));
        trendingWordsClickMobEvent.post();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.LIZIZ, "click_hanging_word", null, btmSDK.createReportParams("c6098.d393971", pageFinderVia), 2, null);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ == null || (searchEnterParam = iSearchBusinessServiceLIZIZ.LJJJZ(this.LIZ)) == null) {
            searchEnterParam = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
        }
        if (C1178790gfi.LIZ(this.LIZ)) {
            str = "search_order_center";
        } else {
            str = "search_ecommerce";
        }
        CommonProp commonProp2 = searchWord.getCommonProp();
        if (commonProp2 != null && (regionInfo3 = commonProp2.getRegionInfo()) != null) {
            showContent = regionInfo3.getShowContent();
        } else {
            showContent = null;
        }
        SearchEnterParam searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, str, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, searchEnterParam.groupId, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, "", searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, true, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, searchEnterParam.searchStyle, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, "goods", searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, showContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, searchEnterParam.closeTransition, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, null, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, searchEnterParam.generalSearchMultiColumnCount, searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, searchEnterParam.pageType, searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, searchEnterParam.keyword, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setSearchFrom("hanging_word");
        searchResultParam.setOpenNewSearchContainer(true);
        ArrayList arrayList = new ArrayList();
        SearchResultParam searchResultParam2 = this.LJI;
        if (searchResultParam2 != null && (keywordList = searchResultParam2.getKeywordList()) != null && !keywordList.isEmpty()) {
            arrayList.addAll(keywordList);
        } else {
            SearchResultParam searchResultParam3 = this.LJI;
            if (searchResultParam3 != null && (keyword = searchResultParam3.getKeyword()) != null) {
                arrayList.add(keyword);
            }
        }
        CommonProp commonProp3 = searchWord.getCommonProp();
        if (commonProp3 != null && (regionInfo2 = commonProp3.getRegionInfo()) != null && (queryWord = regionInfo2.getQueryWord()) != null) {
            arrayList.add(queryWord);
        }
        searchResultParam.setKeywordList(arrayList);
        searchResultParam.setPreSearchResultId(C0YNF.LJIIIIZZ(this.LJFF));
        StringBuilder sb = StringBuilderCache.get();
        SearchResultParam searchResultParam4 = this.LJI;
        if (searchResultParam4 != null) {
            keyword2 = searchResultParam4.getKeyword();
        } else {
            keyword2 = null;
        }
        sb.append(keyword2);
        sb.append(' ');
        CommonProp commonProp4 = searchWord.getCommonProp();
        if (commonProp4 != null && (regionInfo = commonProp4.getRegionInfo()) != null) {
            queryWord2 = regionInfo.getQueryWord();
        }
        sb.append(queryWord2);
        searchResultParam.setKeyword(StringBuilderCache.release(sb));
        Context context = this.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0Z1B.LIZJ(searchEnterParamCopy, new ALambdaS905S0100000_21(fragmentActivity, 35));
        }
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 != null) {
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(searchResultParam);
            iSearchBusinessServiceLIZIZ2.LJJIJIIJI(context2, searchResultParam, searchEnterParamCopy, null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0gfn] */
    public CommodityContentRecommendListener(Context context, ISearchCommodityMobHelper commodityMobHelper, AbsSearchViewHolder viewHolder, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commodityMobHelper, "commodityMobHelper");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = context;
        this.LIZIZ = commodityMobHelper;
        this.LIZJ = viewHolder;
        this.LIZLLL = function2;
        this.LJ = str;
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.LJII = new C0YKD(itemView);
        final View itemView2 = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        this.LJIIIIZZ = new C0YL5(itemView2) { // from class: X.0gfn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView2);
                Intrinsics.checkNotNullParameter(itemView2, "itemView");
            }
        };
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 86));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 85));
    }
}
