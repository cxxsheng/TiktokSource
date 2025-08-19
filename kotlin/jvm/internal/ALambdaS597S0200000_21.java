package kotlin.jvm.internal;

import X.C0YG0;
import X.C0YG3;
import X.C0YG4;
import X.C0YNF;
import X.C0YR2;
import X.C1197400h9j;
import X.C1214220har;
import X.C1509930pHo;
import X.C1B0H;
import X.C3248017r;
import X.C8398039t;
import X.C860320XiF;
import X.C861140XjZ;
import X.C861570XkG;
import X.C862500Xll;
import X.C862750XmA;
import X.C874000YAh;
import X.C875420YFt;
import X.C892340Ysn;
import X.C896940Z0n;
import X.C896960Z0p;
import X.InterfaceC1992507kW;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdEcomSceneIdExperiment;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewSlidesPhotosPresenter;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGoodsInfo;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGraphics;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS597S0200000_21 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(SearchNewSlidesPhotosPresenter searchNewSlidesPhotosPresenter, SearchCardParams searchCardParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchNewSlidesPhotosPresenter;
        this.l0 = searchCardParams;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(C875420YFt c875420YFt, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = c875420YFt;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS597S0200000_21(SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper, SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper2, Function2<? super Integer, ? super View, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = searchPhotoAlbumOptHelper;
        this.l0 = searchPhotoAlbumOptHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchMixVideoViewHolderExperiment1;
        this.l0 = aweme;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        ((SearchPhotoAlbumOptHelper) aLambdaS597S0200000_21.l1).LIZ = iIntValue;
        Function2 function2 = (Function2) aLambdaS597S0200000_21.l0;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iIntValue), view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) throws JSONException {
        String str;
        String key = (String) obj;
        String str2 = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> extra = ((LiveLogParam) aLambdaS597S0200000_21.l1).getExtra();
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        extra.put(key, str);
        ((JSONObject) aLambdaS597S0200000_21.l0).put(key, str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) throws JSONException {
        String str;
        String key = (String) obj;
        String str2 = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> extra = ((LiveLogParam) aLambdaS597S0200000_21.l1).getExtra();
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        extra.put(key, str);
        ((JSONObject) aLambdaS597S0200000_21.l0).put(key, str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(C1197400h9j c1197400h9j, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1197400h9j;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) {
        String string;
        SearchCommodityAdGoodsInfo info = (SearchCommodityAdGoodsInfo) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        ItemMobParam itemMobParamLJJJIL = ((C875420YFt) aLambdaS597S0200000_21.l1).LJJJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) aLambdaS597S0200000_21.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d58089", pageFinderVia);
        PageFinder pageFinderVia2 = PageFinder.via((View) aLambdaS597S0200000_21.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88580.d58089", pageFinderVia2, null);
        C875420YFt c875420YFt = (C875420YFt) aLambdaS597S0200000_21.l1;
        String promotionId = info.getPromotionId();
        int i = iIntValue + 1;
        if (strCreateJumpSourceBtmToken == null) {
            strCreateJumpSourceBtmToken = "";
        }
        c875420YFt.x2(i, promotionId, "product_detail", strCreateJumpSourceBtmToken);
        Context context = ((C875420YFt) aLambdaS597S0200000_21.l1).getContext();
        ItemMobParam itemMobParamLJJJIL2 = ((C875420YFt) aLambdaS597S0200000_21.l1).LJJJIL();
        C875420YFt c875420YFt2 = (C875420YFt) aLambdaS597S0200000_21.l1;
        AwemeRawAd awemeRawAd = c875420YFt2.o;
        Long lLJFF = C0YG4.LJFF(c875420YFt2.k);
        if (lLJFF != null) {
            string = lLJFF.toString();
        } else {
            string = null;
        }
        C0YG4.LJIIJJI(context, itemMobParamLJJJIL2, awemeRawAd, "click_live_goods", string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        View clickView = (View) obj2;
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        if (SearchAlbumJumpStyleAB.LIZ()) {
            Context context = ((SearchMixVideoViewHolderExperiment1) aLambdaS597S0200000_21.l1).getContext();
            if (context != null) {
                SearchMixVideoViewHolderExperiment1 searchMixVideoViewHolderExperiment1 = (SearchMixVideoViewHolderExperiment1) aLambdaS597S0200000_21.l1;
                SearchPhotoAlbumOptHelper.LIZJ(searchMixVideoViewHolderExperiment1.A7, searchMixVideoViewHolderExperiment1.K5, clickView, (Aweme) aLambdaS597S0200000_21.l0, context, searchMixVideoViewHolderExperiment1.LJJJIL(), Integer.valueOf(iIntValue), null, null, null, null, 1984);
                searchMixVideoViewHolderExperiment1.l6("click_photo", false);
            }
        } else {
            ((SearchMixVideoViewHolderExperiment1) aLambdaS597S0200000_21.l1).I3();
        }
        C862500Xll c862500Xll = ((SearchMixVideoViewHolderExperiment1) aLambdaS597S0200000_21.l1).B7;
        if (c862500Xll != null) {
            c862500Xll.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(C0YG0 c0yg0, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0yg0;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(PhotoSearchResultFragment photoSearchResultFragment, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = photoSearchResultFragment;
        this.l0 = context;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObjectConstructImageEntranceInfoParams;
        String logExtra;
        C0YG3 c0yg3LLLLLZL;
        SearchData searchAdData;
        SearchData searchAdData2;
        C0YG3 c0yg3LLLLLZL2;
        SearchCommodityAdGraphics info = (SearchCommodityAdGraphics) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(info, "info");
        ItemMobParam itemMobParamLJJJIL = ((C0YG0) aLambdaS597S0200000_21.l1).LJJJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) aLambdaS597S0200000_21.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d716617", pageFinderVia);
        PageFinder pageFinderVia2 = PageFinder.via((View) aLambdaS597S0200000_21.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        String ecomSceneId = null;
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88580.d716617", pageFinderVia2, null);
        Context context = ((View) aLambdaS597S0200000_21.l0).getContext();
        C1B0H c1b0h = new C1B0H(info.getOpenUrl());
        c1b0h.LIZIZ("previous_page", C0YNF.LJIIJJI(((View) aLambdaS597S0200000_21.l0).getContext()));
        JSONObject jSONObject = new JSONObject();
        C0YG0 c0yg0 = (C0YG0) aLambdaS597S0200000_21.l1;
        Context context2 = c0yg0.getContext();
        ItemMobParam itemMobParamLJJJIL2 = c0yg0.LJJJIL();
        AwemeRawAd awemeRawAd = c0yg0.x;
        Intrinsics.checkNotNullParameter(context2, "context");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        String ecomSceneId2 = null;
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL2 = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            jSONObjectConstructImageEntranceInfoParams = c0yg3LLLLLZL2.constructImageEntranceInfoParams(context2, itemMobParamLJJJIL2, awemeRawAd);
        } else {
            jSONObjectConstructImageEntranceInfoParams = null;
        }
        Intrinsics.checkNotNull(jSONObjectConstructImageEntranceInfoParams);
        jSONObject.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectConstructImageEntranceInfoParams));
        c1b0h.LIZIZ("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject2 = new JSONObject();
        AwemeRawAd awemeRawAd2 = ((C0YG0) aLambdaS597S0200000_21.l1).x;
        if (awemeRawAd2 != null) {
            logExtra = awemeRawAd2.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject2.put("log_extra", logExtra);
        c1b0h.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        if (strCreateJumpSourceBtmToken == null) {
            strCreateJumpSourceBtmToken = "";
        }
        c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
        c1b0h.LIZ(1, "is_from_ad");
        c1b0h.LIZ(1, "enable_common_ad_track");
        c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YG4.LIZJ(((C0YG0) aLambdaS597S0200000_21.l1).getContext(), ((C0YG0) aLambdaS597S0200000_21.l1).LJJJIL(), ((C0YG0) aLambdaS597S0200000_21.l1).x)));
        C0YG0 c0yg02 = (C0YG0) aLambdaS597S0200000_21.l1;
        if (SearchAdEcomSceneIdExperiment.LIZ()) {
            JSONObject jSONObject3 = new JSONObject();
            AwemeRawAd awemeRawAd3 = c0yg02.x;
            if (awemeRawAd3 != null && (searchAdData2 = awemeRawAd3.getSearchAdData()) != null) {
                ecomSceneId = searchAdData2.getEcomSceneId();
            }
            if (StringExtKt.isNotNullOrEmpty(ecomSceneId)) {
                AwemeRawAd awemeRawAd4 = c0yg02.x;
                if (awemeRawAd4 != null && (searchAdData = awemeRawAd4.getSearchAdData()) != null) {
                    ecomSceneId2 = searchAdData.getEcomSceneId();
                }
                jSONObject3.put("ecom_scene_id", ecomSceneId2);
            }
            c1b0h.LIZIZ("pass_through_api", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
        SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
        AwemeRawAd awemeRawAd5 = ((C0YG0) aLambdaS597S0200000_21.l1).x;
        int i = iIntValue + 1;
        ISearchService iSearchServiceLIZIZ2 = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ2 != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ2.LLLLLZL()) != null) {
            c0yg3LLLLLZL.logBrandClickOuter(awemeRawAd5, "image", i);
        }
        C0YG4.LJIIJJI(((C0YG0) aLambdaS597S0200000_21.l1).getContext(), ((C0YG0) aLambdaS597S0200000_21.l1).LJJJIL(), ((C0YG0) aLambdaS597S0200000_21.l1).x, "click_head_pic", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) {
        BulletContainerView view = (BulletContainerView) obj;
        CacheType type = (CacheType) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).f.setBulletContainerView(view);
        String sessionId = null;
        if (C896940Z0n.LIZ[type.ordinal()] == 1) {
            SearchWebViewContainer searchWebViewContainer = (SearchWebViewContainer) aLambdaS597S0200000_21.l1;
            searchWebViewContainer.q = true;
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, searchWebViewContainer);
            contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, searchWebViewContainer);
            contextProviderFactory.registerHolder(DynamicCardContext.class, searchWebViewContainer.d);
            SearchWebViewContainer searchWebViewContainer2 = (SearchWebViewContainer) aLambdaS597S0200000_21.l1;
            BulletContext bulletContext = searchWebViewContainer2.LIZJ().getBulletContext();
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            }
            C1509930pHo.LIZ(sessionId).merge(contextProviderFactory);
            searchWebViewContainer2.LIZJ().getProviderFactory().merge(contextProviderFactory);
            BulletContainerView bulletContainerViewLIZJ = ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ();
            int i = C1214220har.f;
            Context context = ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).f.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            bulletContainerViewLIZJ.setActivityWrapper(C896960Z0p.LIZ(context));
            BulletContext bulletContext2 = ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ().getBulletContext();
            if (bulletContext2 != null) {
                bulletContext2.setContext(((SearchWebViewContainer) aLambdaS597S0200000_21.l1).f.getContext());
            }
            ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ().addLifeCycleListener(((SearchWebViewContainer) aLambdaS597S0200000_21.l1).x);
            ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ().onFetchFromPreRenderPool();
            ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LJIILIIL();
        } else {
            Set<String> set = C3248017r.LIZ;
            if (C3248017r.LIZ(((C892340Ysn) aLambdaS597S0200000_21.l0).a)) {
                BulletContainerView bulletContainerViewLIZJ2 = ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ();
                int i2 = C1214220har.f;
                bulletContainerViewLIZJ2.bind("SearchWebViewContainerWrapper");
            }
            BulletContainerView bulletContainerViewLIZJ3 = ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).LIZJ();
            SearchWebViewContainer searchWebViewContainer3 = (SearchWebViewContainer) aLambdaS597S0200000_21.l1;
            String str = ((C892340Ysn) aLambdaS597S0200000_21.l0).a;
            searchWebViewContainer3.getClass();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            SearchWebViewContainer searchWebViewContainer4 = (SearchWebViewContainer) aLambdaS597S0200000_21.l1;
            searchWebViewContainer4.getClass();
            ContextProviderFactory contextProviderFactory2 = new ContextProviderFactory();
            contextProviderFactory2.registerHolder(InterfaceC373400Edj.class, searchWebViewContainer4);
            contextProviderFactory2.registerHolder(InterfaceC893040Ytv.class, searchWebViewContainer4);
            contextProviderFactory2.registerHolder(DynamicCardContext.class, searchWebViewContainer4.d);
            bulletContainerViewLIZJ3.loadUri(uri, null, contextProviderFactory2, ((SearchWebViewContainer) aLambdaS597S0200000_21.l1).x);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(SearchWebViewContainer searchWebViewContainer, C892340Ysn c892340Ysn, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchWebViewContainer;
        this.l0 = c892340Ysn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS597S0200000_21 aLambdaS597S0200000_21, Object obj, Object obj2) throws JSONException {
        QLiveData<C861570XkG> qLiveData;
        int i;
        int i2;
        ItemMobParam itemMobParam;
        ShortAnswer shortAnswer;
        Integer numValueOf;
        int size;
        DcmInfo dcmInfo;
        String aid;
        String authorUid;
        String str;
        String str2;
        String aid2;
        String str3;
        int i3;
        String contentText;
        ItemMobParam itemMobParamLIZJ;
        ItemMobParam itemMobParamLIZJ2;
        List<ImageUrlStruct> list;
        VideoAbstract videoAbstract;
        int iIntValue = ((Number) obj).intValue();
        View clickView = (View) obj2;
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        String str4 = null;
        if (SearchAlbumJumpStyleAB.LIZ()) {
            SearchNewSlidesPhotosPresenter searchNewSlidesPhotosPresenter = (SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1;
            SearchPhotoAlbumOptHelper.LIZJ(searchNewSlidesPhotosPresenter.j, searchNewSlidesPhotosPresenter.getView(), clickView, ((SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1).getAweme(), QPresenterKt.getContext((SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1), ((SearchCardParams) aLambdaS597S0200000_21.l0).LIZJ(), Integer.valueOf(iIntValue), null, null, null, null, 1984);
        } else {
            SearchNewSlidesPhotosPresenter searchNewSlidesPhotosPresenter2 = (SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1;
            C861140XjZ c861140XjZ = (C861140XjZ) searchNewSlidesPhotosPresenter2.getQContext().vmOfManager(C861140XjZ.class);
            if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
                C861570XkG c861570XkG = new C861570XkG(null, 65535);
                c861570XkG.LJIIJJI = Integer.valueOf(searchNewSlidesPhotosPresenter2.j.LIZ);
                qLiveData.postValue(c861570XkG);
            }
        }
        SearchNewSlidesPhotosPresenter searchNewSlidesPhotosPresenter3 = (SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1;
        int iLIZ = C860320XiF.LIZ(searchNewSlidesPhotosPresenter3.getAweme());
        int i4 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        SearchCardParams searchCardParams = searchNewSlidesPhotosPresenter3.h;
        if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        boolean misLongDesc = ((MaxLinesEllipsizeEndTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchNewSlidesPhotosPresenter3.getQContext().getUiManager().rootView(), R.id.tv_desc)).getMisLongDesc();
        Aweme aweme = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
            shortAnswer = videoAbstract.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        SearchCardParams searchCardParams2 = searchNewSlidesPhotosPresenter3.h;
        if (searchCardParams2 != null) {
            numValueOf = Integer.valueOf(searchCardParams2.p);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJZ(SearchCardMobHelper.LIZLLL(searchNewSlidesPhotosPresenter3.getAweme()));
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_photo");
        Aweme aweme2 = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme2 != null && (list = aweme2.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(searchNewSlidesPhotosPresenter3.getAweme(), "search_result_click", itemMobParam.LJII, itemMobParam));
        SearchResultClickMobEvent searchResultClickMobEvent = searchResultClickMobEventLIZIZ;
        Aweme aweme3 = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme3 != null) {
            dcmInfo = aweme3.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        searchResultClickMobEvent.LJJIJ(dcmInfo, false);
        Aweme aweme4 = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEvent.LJJIJIL(aid);
        searchResultClickMobEvent.LJJII(searchNewSlidesPhotosPresenter3.getView(), "a1128.b9768.c009510.d0");
        Aweme aweme5 = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEvent.LJ("author_id", authorUid, c8398039t);
        if (misLongDesc) {
            str = "long_text";
        } else {
            str = "short_text";
        }
        searchResultClickMobEvent.LJ("with_feature", str, c8398039t);
        searchResultClickMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(searchNewSlidesPhotosPresenter3.getAweme()), c8398039t);
        searchResultClickMobEvent.LJ("is_red", String.valueOf(i2), c8398039t);
        searchResultClickMobEvent.LJ("is_bold", String.valueOf(i), c8398039t);
        searchResultClickMobEvent.LJ("video_tag", C874000YAh.LJ(searchNewSlidesPhotosPresenter3.getAweme()), c8398039t);
        Pair[] pairArr = new Pair[1];
        JSONObject jSONObject = new JSONObject();
        SearchCardParams searchCardParams3 = searchNewSlidesPhotosPresenter3.h;
        if (searchCardParams3 != null && (itemMobParamLIZJ2 = searchCardParams3.LIZJ()) != null) {
            str2 = itemMobParamLIZJ2.LJIIL;
        } else {
            str2 = null;
        }
        jSONObject.put("search_id", str2);
        Aweme aweme6 = searchNewSlidesPhotosPresenter3.getAweme();
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        jSONObject.put("search_result_id", aid2);
        SearchCardParams searchCardParams4 = searchNewSlidesPhotosPresenter3.h;
        if (searchCardParams4 != null && (itemMobParamLIZJ = searchCardParams4.LIZJ()) != null) {
            str3 = itemMobParamLIZJ.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("search_keyword", str3);
        jSONObject.put("enter_from", "general_search");
        jSONObject.put("token_type", SearchCardMobHelper.LIZLLL(searchNewSlidesPhotosPresenter3.getAweme()));
        pairArr[0] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (mapHashMapOf != null) {
            str4 = (String) mapHashMapOf.get("search_params");
        }
        searchResultClickMobEvent.LJ("search_params", str4, c8398039t);
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        searchResultClickMobEvent.LJ("has_topic_sentence", String.valueOf(i3 ^ 1), c8398039t);
        if (shortAnswer == null) {
            i4 = 0;
        }
        searchResultClickMobEvent.LJ("is_search_selected", String.valueOf(i4), c8398039t);
        searchResultClickMobEvent.post();
        C862500Xll c862500Xll = ((SearchNewSlidesPhotosPresenter) aLambdaS597S0200000_21.l1).l;
        if (c862500Xll != null) {
            c862500Xll.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0304, code lost:
    
        if (r5.equals("click_optimize_live") == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x030c, code lost:
    
        if (r5.equals("shop_window_live_commodity_card") == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0310, code lost:
    
        r13 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0248  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v85, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS597S0200000_21 r29, java.lang.Object r30, java.lang.Object r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS597S0200000_21.invoke$8(kotlin.jvm.internal.ALambdaS597S0200000_21, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ef, code lost:
    
        if (r5.equals("shop_window_live_commodity_card") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02f3, code lost:
    
        r12 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02e7, code lost:
    
        if (r5.equals("click_optimize_live") == false) goto L64;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0230  */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS597S0200000_21 r28, java.lang.Object r29, java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS597S0200000_21.invoke$9(kotlin.jvm.internal.ALambdaS597S0200000_21, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS597S0200000_21(LiveLogParam liveLogParam, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = liveLogParam;
        this.l0 = jSONObject;
    }
}
