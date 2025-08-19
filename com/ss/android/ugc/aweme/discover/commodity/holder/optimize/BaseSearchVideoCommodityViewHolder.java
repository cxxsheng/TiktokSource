package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.AbstractC872470Y4k;
import X.C019D;
import X.C0X68;
import X.C0Y11;
import X.C0Y3F;
import X.C0YJ5;
import X.C0YJ7;
import X.C0YJ8;
import X.C0YJ9;
import X.C0YJK;
import X.C0YNF;
import X.C0YT3;
import X.C1176270gbe;
import X.C1178790gfi;
import X.C1182090gl2;
import X.C1222910hos;
import X.C2227308hI;
import X.C3245017o;
import X.C873350Y7u;
import X.C876370YJk;
import X.C882280YcZ;
import X.C896760Yzv;
import X.C901840ZJj;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC877010YLw;
import X.InterfaceC879880YWx;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.SearchShoppingMediaModel;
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
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.LabelAnimation;
import com.ss.android.ugc.aweme.discover.model.LabelBusinessInfo;
import com.ss.android.ugc.aweme.discover.model.MainPictureRegion;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.TagLabel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.helper.imagex.CommoditySearchImageExperiments;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.productsearch.ECSearchJumpVideoDetailAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class BaseSearchVideoCommodityViewHolder extends AbstractC872470Y4k implements InterfaceC877010YLw, InterfaceC879880YWx, IPitayaCommodityCard, C0YJ9 {
    public final C0YJ8 A;
    public final C896760Yzv B;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> f9379m;
    public final String n;
    public SearchAggregateCommodity o;
    public final C0YJK p;
    public final Lazy q;
    public final ViewGroup r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public Pair<Integer, Integer> f9380t;
    public SearchResultParam u;
    public List<String> v;
    public final Lazy w;
    public boolean x;
    public int y;
    public final C901840ZJj z;

    public String C2() {
        return null;
    }

    public String G2() {
        return null;
    }

    public void I2() {
    }

    @Override // X.InterfaceC879880YWx
    public final boolean x1(SearchAggregateCommodity searchAggregateCommodity) {
        return false;
    }

    public C0YJK A2() {
        return this.p;
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return this.itemView;
    }

    @Override // X.AbstractC872470Y4k
    public final SearchVideoView t2() {
        return this.h;
    }

    public final void J2() {
        for (View view : (List) this.w.getValue()) {
            if (!Intrinsics.areEqual(view.getTag(), "find_similar_label")) {
                view.setVisibility(0);
            }
        }
    }

    public final void D2() {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        List<TagLabel> mainPictureLabels;
        LabelBusinessInfo labelBusinessInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (mainPictureLabels = mainPictureRegion.getMainPictureLabels()) != null) {
            int i = 0;
            for (View view : (List) this.w.getValue()) {
                int i2 = i + 1;
                if (i < mainPictureLabels.size() && (labelBusinessInfo = mainPictureLabels.get(i).getLabelBusinessInfo()) != null && labelBusinessInfo.getNotDisplayedDuringPlay()) {
                    view.setVisibility(8);
                }
                i = i2;
            }
        }
    }

    public final void H2() {
        C901840ZJj c901840ZJj;
        Map<String, ? extends Object> mapLIZ;
        String gid;
        Commodity commodity;
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null && (c901840ZJj = this.z) != null) {
            Long lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            SearchAggregateCommodity searchAggregateCommodity2 = this.o;
            Integer numValueOf = null;
            if (searchAggregateCommodity2 != null) {
                mapLIZ = C882280YcZ.LIZ(searchAggregateCommodity2);
            } else {
                mapLIZ = null;
            }
            int position = getPosition();
            String str = A2().LJJJIL().LJJJJJ;
            SearchAggregateCommodity searchAggregateCommodity3 = this.o;
            if (searchAggregateCommodity3 != null) {
                numValueOf = Integer.valueOf(searchAggregateCommodity3.getDocType());
            }
            SearchAggregateCommodity searchAggregateCommodity4 = this.o;
            if (searchAggregateCommodity4 == null || (commodity = searchAggregateCommodity4.getCommodity()) == null || (gid = commodity.getGid()) == null) {
                gid = "";
            }
            c901840ZJj.fl1(lValueOf, mapLIZ, position, str, "click_commodity", "click_video", numValueOf, gid, null);
        }
    }

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
        C0YJK c0yjkA2 = A2();
        C901840ZJj c901840ZJj = this.z;
        Integer numValueOf = null;
        Long lValueOf = null;
        if (c901840ZJj != null) {
            SearchAggregateCommodity searchAggregateCommodity = this.o;
            if (searchAggregateCommodity != null) {
                lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            }
            numValueOf = Integer.valueOf(c901840ZJj.dl1(String.valueOf(lValueOf)));
        }
        c0yjkA2.f2577m = numValueOf;
        A2().LIZIZ().post();
        C1222910hos c1222910hosLIZIZ = C1182090gl2.LIZIZ();
        if (c1222910hosLIZIZ != null) {
            c1222910hosLIZIZ.LIZIZ(this.o, LJJJIL().LJIIZILJ);
        }
        C901840ZJj c901840ZJj2 = this.z;
        if (c901840ZJj2 != null) {
            c901840ZJj2.Yk1(this.o, A2().LIZLLL());
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder$showSimilarProductEntrance$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseSearchResultMobEvent<?>, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, BaseSearchVideoCommodityViewHolder.class, "initComodityMobEvent", "initComodityMobEvent(Lcom/ss/android/ugc/aweme/search/mob/BaseSearchResultMobEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
            invoke2(baseSearchResultMobEvent);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(BaseSearchResultMobEvent<?> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((BaseSearchVideoCommodityViewHolder) this.receiver).F2(p0);
        }
    }

    @Override // X.InterfaceC879880YWx
    public final void I0(Long l) {
        this.B.LIZIZ(null);
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.u = searchResultParam;
    }

    public final void F2(BaseSearchResultMobEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        A2().LJIIIZ(event);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String enterFrom = C0YNF.LIZLLL(getContext());
        param.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        param.LJII = enterFrom;
        super.LJJII(param);
        C0YJK c0yjkA2 = A2();
        c0yjkA2.getClass();
        c0yjkA2.c = param;
    }

    @Override // X.C0YJ9
    public final void LLZILL(Aweme data) {
        SearchPlayerCore searchPlayerCore;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null) {
            searchAggregateCommodity.setAweme(data);
        }
        InterfaceC872040Y2t core = this.h.getCore();
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        this.h.bind(data);
        this.h.hf("search_product");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard
    public final void showSimilarProductEntrance(JSONObject jSONObject) {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        LabelAnimation labelAnimation;
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (labelAnimation = mainPictureRegion.getLabelAnimation()) != null) {
            C0X68 c0x68 = C0X68.LIZ;
            ViewGroup viewGroup = this.r;
            List list = (List) this.w.getValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            SearchAggregateCommodity searchAggregateCommodity2 = this.o;
            c0x68.getClass();
            C0X68.LJI(labelAnimation, viewGroup, list, anonymousClass1, jSONObject, searchAggregateCommodity2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        String logExtra;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        if (C0YNF.LJIJJ(this.o)) {
            ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            SearchAggregateCommodity searchAggregateCommodity = this.o;
            if (searchAggregateCommodity == null || (aweme2 = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            SearchAggregateCommodity searchAggregateCommodity2 = this.o;
            if (searchAggregateCommodity2 != null && (aweme = searchAggregateCommodity2.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            } else {
                logExtra = null;
            }
            iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra, "result_ad", "", "");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Aweme aweme;
        String str;
        C0YJ8 c0yj8;
        C0YJ5 c0yj5;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null && (str = aweme.fp) != null && (c0yj8 = this.A) != null && (c0yj5 = c0yj8.a) != null) {
            ((HashMap) c0yj5.LIZ).remove(str);
        }
        if (C0YNF.LJIJJ(this.o)) {
            ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            iLocalTestService.stopAutoSnapShotMonitor(itemView);
        }
    }

    public final String z2(int i, boolean z) {
        String str;
        Integer resultType;
        SearchAggregateCommodity searchAggregateCommodity = this.o;
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 41) {
            if (z) {
                str = "c2666.d836871";
            } else {
                str = "c6098.d918694";
            }
        } else if (z) {
            str = "c2666.d63749";
        } else {
            str = "c6098.d592962";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_i");
        sb.append(i + 1);
        return StringBuilderCache.release(sb);
    }

    public final JSONObject v2(SearchAggregateCommodity searchAggregateCommodity, String str) throws JSONException {
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", LJJJIL().LJIIL);
            jSONObject.put("search_result_id", C0YNF.LJIIIIZZ(searchAggregateCommodity));
            if (str == null) {
                str = "video_card";
            }
            jSONObject.put("search_method", str);
            if (C0YNF.LJIJJ(searchAggregateCommodity)) {
                jSONObject.put("search_enter_from_merge", C0YNF.LIZLLL(getContext()));
                Aweme aweme = searchAggregateCommodity.getAweme();
                String str2 = "";
                if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                    logExtra = "";
                }
                jSONObject.put("log_extra", logExtra);
                Aweme aweme2 = searchAggregateCommodity.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                    str2 = creativeIdStr;
                }
                jSONObject.put("value", str2);
                jSONObject.put("is_ad", "true");
            }
            if (StringUtilsKt.isNonNullOrEmpty(C2())) {
                jSONObject.put("search_method_type", C2());
            }
            if (StringUtilsKt.isNonNullOrEmpty(G2())) {
                jSONObject.putOpt("in_shop", G2());
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.bas144", "con6seap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final String w2(SearchAggregateCommodity searchAggregateCommodity, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        if (str == null) {
            str = UGCMonitor.TYPE_VIDEO;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strZ2 = z2(this.y, !Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result"));
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", str);
        JSONObject jSONObjectV2 = v2(searchAggregateCommodity, str2);
        bcmParams.put("search_params", jSONObjectV2);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectV2);
        }
        return btmSDK.createJumpSourceBtmToken(strZ2, pageFinderVia, bcmParams);
    }

    public void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        String str;
        Map<String, Object> mapCreateReportParams;
        MainPictureRegion mainPictureRegion;
        List<TagLabel> mainPictureLabels;
        MainPictureRegion mainPictureRegion2;
        Integer onlyServerIcon;
        ConstraintLayout.LayoutParams layoutParams;
        float imageRatio;
        SearchVideoDataProvider dataProvider;
        IECImageService iECImageService;
        String image;
        Commodity commodity;
        Video video;
        UrlModel originCover;
        PageFinder pageFinderVia;
        Aweme aweme;
        String str2;
        C0YJ8 c0yj8;
        C0YJ5 c0yj5;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        this.y = i;
        this.o = searchAggregateCommodity;
        C873350Y7u c873350Y7uE = this.l.e();
        if (c873350Y7uE != null) {
            c873350Y7uE.n = searchAggregateCommodity.getAweme();
        }
        SearchVideoDataProvider dataProvider2 = getDataProvider();
        if (dataProvider2 != null) {
            dataProvider2.x = LJJJIL();
        }
        C873350Y7u c873350Y7uE2 = this.l.e();
        if (c873350Y7uE2 != null) {
            c873350Y7uE2.n = searchAggregateCommodity.getAweme();
        }
        s2(i);
        C0YJK c0yjkA2 = A2();
        if (Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")) {
            str = "ec_result";
        } else {
            str = "ec_recommend";
        }
        boolean z = true;
        c0yjkA2.LLJJJ(searchAggregateCommodity, i, str, C876370YJk.LIZLLL(getContext(), z2(i, !Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")), C2()));
        if (Intrinsics.areEqual(searchAggregateCommodity.isAutoPlay(), Boolean.TRUE) && (aweme = searchAggregateCommodity.getAweme()) != null) {
            if (aweme.isBrief && (str2 = aweme.fp) != null && (c0yj8 = this.A) != null && (c0yj5 = c0yj8.a) != null) {
                ((HashMap) c0yj5.LIZ).put(str2, this);
            }
            this.h.bind(aweme);
            this.h.hf("search_product");
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        if (this.o != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strZ2 = z2(this.y, !Intrinsics.areEqual(r0.getLevel(), "nature_result"));
            if (StringExtKt.isNotNullOrEmpty(this.n)) {
                pageFinderVia = PageFinder.via(this.n);
            } else {
                pageFinderVia = PageFinder.via(this.itemView);
            }
            Intrinsics.checkNotNull(pageFinderVia);
            mapCreateReportParams = btmSDK.createReportParams(strZ2, pageFinderVia);
        } else {
            mapCreateReportParams = null;
        }
        itemMobParamLJJJIL.LJJLJ = mapCreateReportParams;
        final Aweme aweme2 = searchAggregateCommodity.getAweme();
        final SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            if (ECSearchJumpVideoDetailAB.LIZ() != 0 && aweme2 != null && (video = aweme2.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
                Lighten.load(C2227308hI.LIZ(originCover)).loadBitmap();
            }
            if (C019D.LIZ() && (iECImageService = (IECImageService) ServiceManager.get().getService(IECImageService.class)) != null) {
                IECImageCallerContext iECImageCallerContextGenerateCallerContext = iECImageService.generateCallerContext("commodity_search", "video_commodity_view");
                SearchAggregateCommodity searchAggregateCommodity2 = this.o;
                if (searchAggregateCommodity2 == null || (commodity = searchAggregateCommodity2.getCommodity()) == null || (image = commodity.getImage()) == null) {
                    image = "";
                }
                iECImageService.bindImage((GenericDraweeView) smartImageView, image, (ImageRequest) null, iECImageCallerContextGenerateCallerContext, this.f9380t.getFirst(), this.f9380t.getSecond(), (Bitmap.Config) null, (Postprocessor) null, (ControllerListener<? super ImageInfo>) null, true, (Priority) null, (Function1<? super DraweeController, Unit>) null);
            } else {
                TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.0YJH
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String d = "SearchVideoCommodityViewHolder";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Commodity commodity2;
                        String image2;
                        Commodity commodity3;
                        if (aweme2 != null && this.i2() != null) {
                            BaseSearchVideoCommodityViewHolder baseSearchVideoCommodityViewHolder = this;
                            SmartImageView smartImageView2 = smartImageView;
                            String str3 = this.d;
                            String image3 = null;
                            if (CommoditySearchImageExperiments.LIZ()) {
                                C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "video_commodity_view");
                                SearchAggregateCommodity searchAggregateCommodity3 = baseSearchVideoCommodityViewHolder.o;
                                if (searchAggregateCommodity3 == null || (commodity3 = searchAggregateCommodity3.getCommodity()) == null || (image2 = commodity3.getImage()) == null) {
                                    image2 = "";
                                }
                                C1886730z5Y.LIZ(smartImageView2, image2, c1212410hXw, Integer.valueOf(smartImageView2.getWidth()), Integer.valueOf(smartImageView2.getHeight()), ReportExperiment.MASK_REPORT);
                                return;
                            }
                            SearchAggregateCommodity searchAggregateCommodity4 = baseSearchVideoCommodityViewHolder.o;
                            if (searchAggregateCommodity4 != null && (commodity2 = searchAggregateCommodity4.getCommodity()) != null) {
                                image3 = commodity2.getImage();
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(image3, CollectionsKt__CollectionsJVMKt.listOf(image3)));
                            lightenImageRequestBuilderLoad.callerId(str3);
                            lightenImageRequestBuilderLoad.resize(smartImageView2.getWidth(), smartImageView2.getHeight());
                            lightenImageRequestBuilderLoad.into(smartImageView2);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                });
            }
        }
        SearchVideoView searchVideoView = this.h;
        if (searchVideoView != null && (dataProvider = searchVideoView.getDataProvider()) != null) {
            dataProvider.LJII(C3245017o.LIZ(LJJJIL().LJII, false));
        }
        ViewGroup viewGroup = this.r;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            Commodity commodity2 = searchAggregateCommodity.getCommodity();
            if (commodity2 != null) {
                imageRatio = commodity2.getImageRatio();
            } else {
                imageRatio = 1.0f;
            }
            layoutParams.dimensionRatio = String.valueOf(imageRatio);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
        this.B.LIZ(searchAggregateCommodity, LJJJIL(), this.x);
        u2(searchAggregateCommodity, i, null, null);
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        if (commodity3 == null || (mainPictureRegion2 = commodity3.getMainPictureRegion()) == null || (onlyServerIcon = mainPictureRegion2.getOnlyServerIcon()) == null || onlyServerIcon.intValue() != 1) {
            z = false;
        }
        if (z) {
            View view = this.s;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            View view2 = this.s;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        List list = (List) this.w.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        }
        Commodity commodity4 = searchAggregateCommodity.getCommodity();
        if (commodity4 != null && (mainPictureRegion = commodity4.getMainPictureRegion()) != null && (mainPictureLabels = mainPictureRegion.getMainPictureLabels()) != null) {
            for (TagLabel tagLabel : mainPictureLabels) {
                C0X68 c0x68 = C0X68.LIZ;
                ViewGroup viewGroup2 = this.r;
                BaseSearchVideoCommodityViewHolder$bindMainPictureLabel$1 baseSearchVideoCommodityViewHolder$bindMainPictureLabel$1 = new BaseSearchVideoCommodityViewHolder$bindMainPictureLabel$1(this);
                SearchAggregateCommodity searchAggregateCommodity3 = this.o;
                c0x68.getClass();
                View viewLIZ = C0X68.LIZ(tagLabel, viewGroup2, baseSearchVideoCommodityViewHolder$bindMainPictureLabel$1, searchAggregateCommodity3);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                    ((List) this.w.getValue()).add(viewLIZ);
                }
            }
        }
        C901840ZJj c901840ZJj = this.z;
        if (c901840ZJj != null) {
            SearchAggregateCommodity searchAggregateCommodity4 = this.o;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c901840ZJj.bl1(searchAggregateCommodity4, itemView);
        }
    }

    public final void u2(SearchAggregateCommodity searchAggregateCommodity, int i, String str, String str2) throws JSONException {
        Commodity commodity;
        String authorUid;
        String gid;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        if (str == null) {
            str = UGCMonitor.TYPE_VIDEO;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!C876370YJk.LIZ(itemView, C2()) || (commodity = searchAggregateCommodity.getCommodity()) == null) {
            return;
        }
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("commodity_type", Long.valueOf(commodity.getCommodityType()));
        pairArr[1] = TuplesKt.to("commodity_id", commodity.getGid());
        Aweme aweme = searchAggregateCommodity.getAweme();
        String groupId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        pairArr[3] = TuplesKt.to("source_page", C1178790gfi.LJFF(getContext()));
        pairArr[4] = TuplesKt.to("enter_from", C1178790gfi.LJFF(getContext()));
        Aweme aweme2 = searchAggregateCommodity.getAweme();
        if (aweme2 != null) {
            groupId = aweme2.getGroupId();
        }
        pairArr[5] = TuplesKt.to("group_id", groupId);
        pairArr[6] = TuplesKt.to("search_keyword", LJJJIL().LJFF);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("impr_id", C1176270gbe.LIZLLL());
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        pairArr[7] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        pairArr[8] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(v2(searchAggregateCommodity, str2)));
        pairArr[9] = TuplesKt.to("product_id", commodity.getGid());
        pairArr[10] = TuplesKt.to("carrier_source", C1178790gfi.LJFF(getContext()));
        Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 == null || (gid = commodity2.getGid()) == null) {
            gid = "";
        }
        SearchShoppingMediaModel searchShoppingMediaModel = new SearchShoppingMediaModel(gid, C0YNF.LJIJJ(searchAggregateCommodity) ? 1 : 0, str, 0);
        searchShoppingMediaModel.getExtraInfo().putAll(mapMutableMapOf);
        BstBindBuilder bstBindBuilder = new BstBindBuilder();
        bstBindBuilder.setView(this.itemView);
        bstBindBuilder.setBtm(z2(i, !Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")));
        bstBindBuilder.setModel(searchShoppingMediaModel);
        bstBindBuilder.setUniqueKey(searchAggregateCommodity);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("type", str);
        bstBindBuilder.setBcmUnitDescription(bcmParams);
        BstBindItem bstBindItemBuild = bstBindBuilder.build();
        if (bstBindItemBuild != null) {
            BstSDK.bindView(bstBindItemBuild);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseSearchVideoCommodityViewHolder(View itemView, Function2<? super SearchAggregateCommodity, ? super RecyclerView.ViewHolder, Unit> function2, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Fragment fragment, String str) {
        SearchPlayerCore searchPlayerCore;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        super(itemView, (SearchVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, interfaceC872300Y3t, c0y11, new SearchVideoItemDelegate((SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover), interfaceC872300Y3t, a0Var, c0y11, itemView, AFLambdaS434S0000000_21.get$arr$(4)));
        this.f9379m = function2;
        this.n = str;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = new C0YJK(context);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 403));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4jm_res_0x7f0ac62d);
        this.f9380t = new Pair<>(0, 0);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(262));
        this.y = -1;
        this.z = C0YT3.LIZ(fragment, Boolean.FALSE);
        this.A = C0YJ7.LIZ(getContext());
        this.B = new C896760Yzv(itemView, fragment, false);
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0Y4s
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
            public final void onBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str2, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(boolean z) {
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
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, boolean z) {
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
            public final void onSeekEnd(String str2, boolean z) {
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

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str2) {
                this.a.D2();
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
                if (ECSearchJumpVideoDetailAB.LIZ() == 0 || !StringUtilsKt.isNonNullOrEmpty(C872560Y4t.LIZ) || !Intrinsics.areEqual(C872560Y4t.LIZ, str2)) {
                    this.a.i.setVisibility(0);
                }
                this.a.J2();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.I2();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject) {
                this.a.J2();
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        SearchVideoDataProvider dataProvider = this.h.getDataProvider();
        if (dataProvider != null) {
            dataProvider.LIZ(c0y3f);
        }
        this.i.setPlaceholderImage(R.color.__res_0x7f060040);
        InterfaceC872040Y2t core = this.h.getCore();
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        this.h.setMCoverView(this.i);
    }
}
