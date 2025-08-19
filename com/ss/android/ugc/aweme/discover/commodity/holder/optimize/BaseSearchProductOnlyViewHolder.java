package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C019D;
import X.C0X68;
import X.C0Y11;
import X.C0Y3F;
import X.C0YJD;
import X.C0YJE;
import X.C0YJO;
import X.C0YJP;
import X.C0YJS;
import X.C0YKQ;
import X.C0YN0;
import X.C0YNF;
import X.C0YT3;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1174180gYH;
import X.C1178790gfi;
import X.C1182090gl2;
import X.C1211470hWQ;
import X.C1222910hos;
import X.C615610NyW;
import X.C861680XkR;
import X.C876370YJk;
import X.C882280YcZ;
import X.C896760Yzv;
import X.C901830ZJi;
import X.C901840ZJj;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC879880YWx;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.image.IECImageService;
import com.bytedance.android.shopping.api.image.IECImageCallerContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.LabelAnimation;
import com.ss.android.ugc.aweme.discover.model.LabelBusinessInfo;
import com.ss.android.ugc.aweme.discover.model.MainPictureRegion;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.discover.model.TagLabel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.helper.imagex.CommoditySearchImageExperiments;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.settings.SearchCommodityLiveNoFreeCommissionSettings;
import com.ss.android.ugc.aweme.settings.SearchCommodityNoFreeCommissionSceneSettings;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class BaseSearchProductOnlyViewHolder extends C0YJO implements InterfaceC879880YWx, IPitayaCommodityCard {
    public final SmartImageView A;
    public final SmartImageView B;
    public final SmartImageView C;
    public View D;
    public Pair<Integer, Integer> E;
    public final ISearchAdGraphicsCommodityDelegate F;
    public Boolean G;
    public Aweme H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9377J;
    public final C901840ZJj K;
    public SearchAggregateCommodity L;
    public final C0YJE M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final C896760Yzv f9378O;
    public final Fragment P;
    public String Q;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> w;
    public final boolean x;
    public final ViewGroup y;
    public final ViewGroup z;

    @Override // X.C0YJO, X.InterfaceC2422821JmH
    public final boolean LJJJJ(boolean z) {
        return false;
    }

    @Override // X.C0YJO, X.InterfaceC2422821JmH
    public final boolean LLLLZLLIL() {
        return false;
    }

    public String T2() {
        return null;
    }

    public String V2() {
        return null;
    }

    public boolean S2() {
        return this.x;
    }

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final View getItemView() {
        return this.itemView;
    }

    @Override // X.C0YJO
    public final int t2() {
        Long lValueOf;
        C901840ZJj c901840ZJj = this.K;
        if (c901840ZJj != null) {
            SearchAggregateCommodity searchAggregateCommodity = this.p;
            if (searchAggregateCommodity != null) {
                lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            } else {
                lValueOf = null;
            }
            return c901840ZJj.dl1(String.valueOf(lValueOf));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean z2() {
        AwemeRawAd awemeRawAd;
        SearchAggregateCommodity searchAggregateCommodity;
        AwemeRawAd awemeRawAd2;
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null) {
            awemeRawAd = searchAggregateCommodity2.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd == null || (searchAggregateCommodity = this.p) == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd2.getAdStyleType() != 29 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean U2() {
        boolean zLJ;
        ECSearchParam eCSearchParam;
        Set<String> notFreeCommissionList = SearchCommodityNoFreeCommissionSceneSettings.INSTANCE.getNotFreeCommissionList();
        String strLJFF = C1178790gfi.LJFF(getContext());
        if (SearchCommodityLiveNoFreeCommissionSettings.isOpen()) {
            ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
            Fragment fragment = this.P;
            if (fragment != null) {
                fragment.getActivity();
            }
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(C1174180gYH.LIZIZ());
            if (eCSearchViewModelLIZ != null) {
                eCSearchParam = eCSearchViewModelLIZ.j;
            } else {
                eCSearchParam = null;
            }
            eCSearchHelper.getClass();
            zLJ = ECSearchHelper.LJ(eCSearchParam);
        } else {
            zLJ = false;
        }
        if (notFreeCommissionList != null && notFreeCommissionList.contains(strLJFF)) {
            return true;
        }
        return zLJ;
    }

    public final Map<String, Object> N2() {
        String level;
        PageFinder pageFinderVia;
        PageFinder pageFinderVia2;
        if (Intrinsics.areEqual(v2(), "good_supermarket_retail")) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c22851.d47369_i");
            sb.append(this.r + 1);
            String strRelease = StringBuilderCache.release(sb);
            String str = this.f2580m;
            if (str != null && str.length() != 0) {
                pageFinderVia2 = PageFinder.via(this.f2580m);
            } else {
                pageFinderVia2 = PageFinder.via(this.itemView);
            }
            Intrinsics.checkNotNull(pageFinderVia2);
            return btmSDK.createReportParams(strRelease, pageFinderVia2);
        }
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null) {
            level = searchAggregateCommodity.getLevel();
        } else {
            level = null;
        }
        String strP2 = P2(!Intrinsics.areEqual(level, "nature_result"));
        String str2 = this.f2580m;
        if (str2 != null && str2.length() != 0) {
            pageFinderVia = PageFinder.via(this.f2580m);
        } else {
            pageFinderVia = PageFinder.via(this.itemView);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        return btmSDK2.createReportParams(strP2, pageFinderVia);
    }

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        String level;
        String str;
        final String strLIZLLL;
        String level2 = null;
        if (Intrinsics.areEqual(v2(), "good_supermarket_retail")) {
            str = "c22851.d47369";
        } else {
            SearchAggregateCommodity searchAggregateCommodity = this.p;
            if (searchAggregateCommodity != null) {
                level = searchAggregateCommodity.getLevel();
            } else {
                level = null;
            }
            if (!Intrinsics.areEqual(level, "nature_result")) {
                str = "c2666.d754988";
            } else {
                str = "c6098.d9357";
            }
        }
        H2(str);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (C876370YJk.LIZIZ(itemView, T2())) {
            if (Intrinsics.areEqual(v2(), "good_supermarket_retail")) {
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c22851.d47369_i");
                sb.append(this.r + 1);
                String strRelease = StringBuilderCache.release(sb);
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("type", "product");
                strLIZLLL = C615610NyW.LIZLLL(itemView2, bcmParams, strRelease);
            } else {
                View itemView3 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                SearchAggregateCommodity searchAggregateCommodity2 = this.p;
                if (searchAggregateCommodity2 != null) {
                    level2 = searchAggregateCommodity2.getLevel();
                }
                String strP2 = P2(!Intrinsics.areEqual(level2, "nature_result"));
                BcmParams bcmParams2 = new BcmParams();
                bcmParams2.put("type", "product");
                strLIZLLL = C615610NyW.LIZLLL(itemView3, bcmParams2, strP2);
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0YJC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Commodity commodity;
                    String gid;
                    String shopId;
                    Commodity commodity2;
                    ProductRecommendInfo recommendInfo;
                    ShopInfo shopInfo;
                    AwemeRawAd awemeRawAd;
                    Commodity commodity3;
                    SearchAggregateCommodity searchAggregateCommodity3 = this.a.p;
                    if (searchAggregateCommodity3 != null && (commodity = searchAggregateCommodity3.getCommodity()) != null) {
                        BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this.a;
                        String str2 = strLIZLLL;
                        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                        C1027860ckH c1027860ckH = new C1027860ckH();
                        c1027860ckH.LJIIL = Long.valueOf(commodity.getCommodityType());
                        c1027860ckH.LJIIJJI = commodity.getGid();
                        c1027860ckH.LJIILJJIL = baseSearchProductOnlyViewHolder.s;
                        String logExtra = null;
                        c1027860ckH.LJI = null;
                        c1027860ckH.LJIILIIL = C1178790gfi.LJFF(baseSearchProductOnlyViewHolder.getContext());
                        c1027860ckH.LJ = C1178790gfi.LJFF(baseSearchProductOnlyViewHolder.getContext());
                        c1027860ckH.LJFF = null;
                        c1027860ckH.LJIJ = baseSearchProductOnlyViewHolder.LJJJIL().LJFF;
                        c1027860ckH.LJIIZILJ = baseSearchProductOnlyViewHolder.R2();
                        c1027860ckH.LJJIIJ = "product_card";
                        c1027860ckH.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseSearchProductOnlyViewHolder.M2());
                        SearchAggregateCommodity searchAggregateCommodity4 = baseSearchProductOnlyViewHolder.p;
                        if (searchAggregateCommodity4 != null && (commodity3 = searchAggregateCommodity4.getCommodity()) != null) {
                            gid = commodity3.getGid();
                        } else {
                            gid = null;
                        }
                        c1027860ckH.LJJII = gid;
                        c1027860ckH.LJJLIL = str2;
                        c1027860ckH.LJJLJ = "show_product";
                        if (!baseSearchProductOnlyViewHolder.U2()) {
                            c1027860ckH.LJJLJLI = "product";
                        }
                        if (baseSearchProductOnlyViewHolder.z2()) {
                            SearchAggregateCommodity searchAggregateCommodity5 = baseSearchProductOnlyViewHolder.p;
                            if (searchAggregateCommodity5 != null && (awemeRawAd = searchAggregateCommodity5.getAwemeRawAd()) != null) {
                                logExtra = awemeRawAd.getLogExtra();
                            }
                            c1027860ckH.LJLI = logExtra;
                        }
                        if (Intrinsics.areEqual(baseSearchProductOnlyViewHolder.v2(), "good_supermarket_retail")) {
                            SearchAggregateCommodity searchAggregateCommodity6 = baseSearchProductOnlyViewHolder.p;
                            if (searchAggregateCommodity6 == null || (commodity2 = searchAggregateCommodity6.getCommodity()) == null || (recommendInfo = commodity2.getRecommendInfo()) == null || (shopInfo = recommendInfo.getShopInfo()) == null || (shopId = shopInfo.getShopId()) == null) {
                                shopId = "";
                            }
                            c1027860ckH.LJJLIIIJILLIZJL = shopId;
                            c1027860ckH.LJJIIJZLJL = C1178790gfi.LJFF(baseSearchProductOnlyViewHolder.getContext());
                            c1027860ckH.LJJIZ = C1178790gfi.LJFF(baseSearchProductOnlyViewHolder.getContext());
                        }
                        iCommerceServiceLIZIZ.logCommerceEvents("show_product", c1027860ckH);
                    }
                }
            });
        }
        C1222910hos c1222910hosLIZIZ = C1182090gl2.LIZIZ();
        if (c1222910hosLIZIZ != null) {
            c1222910hosLIZIZ.LIZIZ(this.p, LJJJIL().LJIIZILJ);
        }
        C901840ZJj c901840ZJj = this.K;
        if (c901840ZJj != null) {
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            InsertStatus insertStatus = C901830ZJi.LIZ;
            c901840ZJj.Yk1(searchAggregateCommodity3, C901830ZJi.LIZ(this.r, Integer.valueOf(t2())));
        }
    }

    public final JSONObject M2() {
        String creativeIdStr;
        boolean z;
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        Commodity commodity;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (creativeIdStr = commodity.getGid()) == null) {
            creativeIdStr = "";
        }
        String creativeIdStr2 = null;
        if (z2()) {
            SearchAggregateCommodity searchAggregateCommodity2 = this.p;
            if (searchAggregateCommodity2 != null && (awemeRawAd2 = searchAggregateCommodity2.getAwemeRawAd()) != null) {
                creativeIdStr = awemeRawAd2.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
        }
        JSONObject jSONObjectLIZ = C0YJS.LIZ(null, LJJJIL().LJIIL, null, creativeIdStr, null, null, null, null, null, null, 2037);
        try {
            if (StringUtilsKt.isNonNullOrEmpty(T2())) {
                jSONObjectLIZ.putOpt("search_method_type", T2());
            }
            if (v2().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObjectLIZ.putOpt("is_search_supermarket", ProfileManager.VERSION);
            }
            if (z2()) {
                SearchAggregateCommodity searchAggregateCommodity3 = this.p;
                if (searchAggregateCommodity3 != null && (awemeRawAd = searchAggregateCommodity3.getAwemeRawAd()) != null) {
                    creativeIdStr2 = awemeRawAd.getCreativeIdStr();
                }
                jSONObjectLIZ.putOpt("value", creativeIdStr2);
                jSONObjectLIZ.putOpt("is_ad", "true");
                return jSONObjectLIZ;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.bas76", "con6seap", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObjectLIZ;
    }

    public final String R2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("impr_id", this.f2581t);
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        if (S2()) {
            jSONObject.put("search_params", M2());
            jSONObject.put("carrier_source", this.Q);
            SearchAggregateCommodity searchAggregateCommodity = this.p;
            if (searchAggregateCommodity != null) {
                jSONObject.put("source_method", C0YKQ.LIZ(searchAggregateCommodity));
            }
        }
        String strLIZLLL = C0YNF.LIZLLL(getContext());
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Map mapLIZ = C1211470hWQ.LIZ(itemView, strLIZLLL);
        if (mapLIZ != null) {
            for (Map.Entry entry : mapLIZ.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.bas76", "genti", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "search_product_card_bcm");
                }
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder$showSimilarProductEntrance$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseSearchResultMobEvent<?>, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, BaseSearchProductOnlyViewHolder.class, "initMobEvent", "initMobEvent(Lcom/ss/android/ugc/aweme/search/mob/BaseSearchResultMobEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
            invoke2(baseSearchResultMobEvent);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(BaseSearchResultMobEvent<?> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((C0YJO) this.receiver).x2(p0);
        }
    }

    @Override // X.InterfaceC879880YWx
    public final void I0(Long l) {
        this.f9378O.LIZIZ(null);
    }

    @Override // X.InterfaceC879880YWx
    public final boolean x1(SearchAggregateCommodity searchAggregateCommodity) {
        return this.f9378O.LIZJ(searchAggregateCommodity);
    }

    public final String P2(boolean z) {
        String str;
        if (z) {
            str = "c2666.d754988";
        } else {
            str = "c6098.d9357";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_i");
        sb.append(this.r + 1);
        return StringBuilderCache.release(sb);
    }

    public final void K2(final String str) {
        if (CommoditySearchImageExperiments.LIZ()) {
            TimonTransmit.android_view_View_post(this.B, new Runnable() { // from class: X.0YJJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.i2() != null) {
                        BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this.a;
                        String str2 = str;
                        C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "search_product_only_view");
                        SmartImageView smartImageView = baseSearchProductOnlyViewHolder.B;
                        C1886730z5Y.LIZ(smartImageView, str2, c1212410hXw, Integer.valueOf(smartImageView.getWidth()), Integer.valueOf(baseSearchProductOnlyViewHolder.B.getHeight()), ReportExperiment.MASK_REPORT);
                    }
                }
            });
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.callerId("BaseSearchProductOnlyViewHolder");
        lightenImageRequestBuilderLoad.into(this.B);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.Q = param.LJII;
        super.LJJII(param);
        if (!S2()) {
            String enterFrom = C1178790gfi.LJFF(getContext());
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            param.LJII = enterFrom;
        }
    }

    public final void W2(SearchAggregateCommodity searchAggregateCommodity) {
        C901840ZJj c901840ZJj;
        String gid;
        if (searchAggregateCommodity != null && (c901840ZJj = this.K) != null) {
            Long lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            Map<String, ? extends Object> mapLIZ = C882280YcZ.LIZ(searchAggregateCommodity);
            int position = getPosition();
            String str = LJJJIL().LJJJJJ;
            Integer numValueOf = Integer.valueOf(searchAggregateCommodity.getDocType());
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity == null || (gid = commodity.getGid()) == null) {
                gid = "";
            }
            c901840ZJj.fl1(lValueOf, mapLIZ, position, str, "click_commodity", "click_info", numValueOf, gid, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard
    public final void showSimilarProductEntrance(JSONObject jSONObject) {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        LabelAnimation labelAnimation;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (labelAnimation = mainPictureRegion.getLabelAnimation()) != null) {
            C0X68 c0x68 = C0X68.LIZ;
            ViewGroup viewGroup = this.z;
            List list = (List) this.f9377J.getValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            SearchAggregateCommodity searchAggregateCommodity2 = this.p;
            c0x68.getClass();
            C0X68.LJI(labelAnimation, viewGroup, list, anonymousClass1, jSONObject, searchAggregateCommodity2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String O2(com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder r11) {
        /*
            r11.getClass()
            java.lang.String r3 = "click_info"
            java.lang.String r1 = r11.v2()
            java.lang.String r0 = "good_supermarket_retail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            java.lang.String r8 = "product"
            java.lang.String r7 = "bst_group_type"
            java.lang.String r6 = "search_params"
            java.lang.String r10 = "via(...)"
            if (r0 == 0) goto L66
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r3)
            if (r0 == 0) goto L66
            org.json.JSONObject r5 = r11.M2()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "c22851.d47369_i"
            r1.append(r0)
            int r0 = r11.r
            int r0 = r0 + 1
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.btm.api.BtmSDK r3 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            android.view.View r0 = r11.itemView
            com.bytedance.android.btm.api.model.PageFinder r2 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10)
            com.bytedance.android.bcm.api.model.BcmParams r1 = new com.bytedance.android.bcm.api.model.BcmParams
            r1.<init>()
            boolean r0 = r11.U2()
            if (r0 != 0) goto L51
            r1.put(r7, r8)
        L51:
            r1.put(r6, r5)
            com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService r0 = com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate.LIZJ()
            if (r0 == 0) goto L5d
            r0.appendStandardBcmParams(r1, r5)
        L5d:
            java.lang.String r0 = r3.createJumpSourceBtmToken(r4, r2, r1)
            if (r0 != 0) goto L65
        L63:
            java.lang.String r0 = ""
        L65:
            return r0
        L66:
            org.json.JSONObject r5 = r11.M2()
            X.1IUN r0 = X.C1IUN.LIZJ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.LLIIIILZ()
            r3 = 0
            if (r0 == 0) goto Lea
            java.lang.String r9 = r0.getAuthorId()
            if (r9 == 0) goto L7f
            int r0 = r9.length()
            if (r0 != 0) goto La3
        L7f:
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r0.LJLIL()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto Le8
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r1 = r0.LJLIL()
        L9a:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r9 = r1.getAuthorId()
        La3:
            com.bytedance.android.btm.api.BtmSDK r4 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r11.p
            if (r0 == 0) goto Lad
            java.lang.String r3 = r0.getLevel()
        Lad:
            java.lang.String r0 = "nature_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r2 = r2 ^ r0
            java.lang.String r3 = r11.P2(r2)
            android.view.View r0 = r11.itemView
            com.bytedance.android.btm.api.model.PageFinder r2 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10)
            com.bytedance.android.bcm.api.model.BcmParams r1 = new com.bytedance.android.bcm.api.model.BcmParams
            r1.<init>()
            boolean r0 = r11.U2()
            if (r0 != 0) goto Lcf
            r1.put(r7, r8)
        Lcf:
            java.lang.String r0 = "author_id"
            r1.put(r0, r9)
            r1.put(r6, r5)
            com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService r0 = com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate.LIZJ()
            if (r0 == 0) goto Le0
            r0.appendStandardBcmParams(r1, r5)
        Le0:
            java.lang.String r0 = r4.createJumpSourceBtmToken(r3, r2, r1)
            if (r0 != 0) goto L65
            goto L63
        Le8:
            r1 = r3
            goto L9a
        Lea:
            r9 = r3
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder.O2(com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder):java.lang.String");
    }

    public final void L2(final Aweme aweme, final SmartImageView smartImageView) {
        String image;
        Commodity commodity;
        if (smartImageView == null) {
            return;
        }
        if (C019D.LIZ()) {
            IECImageService iECImageService = (IECImageService) ServiceManager.get().getService(IECImageService.class);
            if (iECImageService != null) {
                if (aweme == null) {
                    return;
                }
                IECImageCallerContext iECImageCallerContextGenerateCallerContext = iECImageService.generateCallerContext("commodity_search", "search_product_only_view");
                SmartImageView smartImageView2 = this.B;
                SearchAggregateCommodity searchAggregateCommodity = this.p;
                if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (image = commodity.getImage()) == null) {
                    image = "";
                }
                iECImageService.bindImage((GenericDraweeView) smartImageView2, image, (ImageRequest) null, iECImageCallerContextGenerateCallerContext, this.E.getFirst(), this.E.getSecond(), (Bitmap.Config) null, (Postprocessor) null, (ControllerListener<? super ImageInfo>) null, true, (Priority) null, (Function1<? super DraweeController, Unit>) null);
                return;
            }
            TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.0YJG
                public CallbackRunnable _d_p;
                public final /* synthetic */ String d = "BaseSearchProductOnlyViewHolder";

                @Override // java.lang.Runnable
                public final void run() {
                    String image2;
                    Commodity commodity2;
                    String image3;
                    Commodity commodity3;
                    if (aweme != null && this.i2() != null) {
                        SmartImageView smartImageView3 = smartImageView;
                        BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this;
                        String str = this.d;
                        if (CommoditySearchImageExperiments.LIZ()) {
                            C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "search_product_only_view");
                            SearchAggregateCommodity searchAggregateCommodity2 = baseSearchProductOnlyViewHolder.p;
                            if (searchAggregateCommodity2 == null || (commodity3 = searchAggregateCommodity2.getCommodity()) == null || (image3 = commodity3.getImage()) == null) {
                                image3 = "";
                            }
                            C1886730z5Y.LIZ(smartImageView3, image3, c1212410hXw, Integer.valueOf(smartImageView3.getWidth()), Integer.valueOf(smartImageView3.getHeight()), ReportExperiment.MASK_REPORT);
                            return;
                        }
                        SearchAggregateCommodity searchAggregateCommodity3 = baseSearchProductOnlyViewHolder.p;
                        if (searchAggregateCommodity3 != null && (commodity2 = searchAggregateCommodity3.getCommodity()) != null) {
                            image2 = commodity2.getImage();
                        } else {
                            image2 = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(image2, CollectionsKt__CollectionsJVMKt.listOf(image2)));
                        lightenImageRequestBuilderLoad.callerId(str);
                        lightenImageRequestBuilderLoad.resize(smartImageView3.getWidth(), smartImageView3.getHeight());
                        lightenImageRequestBuilderLoad.into(smartImageView3);
                        lightenImageRequestBuilderLoad.display();
                    }
                }
            });
            return;
        }
        TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.0YJG
            public CallbackRunnable _d_p;
            public final /* synthetic */ String d = "BaseSearchProductOnlyViewHolder";

            @Override // java.lang.Runnable
            public final void run() {
                String image2;
                Commodity commodity2;
                String image3;
                Commodity commodity3;
                if (aweme != null && this.i2() != null) {
                    SmartImageView smartImageView3 = smartImageView;
                    BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this;
                    String str = this.d;
                    if (CommoditySearchImageExperiments.LIZ()) {
                        C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "search_product_only_view");
                        SearchAggregateCommodity searchAggregateCommodity2 = baseSearchProductOnlyViewHolder.p;
                        if (searchAggregateCommodity2 == null || (commodity3 = searchAggregateCommodity2.getCommodity()) == null || (image3 = commodity3.getImage()) == null) {
                            image3 = "";
                        }
                        C1886730z5Y.LIZ(smartImageView3, image3, c1212410hXw, Integer.valueOf(smartImageView3.getWidth()), Integer.valueOf(smartImageView3.getHeight()), ReportExperiment.MASK_REPORT);
                        return;
                    }
                    SearchAggregateCommodity searchAggregateCommodity3 = baseSearchProductOnlyViewHolder.p;
                    if (searchAggregateCommodity3 != null && (commodity2 = searchAggregateCommodity3.getCommodity()) != null) {
                        image2 = commodity2.getImage();
                    } else {
                        image2 = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(image2, CollectionsKt__CollectionsJVMKt.listOf(image2)));
                    lightenImageRequestBuilderLoad.callerId(str);
                    lightenImageRequestBuilderLoad.resize(smartImageView3.getWidth(), smartImageView3.getHeight());
                    lightenImageRequestBuilderLoad.into(smartImageView3);
                    lightenImageRequestBuilderLoad.display();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05a6  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r26, int r27) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    @Override // X.C0YJO
    public final void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        SearchAggregateCommodity searchAggregateCommodity;
        Commodity commodity;
        String gid;
        String shopId;
        Commodity commodity2;
        ProductRecommendInfo recommendInfo;
        ShopInfo shopInfo;
        AwemeRawAd awemeRawAd;
        Commodity commodity3;
        SearchAggregateCommodity searchAggregateCommodity2;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        JSONObject jSONObjectM2 = M2();
        super.mobClick(buttonType, str, map);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String logExtra = null;
        if (C876370YJk.LIZ(itemView, T2()) && (searchAggregateCommodity2 = this.p) != null && searchAggregateCommodity2.getCommodity() != null && !Intrinsics.areEqual("click_shop", buttonType)) {
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            BstSDK.sendEvent(itemView2, EventType.INSTANCE.getCLICK());
        }
        View itemView3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        if (C876370YJk.LIZIZ(itemView3, T2()) && (searchAggregateCommodity = this.p) != null && (commodity = searchAggregateCommodity.getCommodity()) != null && !Intrinsics.areEqual("click_shop", buttonType)) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJIIL = Long.valueOf(commodity.getCommodityType());
            c1027860ckH.LJIIJJI = commodity.getGid();
            c1027860ckH.LJIILJJIL = this.s;
            c1027860ckH.LJI = null;
            c1027860ckH.LJIILIIL = C1178790gfi.LJFF(getContext());
            c1027860ckH.LJ = C1178790gfi.LJFF(getContext());
            c1027860ckH.LJFF = null;
            c1027860ckH.LJIJ = LJJJIL().LJFF;
            c1027860ckH.LJIIZILJ = R2();
            c1027860ckH.LJJIIJ = "product_card";
            c1027860ckH.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectM2);
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            if (searchAggregateCommodity3 != null && (commodity3 = searchAggregateCommodity3.getCommodity()) != null) {
                gid = commodity3.getGid();
            } else {
                gid = null;
            }
            c1027860ckH.LJJII = gid;
            if (!U2()) {
                c1027860ckH.LJJLJLI = "product";
            }
            if (z2()) {
                SearchAggregateCommodity searchAggregateCommodity4 = this.p;
                if (searchAggregateCommodity4 != null && (awemeRawAd = searchAggregateCommodity4.getAwemeRawAd()) != null) {
                    logExtra = awemeRawAd.getLogExtra();
                }
                c1027860ckH.LJLI = logExtra;
            }
            if (Intrinsics.areEqual(v2(), "good_supermarket_retail")) {
                SearchAggregateCommodity searchAggregateCommodity5 = this.p;
                if (searchAggregateCommodity5 == null || (commodity2 = searchAggregateCommodity5.getCommodity()) == null || (recommendInfo = commodity2.getRecommendInfo()) == null || (shopInfo = recommendInfo.getShopInfo()) == null || (shopId = shopInfo.getShopId()) == null) {
                    shopId = "";
                }
                c1027860ckH.LJJLIIIJILLIZJL = shopId;
                c1027860ckH.LJJLL = buttonType;
                c1027860ckH.LJJIIJZLJL = C1178790gfi.LJFF(getContext());
                c1027860ckH.LJJIZ = C1178790gfi.LJFF(getContext());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("carrier_source", C1178790gfi.LJFF(getContext()));
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
                linkedHashMap.putAll(linkedHashMap2);
            }
            c1027860ckH.LIZIZ = linkedHashMap;
            if (!Intrinsics.areEqual(buttonType, "click_shop")) {
                c1027860ckH.LJJLJ = "click_product";
            }
            iCommerceServiceLIZIZ.logCommerceEvents("click_product", c1027860ckH);
        }
        C1222910hos c1222910hosLIZIZ = C1182090gl2.LIZIZ();
        if (c1222910hosLIZIZ != null) {
            c1222910hosLIZIZ.LIZ(this.p, LJJJIL().LJIIZILJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0YJE] */
    public BaseSearchProductOnlyViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Fragment fragment, boolean z, String str) {
        C0YN0 c0yn0LJIILIIL;
        SearchPlayerCore searchPlayerCore;
        SearchVideoDataProvider dataProvider;
        super(itemView, (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc), (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover), interfaceC872300Y3t, c0y11, new SearchVideoItemDelegate((SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover), interfaceC872300Y3t, a0Var, c0y11, itemView, AFLambdaS434S0000000_21.get$arr$(3)), str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = function2;
        this.x = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.y = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.z = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e5v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.C = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r6g);
        this.E = new Pair<>(0, 0);
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            c0yn0LJIILIIL = iCommercialFlowFeedServiceLIZ.LJIILIIL(itemView);
        } else {
            c0yn0LJIILIIL = null;
        }
        this.F = c0yn0LJIILIIL;
        this.G = Boolean.FALSE;
        this.f9377J = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(261));
        this.K = C0YT3.LIZ(fragment, Boolean.FALSE);
        final Context context = getContext();
        this.M = new C0YJP(context) { // from class: X.0YJE
            @Override // X.C0YJP, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
            public final void mobClick(String buttonType, String str2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this.l;
                if (map == null) {
                    map = baseSearchProductOnlyViewHolder.N2();
                }
                baseSearchProductOnlyViewHolder.mobClick(buttonType, str2, map);
            }
        };
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(this, str, 1));
        this.f9378O = new C896760Yzv(itemView, fragment, false);
        this.P = fragment;
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0YHA
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.C0Y3F
            public final void LJJLJLI(int i) {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.C0Y3F
            public final boolean S3() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str2, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str2, long j) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str2, boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(boolean z2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str2, boolean z2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str2, boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(float f) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str2, long j, long j2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z2);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str2) {
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str2, boolean z2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str2, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str2, int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str2) {
                SmartImageView smartImageView = this.a.i;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                this.a.G2(str2, false);
                Iterator it = ((List) this.a.f9377J.getValue()).iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(0);
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str2) {
                int iIntValue;
                int duration;
                Commodity commodity;
                MainPictureRegion mainPictureRegion;
                List<TagLabel> mainPictureLabels;
                LabelBusinessInfo labelBusinessInfo;
                SearchVideoDataProvider dataProvider2;
                C0YWY c0ywy;
                IPlayerManager iPlayerManager;
                SearchShopWindowControlInfo controlInfo;
                String replayVideoPlayStartTime;
                Integer intOrNull;
                SearchVideoDataProvider dataProvider3;
                C0YWY c0ywy2;
                SearchVideoDataProvider dataProvider4 = this.a.getDataProvider();
                if (dataProvider4 != null && (c0ywy2 = dataProvider4.g) != null) {
                    c0ywy2.LJII();
                }
                SearchVideoView searchVideoView = this.a.h;
                if (searchVideoView != null && (dataProvider3 = searchVideoView.getDataProvider()) != null) {
                    dataProvider3.LJII(C3245017o.LIZ(this.a.LJJJIL().LJII, false));
                }
                SearchAggregateCommodity searchAggregateCommodity = this.a.p;
                if (searchAggregateCommodity != null && (controlInfo = searchAggregateCommodity.getControlInfo()) != null && (replayVideoPlayStartTime = controlInfo.getReplayVideoPlayStartTime()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(replayVideoPlayStartTime)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                SearchVideoDataProvider dataProvider5 = this.a.getDataProvider();
                if (dataProvider5 != null && (iPlayerManager = dataProvider5.r) != null) {
                    duration = (int) iPlayerManager.getDuration();
                } else {
                    duration = 0;
                }
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder = this.a;
                if (duration != 0 && (dataProvider2 = baseSearchProductOnlyViewHolder.getDataProvider()) != null && (c0ywy = dataProvider2.g) != null) {
                    c0ywy.LJIIL(((iIntValue * 1000) * 100) / duration);
                }
                BaseSearchProductOnlyViewHolder baseSearchProductOnlyViewHolder2 = this.a;
                SearchAggregateCommodity searchAggregateCommodity2 = baseSearchProductOnlyViewHolder2.p;
                if (searchAggregateCommodity2 != null && (commodity = searchAggregateCommodity2.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (mainPictureLabels = mainPictureRegion.getMainPictureLabels()) != null) {
                    int i = 0;
                    for (View view : (List) baseSearchProductOnlyViewHolder2.f9377J.getValue()) {
                        int i2 = i + 1;
                        if (i < mainPictureLabels.size() && (labelBusinessInfo = mainPictureLabels.get(i).getLabelBusinessInfo()) != null && labelBusinessInfo.getNotDisplayedDuringPlay()) {
                            view.setVisibility(8);
                        }
                        i = i2;
                    }
                }
                SmartImageView smartImageView = this.a.i;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.G2(str2, true);
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
                Iterator it = ((List) this.a.f9377J.getValue()).iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(0);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        SearchVideoView searchVideoView = this.h;
        if (searchVideoView != null && (dataProvider = searchVideoView.getDataProvider()) != null) {
            dataProvider.LIZ(c0y3f);
        }
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            smartImageView.setPlaceholderImage(R.color.__res_0x7f060040);
        }
        SearchVideoView searchVideoView2 = this.h;
        InterfaceC872040Y2t core = searchVideoView2 != null ? searchVideoView2.getCore() : null;
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        SearchVideoView searchVideoView3 = this.h;
        if (searchVideoView3 != null) {
            searchVideoView3.setMCoverView(this.i);
        }
        this.Q = "";
    }
}
