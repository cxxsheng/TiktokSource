package com.bytedance.android.shopping.mall.homepage.card.video;

import X.C0CX7;
import X.C0N1J;
import X.C0N28;
import X.C0N29;
import X.C0N2Y;
import X.C0N30;
import X.C0N38;
import X.C0XNL;
import X.C583840MoN;
import X.C589700Mxp;
import X.C589800Mxz;
import X.C591040Mzz;
import X.C591350N1e;
import X.C591670N2k;
import X.C591690N2m;
import X.C591760N2t;
import X.C591820N2z;
import X.C619990ODi;
import X.InterfaceC585640MrH;
import X.InterfaceC590800Mzb;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.ui.IHybridVideoBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedConstraintLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.LiveHeaderView;
import com.bytedance.android.shopping.mall.homepage.card.common.ProductView;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardModel;
import com.bytedance.android.shopping.mall.homepage.tools.LastActionRecorderKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class NativeVideoCard extends BaseViewHolder implements InterfaceC590800Mzb {
    public final C583840MoN A;
    public final String B;
    public IECLynxCard C;
    public final Lazy C1;
    public IECLynxCard D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public boolean H0;
    public final Lazy H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f7183J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f7184O;
    public final Lazy P;
    public long P0;
    public final Lazy P1;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy T1;
    public LiveHeaderView U;
    public final FeedBackWidget V;
    public long V0;
    public VideoCardData W;

    /* renamed from: X, reason: collision with root package name */
    public VideoCardModel f7185X;

    /* renamed from: Y, reason: collision with root package name */
    public IHybridVideoBoxView f7186Y;
    public String Z;
    public String b1;
    public boolean g1;
    public final /* synthetic */ C0N28 p;
    public final C0N29 p1;
    public final boolean q;
    public final Integer r;
    public final C0N38 s;

    /* renamed from: t, reason: collision with root package name */
    public final C591040Mzz f7187t;
    public final C0N1J u;
    public final Lazy u1;
    public final String v;
    public final Lazy v1;
    public final String w;
    public final Function0<Unit> x;
    public float x1;
    public final boolean y;
    public final AObjectS152S0100000_14 y1;
    public final MutableLiveData<Float> z;

    @Override // X.InterfaceC590800Mzb
    public final View LLLJL() {
        return this.p.LLLJL();
    }

    @Override // X.InterfaceC590800Mzb
    public final void c(LottieAnimationView view, FrameLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.p.c(view, lp);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void j2() {
        I2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final boolean xmlFromPreload() {
        return this.y;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x08b3  */
    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r24, java.lang.String r25, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO.ECHybridListItemConfig r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard.onBind(java.lang.Object, java.lang.String, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO$ECHybridListItemConfig):void");
    }

    static {
        new Object() { // from class: X.0N3C
        };
    }

    public final FrameLayout A2() {
        Object value = this.K.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void h2() {
        IHybridVideoBoxView iHybridVideoBoxView = this.f7186Y;
        if (iHybridVideoBoxView != null) {
            iHybridVideoBoxView.LIZJ(new ALambdaS898S0100000_14(this, 260));
        }
    }

    public final BottomInfoView m2() {
        Object value = this.P.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BottomInfoView) value;
    }

    public final FrameLayout o2() {
        Object value = this.L.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        super.onShow();
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null) {
            itemData.I = false;
        }
    }

    public final ProductView p2() {
        Object value = this.N.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductView) value;
    }

    public final ECRoundedConstraintLayout q2() {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECRoundedConstraintLayout) value;
    }

    public final SimpleDraweeView r2() {
        Object value = this.G.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final TextView s2() {
        Object value = this.I.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final SimpleDraweeView t2() {
        Object value = this.f7183J.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final TextView u2() {
        Object value = this.M.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final View v2() {
        Object value = this.S.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ImageView w2() {
        Object value = this.R.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final FrameLayout x2() {
        Object value = this.F.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout z2() {
        Object value = this.Q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final void F2() {
        Lazy lazy = BigFontAdapter.LIZ;
        if (BigFontAdapter.LIZJ(ToolsKt.LJIIIZ(this))) {
            BigFontAdapter.LJ(v2(), 6);
            m2().E1();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        D2();
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C589700Mxp.LJFF((View) value);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        if (this.g1 && this.q) {
            this.g1 = false;
        } else {
            D2();
        }
    }

    public final void D2() {
        IHybridVideoBoxView iHybridVideoBoxView = this.f7186Y;
        if (iHybridVideoBoxView == null) {
            return;
        }
        iHybridVideoBoxView.LJI();
        IHybridVideoBoxView iHybridVideoBoxView2 = this.f7186Y;
        if (iHybridVideoBoxView2 != null) {
            iHybridVideoBoxView2.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(x2(), this.f7186Y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(x2());
        this.f7186Y = null;
        setPlayState(IHybridListViewHolder.ECCardPlayState.IDLE);
        this.k = false;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        new C619990ODi(x2(), this.p1, ToolsKt.LJIIIZ(this)).LIZ();
        new C619990ODi(p2(), this.p1, ToolsKt.LJIIIZ(this)).LIZ();
        F2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        MutableLiveData<Float> mutableLiveData;
        super.onRelease();
        IECLynxCard iECLynxCard = this.C;
        if (iECLynxCard != null) {
            iECLynxCard.release();
        }
        this.C = null;
        q2().f = null;
        if (((Boolean) this.C1.getValue()).booleanValue() && (mutableLiveData = this.z) != null) {
            mutableLiveData.removeObserver(this.y1);
        }
    }

    public final void C2() {
        Object objCarryRCInfoWindVaneParams;
        CommonData.WindVaneEventData windVaneData;
        String windVaneSchema;
        Pair[] pairArr = new Pair[3];
        VideoCardData videoCardData = this.W;
        CommonData.WindVaneEventData windVaneData2 = null;
        if (videoCardData != null) {
            objCarryRCInfoWindVaneParams = videoCardData.carryRCInfoWindVaneParams();
        } else {
            objCarryRCInfoWindVaneParams = null;
        }
        pairArr[0] = TuplesKt.to("wind_vane_params", objCarryRCInfoWindVaneParams);
        pairArr[1] = TuplesKt.to("index", Integer.valueOf(ToolsKt.LJFF(this)));
        pairArr[2] = TuplesKt.to("section_index", Integer.valueOf(ToolsKt.LJIILJJIL(this)));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        VideoCardData videoCardData2 = this.W;
        if (videoCardData2 != null && (windVaneData = videoCardData2.getWindVaneData()) != null && (windVaneSchema = windVaneData.getWindVaneSchema()) != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(windVaneSchema)) {
            VideoCardData videoCardData3 = this.W;
            if (videoCardData3 != null) {
                windVaneData2 = videoCardData3.getWindVaneData();
            }
            mapMutableMapOf.put("wind_vane_data", C591350N1e.LIZLLL(windVaneData2));
        }
        LastActionRecorderKt.LIZIZ(this, true, new ALambdaS487S0200000_14(mapMutableMapOf, (Map<String, Object>) this, (NativeVideoCard) 57));
    }

    public final void I2() {
        VideoCardModel videoCardModel;
        double dDoubleValue;
        VideoCardData.FavoriteItemStyle itemStyle;
        Double itemCornerRadius;
        Integer num;
        float fLIZLLL;
        float fLIZLLL2;
        float fLIZLLL3;
        C589800Mxz c589800Mxz;
        C589800Mxz c589800Mxz2;
        C589800Mxz c589800Mxz3;
        ECHybridListItemVO itemData = getItemData();
        List<Float> list = null;
        if ((itemData != null && (c589800Mxz3 = itemData.f5305J) != null && (itemCornerRadius = c589800Mxz3.a) != null) || ((videoCardModel = this.f7185X) != null && (itemStyle = videoCardModel.getItemStyle()) != null && (itemCornerRadius = itemStyle.getItemCornerRadius()) != null)) {
            dDoubleValue = itemCornerRadius.doubleValue();
        } else {
            dDoubleValue = 6.0d;
        }
        ToolsKt.LJJII(((float) dDoubleValue) * this.x1, A2());
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null && (c589800Mxz2 = itemData2.f5305J) != null) {
            num = c589800Mxz2.c;
        } else {
            num = null;
        }
        ECHybridListItemVO itemData3 = getItemData();
        if (itemData3 != null && (c589800Mxz = itemData3.f5305J) != null) {
            list = c589800Mxz.b;
        }
        if (num != null && list != null && list.size() == 4) {
            int iLJFF = ToolsKt.LJFF(this);
            if (num.intValue() == -1 || (num.intValue() > 0 && iLJFF >= 0 && iLJFF < num.intValue())) {
                ECRoundedConstraintLayout eCRoundedConstraintLayoutQ2 = q2();
                float fLIZLLL4 = 0.0f;
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    fLIZLLL = C589700Mxp.LIZLLL(r1) * this.x1;
                } else {
                    fLIZLLL = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null) {
                    fLIZLLL2 = C589700Mxp.LIZLLL(r1) * this.x1;
                } else {
                    fLIZLLL2 = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 2)) != null) {
                    fLIZLLL3 = C589700Mxp.LIZLLL(r1) * this.x1;
                } else {
                    fLIZLLL3 = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 3)) != null) {
                    fLIZLLL4 = this.x1 * C589700Mxp.LIZLLL(r1);
                }
                eCRoundedConstraintLayoutQ2.a = fLIZLLL;
                eCRoundedConstraintLayoutQ2.b = fLIZLLL2;
                eCRoundedConstraintLayoutQ2.c = fLIZLLL3;
                eCRoundedConstraintLayoutQ2.d = fLIZLLL4;
                eCRoundedConstraintLayoutQ2.D1();
                eCRoundedConstraintLayoutQ2.invalidate();
                return;
            }
        }
        q2().setRadius(C589700Mxp.LIZLLL(Double.valueOf(dDoubleValue)) * this.x1);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void k2(C0CX7 extraData) {
        VideoCardData videoCardData;
        CommonData.Extra extra;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        String str = extraData.LIZ;
        if (str != null && str.length() > 0 && (videoCardData = this.W) != null && (extra = videoCardData.getExtra()) != null) {
            extra.setRecommendInfo(extraData.LIZ);
        }
    }

    public final void G2(int i) {
        ToolsKt.LJJIFFI(r2(), null);
        ToolsKt.LJJIFFI(x2(), null);
        ToolsKt.LJJI(q2(), 0.0f, null, null, Integer.valueOf(i), null, null, null, null, false, null, 1015);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        IHybridVideoBoxView hybridVideoBoxView;
        VideoCardData.Video video;
        D2();
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        this.g1 = false;
        IHybridLynxHostService hybridLynxHostService = C591760N2t.LIZIZ.getHybridLynxHostService();
        if (hybridLynxHostService != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hybridVideoBoxView = hybridLynxHostService.getHybridVideoBoxView(context, true);
        } else {
            hybridVideoBoxView = null;
        }
        this.f7186Y = hybridVideoBoxView;
        if (hybridVideoBoxView == null) {
            C591690N2m.LIZJ(this, 1, 0, null, 2, 6);
            return;
        }
        x2().addView(this.f7186Y);
        Gson gson = new Gson();
        VideoCardData videoCardData = this.W;
        if (videoCardData != null) {
            video = videoCardData.getVideo();
        } else {
            video = null;
        }
        String json = GsonProtectorUtils.toJson(gson, video);
        IHybridVideoBoxView iHybridVideoBoxView = this.f7186Y;
        if (iHybridVideoBoxView != null) {
            iHybridVideoBoxView.setStateChangeReporter(new NativeVideoCard$playVideo$1(this));
        }
        IHybridVideoBoxView iHybridVideoBoxView2 = this.f7186Y;
        if (iHybridVideoBoxView2 != null) {
            Intrinsics.checkNotNull(json);
            iHybridVideoBoxView2.setVideoData(json);
        }
        String str = this.Z;
        if (str != null && this.f7187t != null) {
            H2(C591040Mzz.LIZ(str), !((Boolean) this.L0.getValue()).booleanValue());
        }
        IHybridVideoBoxView iHybridVideoBoxView3 = this.f7186Y;
        if (iHybridVideoBoxView3 != null) {
            iHybridVideoBoxView3.LJII(null);
        }
        this.P0 = System.currentTimeMillis();
        this.k = true;
    }

    public final void J2(float f) {
        Integer numValueOf;
        CommonModel$LayoutStyle infoLayout;
        CommonModel$LayoutStyle logoLayout;
        CommonModel$LayoutStyle videoTitleLayout;
        int iIntValue;
        VideoCardModel.ElementStyle elementStyle;
        CommonModel$CusTextStyle videoTitleTextStyle;
        Integer fontSize;
        VideoCardModel.ElementStyle elementStyle2;
        CommonModel$LayoutStyle videoTitleLayout2;
        Integer height;
        VideoCardModel.ElementStyle elementStyle3;
        VideoCardModel.ElementStyle elementStyle4;
        VideoCardModel.ElementStyle elementStyle5;
        VideoCardModel.ElementStyle elementStyle6;
        Double height2;
        Integer num;
        this.x1 = f;
        C583840MoN c583840MoN = this.A;
        if (c583840MoN != null && (num = c583840MoN.LIZ) != null && num.intValue() > 0) {
            numValueOf = Integer.valueOf(C589700Mxp.LIZLLL(num));
        } else {
            numValueOf = null;
        }
        VideoCardModel videoCardModel = this.f7185X;
        if (videoCardModel != null && (elementStyle6 = videoCardModel.getElementStyle()) != null && (height2 = elementStyle6.getHeight()) != null && height2.doubleValue() > 0.0d) {
            G2(ToolsKt.LIZJ(Double.valueOf(height2.doubleValue()), this.itemView.getContext(), ((Boolean) this.H1.getValue()).booleanValue(), numValueOf));
        }
        BottomInfoView bottomInfoViewM2 = m2();
        VideoCardModel videoCardModel2 = this.f7185X;
        if (videoCardModel2 != null && (elementStyle5 = videoCardModel2.getElementStyle()) != null) {
            infoLayout = elementStyle5.getInfoLayout();
        } else {
            infoLayout = null;
        }
        ToolsKt.LJJI(bottomInfoViewM2, f, infoLayout, null, null, Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), false, null, 780);
        View viewV2 = v2();
        VideoCardModel videoCardModel3 = this.f7185X;
        if (videoCardModel3 != null && (elementStyle4 = videoCardModel3.getElementStyle()) != null) {
            logoLayout = elementStyle4.getLogoLayout();
        } else {
            logoLayout = null;
        }
        ToolsKt.LJJI(viewV2, f, logoLayout, Integer.valueOf(C589700Mxp.LIZLLL(18)), Integer.valueOf(C589700Mxp.LIZLLL(18)), Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), null, null, false, null, 960);
        TextView textViewS2 = s2();
        VideoCardModel videoCardModel4 = this.f7185X;
        if (videoCardModel4 != null && (elementStyle3 = videoCardModel4.getElementStyle()) != null) {
            videoTitleLayout = elementStyle3.getVideoTitleLayout();
        } else {
            videoTitleLayout = null;
        }
        ToolsKt.LJJI(textViewS2, f, videoTitleLayout, null, null, Integer.valueOf(C589700Mxp.LIZLLL(8)), null, Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(10)), false, null, 812);
        VideoCardModel videoCardModel5 = this.f7185X;
        if (videoCardModel5 != null && (elementStyle2 = videoCardModel5.getElementStyle()) != null && (videoTitleLayout2 = elementStyle2.getVideoTitleLayout()) != null && (height = videoTitleLayout2.getHeight()) != null) {
            s2().setHeight((int) (height.intValue() * f));
        }
        TextView textViewS22 = s2();
        VideoCardModel videoCardModel6 = this.f7185X;
        if (videoCardModel6 != null && (elementStyle = videoCardModel6.getElementStyle()) != null && (videoTitleTextStyle = elementStyle.getVideoTitleTextStyle()) != null && (fontSize = videoTitleTextStyle.getFontSize()) != null) {
            iIntValue = fontSize.intValue();
        } else {
            iIntValue = 14;
        }
        textViewS22.setTextSize(1, iIntValue * this.x1);
        I2();
        m2().setViewScaleSize(f);
        FeedbackView feedbackView = this.V.LIZLLL;
        if (feedbackView != null) {
            feedbackView.setViewScale(f);
        }
    }

    public final String l2(boolean z) {
        String schema;
        Object obj;
        String strRcPriorityFromProduct;
        String resourceId;
        CommonData.MarketingData marketingData;
        String transMeta;
        CommonData.CardCommon cardCommon;
        String productId;
        CommonData.Product product;
        VideoCardData videoCardData = this.W;
        String str = "";
        if (videoCardData == null || (schema = videoCardData.getSchema()) == null) {
            schema = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            VideoCardData videoCardData2 = this.W;
            if (videoCardData2 == null || (product = videoCardData2.getProduct()) == null || (productId = product.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("open_product_id", productId);
        }
        linkedHashMap.put("entrance_page", ToolsKt.LJ(this));
        String str2 = "order_center_video";
        if (Intrinsics.areEqual(ToolsKt.LJIIIZ(this).get("page_name"), "order_homepage")) {
            obj = "order_center_video";
        } else {
            obj = "xtab_homepage_video";
        }
        linkedHashMap.put("enter_from", obj);
        linkedHashMap.put("previous_page", ToolsKt.LJ(this));
        JsonObject jsonObject = new JsonObject();
        if (!Intrinsics.areEqual(ToolsKt.LJIIIZ(this).get("page_name"), "order_homepage")) {
            str2 = "xtab_homepage_video";
        }
        jsonObject.addProperty("enter_from", str2);
        jsonObject.addProperty("previous_page", ToolsKt.LJ(this));
        jsonObject.addProperty("is_auto_play", (Number) 1);
        jsonObject.addProperty("ecom_entrance_form", "cover_card");
        jsonObject.addProperty("EVENT_ORIGIN_FEATURE", "TEMAI");
        VideoCardData videoCardData3 = this.W;
        if (videoCardData3 == null || (strRcPriorityFromProduct = videoCardData3.rcPriorityFromProduct()) == null) {
            strRcPriorityFromProduct = "";
        }
        jsonObject.addProperty("recommend_info", strRcPriorityFromProduct);
        jsonObject.addProperty("request_id", ToolsKt.LJIIJ(this));
        jsonObject.addProperty("outflow_order", Integer.valueOf(ToolsKt.LJFF(this)));
        jsonObject.addProperty("click_order", Integer.valueOf(ToolsKt.LJFF(this)));
        VideoCardData videoCardData4 = this.W;
        if (videoCardData4 == null || (cardCommon = videoCardData4.getCardCommon()) == null || (resourceId = cardCommon.getResourceId()) == null) {
            resourceId = "";
        }
        jsonObject.addProperty("resource_id", resourceId);
        jsonObject.addProperty("entrance_type", UGCMonitor.TYPE_VIDEO);
        jsonObject.addProperty("tab_id", ToolsKt.LJIILL(this));
        jsonObject.addProperty("tab_name", ToolsKt.LJIILLIIL(this));
        jsonObject.addProperty("ecom_scene_id", ToolsKt.LJIIJJI(this));
        jsonObject.addProperty("carrier_source", String.valueOf(linkedHashMap.get("enter_from")));
        VideoCardData videoCardData5 = this.W;
        if (videoCardData5 != null && (marketingData = videoCardData5.getMarketingData()) != null && (transMeta = marketingData.getTransMeta()) != null) {
            str = transMeta;
        }
        jsonObject.addProperty("trans_meta", str);
        linkedHashMap.put("tracker", URLEncoder.encode(jsonObject.toString()));
        return ToolsKt.LJIJ(schema, linkedHashMap);
    }

    public final void H2(boolean z, boolean z2) {
        IHybridVideoBoxView iHybridVideoBoxView = this.f7186Y;
        if (iHybridVideoBoxView != null) {
            iHybridVideoBoxView.setMuted(z);
        }
        IHybridVideoBoxView iHybridVideoBoxView2 = this.f7186Y;
        if (iHybridVideoBoxView2 != null) {
            iHybridVideoBoxView2.LJFF(z2);
        }
        if (z) {
            w2().setImageResource(R.drawable.__res_0x7f085aec);
        } else {
            w2().setImageResource(R.drawable.__res_0x7f085aed);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0N29, android.view.View$OnLongClickListener] */
    public NativeVideoCard(final View itemView, boolean z, Integer num, C0N38 imageXMonitorTag, C591040Mzz c591040Mzz, C0N1J c0n1j, String str, String str2, Function0<Unit> function0, boolean z2, MutableLiveData<Float> mutableLiveData, LifecycleOwner lifecycleOwner, C583840MoN c583840MoN, String str3) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageXMonitorTag, "imageXMonitorTag");
        this.p = new C0N28(itemView);
        this.q = z;
        this.r = num;
        this.s = imageXMonitorTag;
        this.f7187t = c591040Mzz;
        this.u = c0n1j;
        this.v = str;
        this.w = str2;
        this.x = function0;
        this.y = z2;
        this.z = mutableLiveData;
        this.A = c583840MoN;
        this.B = str3;
        this.E = LazyKt__LazyJVMKt.lazy(new Function0<ECRoundedConstraintLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoCardRootView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ECRoundedConstraintLayout invoke() {
                return (ECRoundedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgv);
            }
        });
        this.F = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoViewContainer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4kk_res_0x7f0ac653);
            }
        });
        this.G = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoCover$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zee);
            }
        });
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 312));
        this.I = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoLayerDesc$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f8_res_0x7f0ac5a3);
            }
        });
        this.f7183J = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoLayerMerchantImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f9_res_0x7f0ac5a4);
            }
        });
        this.K = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$windVanePanel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4_k_res_0x7f0acac1);
            }
        });
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 308));
        this.M = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoLayerMerchantName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a5);
            }
        });
        this.N = LazyKt__LazyJVMKt.lazy(new Function0<ProductView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$productView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ProductView invoke() {
                return (ProductView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qm_);
            }
        });
        this.f7184O = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$maskView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fa0);
            }
        });
        this.P = LazyKt__LazyJVMKt.lazy(new Function0<BottomInfoView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$bottomInfoView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ BottomInfoView invoke() {
                return (BottomInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b84);
            }
        });
        this.Q = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoWatchedView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ks_res_0x7f0ac65b);
            }
        });
        this.R = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$videoMuteImg$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgh);
            }
        });
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 311));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 309));
        this.V = new FeedBackWidget(4, this);
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 310));
        this.P0 = System.currentTimeMillis();
        this.V0 = System.currentTimeMillis();
        this.b1 = "";
        this.u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(419));
        this.v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(297));
        this.x1 = 1.0f;
        AObjectS152S0100000_14 aObjectS152S0100000_14 = new AObjectS152S0100000_14(this, 22);
        this.y1 = aObjectS152S0100000_14;
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(298));
        this.H1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(296));
        this.L1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(300));
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(295));
        this.T1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(299));
        p2().E1(imageXMonitorTag.LIZ, imageXMonitorTag.LIZLLL);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$cardClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, NativeVideoCard$cardClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0288  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x029b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$cardClickListener$1 r17, android.view.View r18) {
                /*
                    Method dump skipped, instructions count: 880
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$cardClickListener$1.LIZ(com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$cardClickListener$1, android.view.View):void");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(x2(), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(m2(), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p2(), new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String id;
                Map<String, String> mapEmptyMap;
                String str4;
                String strLIZ;
                ECNAMallCardExtra eCNAMallCardExtraLIZJ;
                VideoCardData.Video video;
                anonymousClass1.getClass();
                C591670N2k c591670N2k = C591670N2k.LIZ;
                NativeVideoCard nativeVideoCard = NativeVideoCard.this;
                String str5 = nativeVideoCard.b1;
                VideoCardData videoCardData = nativeVideoCard.W;
                String simpleName = null;
                if (videoCardData != null && (video = videoCardData.getVideo()) != null) {
                    id = video.getId();
                } else {
                    id = null;
                }
                c591670N2k.getClass();
                C591670N2k.LIZ(str5, id);
                LastActionRecorderKt.LIZIZ(NativeVideoCard.this, false, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c9582.d3197_i");
                sb.append(ToolsKt.LJFF(NativeVideoCard.this) + 1);
                String strRelease = StringBuilderCache.release(sb);
                C591690N2m.LIZLLL(NativeVideoCard.this, strRelease);
                ToolsKt.LJFF(NativeVideoCard.this);
                C591820N2z c591820N2z = C591820N2z.LIZ;
                ECHybridListItemVO itemData = NativeVideoCard.this.getItemData();
                if (itemData == null || (eCNAMallCardExtraLIZJ = itemData.LIZJ()) == null || (mapEmptyMap = eCNAMallCardExtraLIZJ.getSchemaMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                int iLJFF = ToolsKt.LJFF(NativeVideoCard.this);
                final NativeVideoCard nativeVideoCard2 = NativeVideoCard.this;
                Function0<String> function02 = new Function0<String>() { // from class: com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard$1$schema$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        return nativeVideoCard2.l2(true);
                    }
                };
                c591820N2z.getClass();
                String strLIZ2 = C591820N2z.LIZ(mapEmptyMap, true, iLJFF, function02);
                JsonObject jsonObject = new JsonObject();
                Object obj = ToolsKt.LJIIIZ(NativeVideoCard.this).get("enter_from");
                if (!(obj instanceof String) || (str4 = (String) obj) == null) {
                    str4 = "";
                }
                jsonObject.addProperty("enter_from", str4);
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C591760N2t c591760N2t = C591760N2t.LIZIZ;
                InterfaceC585640MrH iHybridHostECSchemaMonitorService = c591760N2t.getIHybridHostECSchemaMonitorService();
                if (iHybridHostECSchemaMonitorService != null && (strLIZ = iHybridHostECSchemaMonitorService.LIZ("ecom_native_mall_video")) != null) {
                    View view2 = itemView;
                    InterfaceC585640MrH iHybridHostECSchemaMonitorService2 = c591760N2t.getIHybridHostECSchemaMonitorService();
                    if (iHybridHostECSchemaMonitorService2 != null) {
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iHybridHostECSchemaMonitorService2.monitor(context, "ecom_na_mall_jump_inflow_feed", strLIZ2, string, strLIZ);
                    }
                }
                if (BtmSDK.INSTANCE.useV2Api()) {
                    C0N2Y c0n2y = C0N2Y.LIZ;
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", strRelease), TuplesKt.to("bcm", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", UGCMonitor.TYPE_VIDEO))));
                    PageFinder pageFinderVia = PageFinder.via(itemView);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Context context2 = itemView.getContext();
                    c0n2y.getClass();
                    strLIZ2 = C0N2Y.LIZ(strLIZ2, mapMapOf, pageFinderVia, context2, false);
                } else {
                    ToolsKt.LJJ(NativeVideoCard.this, itemView, strRelease, new JSONObject().put("type", UGCMonitor.TYPE_VIDEO));
                }
                NativeVideoCard nativeVideoCard3 = NativeVideoCard.this;
                IHybridVideoBoxView iHybridVideoBoxView = nativeVideoCard3.f7186Y;
                if (iHybridVideoBoxView != null && nativeVideoCard3.q) {
                    nativeVideoCard3.g1 = true;
                    iHybridVideoBoxView.LIZIZ(null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", strLIZ2)));
                } else {
                    C0N30.LIZIZ.LIZIZ(itemView.getContext(), strLIZ2, null);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ3 = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass1.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ3);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.vi.NativeVideoCard$1", "com_bytedance_android_shopping_mall_homepage_card_video_NativeVideoCard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ?? r5 = new View.OnLongClickListener() { // from class: X.0N29
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0N29.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0N29 c0n29, View view) {
                String simpleName;
                String itemId = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0n29.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.vi.NativeVideoCard$2", "com_bytedance_android_shopping_mall_homepage_card_video_NativeVideoCard$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                NativeVideoCard nativeVideoCard = c0n29.a;
                Object cachedApiResponse = nativeVideoCard.getCachedApiResponse("negfeedback", "neg_feedback_styles_new", null, null);
                Boolean boolLIZ = C0N2B.LIZIZ.LIZ();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolLIZ, bool) ? !(Intrinsics.areEqual(cachedApiResponse, "null") || !Intrinsics.areEqual("0", nativeVideoCard.B) || !Intrinsics.areEqual("xtab_homepage", nativeVideoCard.v)) : !(cachedApiResponse == null || Intrinsics.areEqual(cachedApiResponse, "null"))) {
                    NativeVideoCard nativeVideoCard2 = c0n29.a;
                    nativeVideoCard2.getClass();
                    Map<String, Object> mapLIZ = C591650N2i.LIZ(nativeVideoCard2);
                    mapLIZ.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("position", Integer.valueOf(nativeVideoCard2.getAdapterPosition()));
                    ECHybridListItemVO itemData = nativeVideoCard2.getItemData();
                    if (itemData != null) {
                        itemId = itemData.getItemId();
                    }
                    pairArr[1] = TuplesKt.to("cardId", itemId);
                    pairArr[2] = TuplesKt.to("cardType", "4");
                    mapLIZ.putAll(MapsKt__MapsKt.mapOf(pairArr));
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.open_new_dislike", nativeVideoCard2.b1, mapLIZ, true, false));
                } else {
                    ECRoundedConstraintLayout eCRoundedConstraintLayoutQ2 = c0n29.a.q2();
                    if ((eCRoundedConstraintLayoutQ2 instanceof ViewGroup) && eCRoundedConstraintLayoutQ2 != null) {
                        NativeVideoCard nativeVideoCard3 = c0n29.a;
                        FeedBackWidget feedBackWidget = nativeVideoCard3.V;
                        String str4 = nativeVideoCard3.b1;
                        Lazy lazy = ToolsKt.LIZ;
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
                        layoutParams.leftToLeft = 0;
                        layoutParams.rightToRight = 0;
                        layoutParams.topToTop = 0;
                        layoutParams.bottomToBottom = 0;
                        feedBackWidget.LIZJ(str4, eCRoundedConstraintLayoutQ2, layoutParams, nativeVideoCard3.x1);
                    }
                }
                if (bool != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.p1 = r5;
        x2().setHapticFeedbackEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(x2(), r5);
        m2().setHapticFeedbackEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(m2(), r5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(p2(), r5);
        q2().setBackgroundColor(-1);
        u2().setTextColor(-1);
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL()) {
            u2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FEFFFFFF"));
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(z2(), R.id.x_6)).setImageResource(R.drawable.__res_0x7f085aee);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(w2(), new View.OnClickListener() { // from class: X.0N01
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0N01.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0N01 c0n01, View view) {
                String simpleName;
                boolean zLIZ;
                NativeVideoCard nativeVideoCard = c0n01.a;
                String str4 = nativeVideoCard.Z;
                if (str4 != null) {
                    if (nativeVideoCard.f7187t != null) {
                        zLIZ = C591040Mzz.LIZ(str4);
                    } else {
                        zLIZ = true;
                    }
                    boolean z3 = !zLIZ;
                    if (nativeVideoCard.f7187t != null) {
                        C591040Mzz.LIZIZ(str4, z3);
                    }
                    nativeVideoCard.H2(z3, ((Boolean) nativeVideoCard.T1.getValue()).booleanValue());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0n01.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.vi.NativeVideoCard$muteClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_video_NativeVideoCard$muteClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (lifecycleOwner != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, aObjectS152S0100000_14);
        }
        ECRoundedConstraintLayout eCRoundedConstraintLayoutQ2 = q2();
        ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 38);
        eCRoundedConstraintLayoutQ2.getClass();
        eCRoundedConstraintLayoutQ2.f = aLambdaS951S0100000_14;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(o2(), onClickListener);
    }
}
