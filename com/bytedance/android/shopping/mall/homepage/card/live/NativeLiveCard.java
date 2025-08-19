package com.bytedance.android.shopping.mall.homepage.card.live;

import X.C0CX7;
import X.C0N1J;
import X.C0N28;
import X.C0N2A;
import X.C0N2Y;
import X.C0N30;
import X.C0N38;
import X.C0XNL;
import X.C346890Dc4;
import X.C583840MoN;
import X.C585190MqY;
import X.C586590Mso;
import X.C589700Mxp;
import X.C589800Mxz;
import X.C591040Mzz;
import X.C591670N2k;
import X.C591700N2n;
import X.C591710N2o;
import X.C591760N2t;
import X.C591790N2w;
import X.C591820N2z;
import X.C619990ODi;
import X.InterfaceC585640MrH;
import X.InterfaceC590720MzT;
import X.InterfaceC590800Mzb;
import Y.AObjectS152S0100000_14;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.mall.feed.opt.MallLiveCardOpt;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;
import com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedConstraintLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.ProductView;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Shape;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductPriceView;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage;
import com.bytedance.android.shopping.mall.homepage.tools.LastActionRecorderKt;
import com.bytedance.android.shopping.mall.homepage.tools.MallServiceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class NativeLiveCard extends C591710N2o implements InterfaceC590800Mzb {
    public final Lazy C1;
    public LiveCardModel C2;
    public final C0N2A C3;
    public long G2;
    public final Lazy G3;
    public final Lazy H0;
    public final Lazy H1;
    public long H2;
    public float H3;
    public final /* synthetic */ C0N28 I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f7178J;
    public final boolean K;
    public final C0N38 L;
    public final Lazy L0;
    public final Lazy L1;
    public final C0N1J M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Float> f7179O;
    public final C583840MoN P;
    public final Lazy P0;
    public final Lazy P1;
    public String P2;
    public float P3;
    public final String Q;
    public IECLynxCard R;
    public IECLynxCard S;
    public final Lazy T;
    public final Lazy T1;
    public final FeedBackWidget T2;
    public final Lazy U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy V1;
    public boolean V2;
    public final AObjectS152S0100000_14 V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f7180X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f7181Y;
    public final Lazy Z;
    public final Lazy b1;
    public final Lazy b2;
    public final Lazy b4;
    public final Lazy g1;
    public final Lazy g2;
    public final Lazy k4;
    public final Lazy l4;
    public final Lazy m4;
    public final Lazy n4;
    public boolean o3;
    public final Lazy p1;
    public final Lazy p2;
    public final Lazy u1;
    public final Lazy u2;
    public final Lazy v1;
    public boolean v2;
    public final Lazy x1;
    public IHybridLiveBoxView x2;
    public final Lazy y1;
    public boolean y2;

    @Override // X.InterfaceC590800Mzb
    public final View LLLJL() {
        return this.I.LLLJL();
    }

    @Override // X.InterfaceC590800Mzb
    public final void c(LottieAnimationView view, FrameLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.I.c(view, lp);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void j2() {
        c3();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final boolean xmlFromPreload() {
        return this.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0bb6  */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle, com.bytedance.android.shopping.mall.homepage.card.product.ProductTextWithImage$Companion$TextBaseUIParams, java.lang.Boolean, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v246, types: [T, kotlin.Unit] */
    @Override // X.C591710N2o, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r37, java.lang.String r38, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO.ECHybridListItemConfig r39) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard.onBind(java.lang.Object, java.lang.String, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO$ECHybridListItemConfig):void");
    }

    @Override // X.C591710N2o
    public final String o2() {
        return F2();
    }

    public final ImageView A2() {
        Object value = this.u1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView C2() {
        Object value = this.p1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ECRoundedConstraintLayout D2() {
        Object value = this.T.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECRoundedConstraintLayout) value;
    }

    public final SimpleDraweeView G2() {
        Object value = this.V.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final SimpleDraweeView H2() {
        Object value = this.L0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final TextView I2() {
        Object value = this.V0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView J2() {
        Object value = this.f7180X.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final SimpleDraweeView K2() {
        Object value = this.H0.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final ImageView L2() {
        Object value = this.L1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final View M2() {
        Object value = this.P1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final FrameLayout N2() {
        Object value = this.U.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout O2() {
        Object value = this.H1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final SimpleDraweeView P2() {
        Object value = this.b1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final ProductTextView R2() {
        Object value = this.v1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductTextView) value;
    }

    public final ProductPriceView S2() {
        Object value = this.u2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductPriceView) value;
    }

    public final ProductView T2() {
        Object value = this.x1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductView) value;
    }

    public final SimpleDraweeView U2() {
        Object value = this.g1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final FrameLayout V2() {
        Object value = this.f7181Y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void h2() {
        IHybridLiveBoxView iHybridLiveBoxView = this.x2;
        if (iHybridLiveBoxView != null) {
            iHybridLiveBoxView.saveFrameV2(new ALambdaS951S0100000_14(this, 37));
        }
    }

    public final ImageView u2() {
        Object value = this.T1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ProductTextView v2() {
        Object value = this.V1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProductTextView) value;
    }

    public final SimpleDraweeView w2() {
        Object value = this.b2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final BottomInfoView x2() {
        Object value = this.C1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BottomInfoView) value;
    }

    public final FrameLayout z2() {
        Object value = this.Z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // X.C591710N2o
    public final boolean l2() {
        if (!this.v2) {
            return false;
        }
        LiveCardData liveCardData = this.y;
        if (liveCardData != null && Intrinsics.areEqual(liveCardData.getCardMute(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        ToolsKt.LJJIIJZLJL(K2());
        if (this.V2 && this.f7178J) {
            this.V2 = false;
        } else {
            s2();
        }
    }

    public final void W2() {
        GenericDraweeHierarchy hierarchy = G2().getHierarchy();
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        G2().setPadding(0, 0, 0, 0);
        C589700Mxp.LJFF(C2());
        C589700Mxp.LJFF(A2());
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        new C619990ODi(N2(), this.C3, ToolsKt.LJIIIZ(this)).LIZ();
        new C619990ODi(T2(), this.C3, ToolsKt.LJIIIZ(this)).LIZ();
        Y2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        s2();
        Object value = this.W.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C589700Mxp.LJFF((View) value);
        C591790N2w.LIZIZ(this, "feed_ad_show_over", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.G2))));
        this.G2 = System.currentTimeMillis();
        this.o3 = false;
    }

    @Override // X.C591710N2o, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        MutableLiveData<Float> mutableLiveData;
        super.onRelease();
        IECLynxCard iECLynxCard = this.R;
        if (iECLynxCard != null) {
            iECLynxCard.release();
        }
        this.R = null;
        D2().f = null;
        if (((Boolean) this.b4.getValue()).booleanValue() && (mutableLiveData = this.f7179O) != null) {
            mutableLiveData.removeObserver(this.V3);
        }
    }

    public final String F2() {
        String streamData;
        Map<String, String> mapEmptyMap;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
        LiveCardData.Live live;
        LiveCardData.Live live2;
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        LiveCardData liveCardData = this.y;
        String streamData2 = null;
        if (liveCardData != null && (live2 = liveCardData.getLive()) != null) {
            streamData = live2.getStreamData();
        } else {
            streamData = null;
        }
        if (loaderUtils.isNotNullOrEmpty(streamData)) {
            C591820N2z c591820N2z = C591820N2z.LIZ;
            LiveCardData liveCardData2 = this.y;
            if (liveCardData2 != null && (live = liveCardData2.getLive()) != null) {
                streamData2 = live.getStreamData();
            }
            String strEncode = URLEncoder.encode(streamData2);
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            c591820N2z.getClass();
            Map<String, Object> map = C591820N2z.LIZIZ;
            if (map != null) {
                map.put("pullStreamData", strEncode);
            }
        } else {
            C591820N2z.LIZ.getClass();
            Map<String, Object> map2 = C591820N2z.LIZIZ;
            if (map2 != null) {
                map2.remove("pullStreamData");
            }
        }
        C591820N2z c591820N2z2 = C591820N2z.LIZ;
        ECHybridListItemVO itemData = getItemData();
        if (itemData == null || (eCNAMallCardExtraLIZJ = itemData.LIZJ()) == null || (mapEmptyMap = eCNAMallCardExtraLIZJ.getSchemaMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        int iLJFF = ToolsKt.LJFF(this);
        Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$getLiveClickSchema$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return this.this$0.t2(false);
            }
        };
        c591820N2z2.getClass();
        return C591820N2z.LIZ(mapEmptyMap, false, iLJFF, function0);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        boolean zAreEqual;
        super.onShow();
        LiveCardData liveCardData = this.y;
        if (liveCardData != null) {
            zAreEqual = Intrinsics.areEqual(liveCardData.getNeedAnimation(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            LiveCardData liveCardData2 = this.y;
            if (liveCardData2 != null) {
                liveCardData2.setNeedAnimation(Boolean.FALSE);
            }
            D2().scrollTo(0, D2().getHeight());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(D2()), 0);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(this, 10));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0N39
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.D2().scrollTo(0, 0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.D2().scrollTo(0, 0);
                }
            });
            valueAnimatorOfInt.start();
        }
        this.G2 = System.currentTimeMillis();
        C591790N2w.LIZIZ(this, "feed_ad_show", null);
        this.o3 = true;
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null) {
            itemData.I = false;
        }
    }

    public final void s2() {
        String strDS;
        IHybridLiveBoxView iHybridLiveBoxView;
        IECNativeHomeHost iECNativeHomeHost;
        if (this.x2 == null) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.p;
        if ((activityResultCaller instanceof IECNativeHomeHost) && (iECNativeHomeHost = (IECNativeHomeHost) activityResultCaller) != null) {
            strDS = iECNativeHomeHost.DS();
        } else {
            strDS = null;
        }
        if (!this.v2 && ((TextUtils.isEmpty(this.z) || !TextUtils.equals(this.z, strDS)) && (iHybridLiveBoxView = this.x2) != null)) {
            iHybridLiveBoxView.setMute(true);
        }
        IHybridLiveBoxView iHybridLiveBoxView2 = this.x2;
        if (iHybridLiveBoxView2 != null) {
            iHybridLiveBoxView2.destroy();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(N2());
        this.x2 = null;
        C591790N2w.LIZIZ(this, "feed_ad_play_over", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.H2))));
        this.H2 = System.currentTimeMillis();
        setPlayState(IHybridListViewHolder.ECCardPlayState.IDLE);
        this.k = false;
    }

    public final void Y2() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        GradientDrawable gradientDrawable;
        ConstraintLayout.LayoutParams layoutParams;
        Lazy lazy = BigFontAdapter.LIZ;
        if (BigFontAdapter.LIZJ(ToolsKt.LJIIIZ(this))) {
            ViewGroup.LayoutParams layoutParams2 = M2().getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.rightToRight = 0;
                layoutParams.horizontalBias = 0.0f;
                layoutParams.constrainedWidth = true;
            }
            J2().setGravity(16);
            BigFontAdapter.LJ(M2(), 4);
            View view = M2();
            Intrinsics.checkNotNullParameter(view, "view");
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable background = view.getBackground();
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.setCornerRadius(gradientDrawable.getCornerRadius() * BigFontAdapter.LIZ().getScale());
                }
            }
            View view2 = M2();
            int iDip2Px = (int) UIUtils.dip2Px(M2().getContext(), 10.0f);
            Intrinsics.checkNotNullParameter(view2, "view");
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null && iDip2Px > 0) {
                marginLayoutParams.rightMargin = iDip2Px;
            }
            BigFontAdapter.LJ(K2(), 6);
            BigFontAdapter.LIZLLL(J2());
            x2().E1();
            FeedBackWidget feedBackWidget = this.T2;
            feedBackWidget.LJ = Boolean.TRUE;
            FeedbackView feedbackView = feedBackWidget.LIZLLL;
            if (feedbackView != null) {
                feedbackView.I1();
            }
        }
    }

    public final void c3() {
        LiveCardModel liveCardModel;
        double dDoubleValue;
        LiveCardData.FavoriteItemStyle itemStyle;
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
        if ((itemData != null && (c589800Mxz3 = itemData.f5305J) != null && (itemCornerRadius = c589800Mxz3.a) != null) || ((liveCardModel = this.C2) != null && (itemStyle = liveCardModel.getItemStyle()) != null && (itemCornerRadius = itemStyle.getItemCornerRadius()) != null)) {
            dDoubleValue = itemCornerRadius.doubleValue();
        } else {
            dDoubleValue = 6.0d;
        }
        ToolsKt.LJJII(((float) dDoubleValue) * this.H3, V2());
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
                ECRoundedConstraintLayout eCRoundedConstraintLayoutD2 = D2();
                float fLIZLLL4 = 0.0f;
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    fLIZLLL = C589700Mxp.LIZLLL(r1) * this.H3;
                } else {
                    fLIZLLL = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null) {
                    fLIZLLL2 = C589700Mxp.LIZLLL(r1) * this.H3;
                } else {
                    fLIZLLL2 = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 2)) != null) {
                    fLIZLLL3 = C589700Mxp.LIZLLL(r1) * this.H3;
                } else {
                    fLIZLLL3 = 0.0f;
                }
                if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 3)) != null) {
                    fLIZLLL4 = this.H3 * C589700Mxp.LIZLLL(r1);
                }
                eCRoundedConstraintLayoutD2.a = fLIZLLL;
                eCRoundedConstraintLayoutD2.b = fLIZLLL2;
                eCRoundedConstraintLayoutD2.c = fLIZLLL3;
                eCRoundedConstraintLayoutD2.d = fLIZLLL4;
                eCRoundedConstraintLayoutD2.D1();
                eCRoundedConstraintLayoutD2.invalidate();
                return;
            }
        }
        D2().setRadius(C589700Mxp.LIZLLL(Double.valueOf(dDoubleValue)) * this.H3);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e3() {
        /*
            r13 = this;
            com.facebook.drawee.view.SimpleDraweeView r0 = r13.G2()
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            boolean r0 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            r1 = 0
            if (r0 == 0) goto La4
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r4 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r4
        Lf:
            com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView r0 = r13.x2()
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            boolean r0 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto La1
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r3
        L1d:
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel r0 = r13.C2
            r2 = 0
            if (r0 == 0) goto L9f
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel$Experiment r0 = r0.getExperiment()
            if (r0 == 0) goto L9f
            boolean r1 = r0.getLiveCardEnlargePlayArea()
            r0 = 1
            if (r1 != r0) goto L9f
        L2f:
            r1 = -1
            if (r0 == 0) goto L3d
            if (r4 == 0) goto L38
            r4.bottomToTop = r1
            r4.bottomToBottom = r2
        L38:
            if (r3 == 0) goto L3c
            r3.topToBottom = r1
        L3c:
            return
        L3d:
            if (r4 == 0) goto L4b
            com.bytedance.android.shopping.mall.homepage.card.common.BottomInfoView r0 = r13.x2()
            int r0 = r0.getId()
            r4.bottomToTop = r0
            r4.bottomToBottom = r1
        L4b:
            if (r3 == 0) goto L57
            com.facebook.drawee.view.SimpleDraweeView r0 = r13.G2()
            int r0 = r0.getId()
            r3.topToBottom = r0
        L57:
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel r0 = r13.C2
            if (r0 == 0) goto L67
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel$ElementStyle r0 = r0.getElementStyle()
            if (r0 == 0) goto L67
            java.lang.Double r0 = r0.getHeight()
            if (r0 != 0) goto L3c
        L67:
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel r0 = r13.C2
            if (r0 == 0) goto L77
            com.bytedance.android.shopping.mall.homepage.card.live.LiveCardModel$ElementStyle r0 = r0.getElementStyle()
            if (r0 == 0) goto L77
            java.lang.Float r0 = r0.getFeedCardRatio()
            if (r0 != 0) goto L3c
        L77:
            com.facebook.drawee.view.SimpleDraweeView r0 = r13.G2()
            java.lang.String r1 = "0.8028169014"
            com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt.LJJIFFI(r0, r1)
            android.widget.FrameLayout r0 = r13.N2()
            com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt.LJJIFFI(r0, r1)
            com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedConstraintLayout r1 = r13.D2()
            r2 = 0
            r3 = 0
            r0 = -2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r10 = 0
            r12 = 1015(0x3f7, float:1.422E-42)
            r4 = r3
            r6 = r3
            r7 = r3
            r8 = r3
            r9 = r3
            r11 = r3
            com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt.LJJI(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        L9f:
            r0 = 0
            goto L2f
        La1:
            r3 = r1
            goto L1d
        La4:
            r4 = r1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard.e3():void");
    }

    @Override // X.C591710N2o
    public final void p2(boolean z) {
        super.p2(z);
        b3(z);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void k2(C0CX7 extraData) {
        LiveCardData liveCardData;
        CommonData.Extra extra;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        String str = extraData.LIZ;
        if (str != null && str.length() > 0 && (liveCardData = this.y) != null && (extra = liveCardData.getExtra()) != null) {
            extra.setRecommendInfo(extraData.LIZ);
        }
    }

    public final void Z2(int i) {
        ToolsKt.LJJIFFI(G2(), null);
        ToolsKt.LJJIFFI(N2(), null);
        ToolsKt.LJJI(D2(), 0.0f, null, null, Integer.valueOf(i), null, null, null, null, false, null, 1015);
    }

    public final void b3(boolean z) {
        IHybridLiveBoxView iHybridLiveBoxView = this.x2;
        if (iHybridLiveBoxView != null) {
            iHybridLiveBoxView.setMute(z);
        }
        if (z) {
            ImageView imageViewL2 = L2();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bitmap bitmapDecodeResource = MallLiveCardOpt.LIZIZ;
            if (bitmapDecodeResource == null) {
                bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085aec);
            }
            imageViewL2.setImageBitmap(bitmapDecodeResource);
            return;
        }
        ImageView imageViewL22 = L2();
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Bitmap bitmapDecodeResource2 = MallLiveCardOpt.LIZJ;
        if (bitmapDecodeResource2 == null) {
            bitmapDecodeResource2 = BitmapFactory.decodeResource(context2.getResources(), R.drawable.__res_0x7f085aed);
        }
        imageViewL22.setImageBitmap(bitmapDecodeResource2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        IHybridLiveBoxView hybridLiveBoxView;
        Object live;
        s2();
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        this.V2 = false;
        if (this.K) {
            MallServiceUtil.LIZ.getClass();
            InterfaceC590720MzT interfaceC590720MzTLIZ = MallServiceUtil.LIZ();
            if (interfaceC590720MzTLIZ == null || !interfaceC590720MzTLIZ.checkPluginReady()) {
                this.D = System.currentTimeMillis();
                this.E = System.currentTimeMillis();
                C591700N2n.LIZIZ(this, 1, 0, null, 2, 6);
                return;
            }
        }
        if (!C591760N2t.LIZIZ.liveSdkInitFinished()) {
            return;
        }
        this.C = l;
        this.D = System.currentTimeMillis();
        IHybridLynxHostService iHybridLynxHostServiceLIZLLL = ECHybrid.INSTANCE.LIZLLL();
        if (iHybridLynxHostServiceLIZLLL != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hybridLiveBoxView = iHybridLynxHostServiceLIZLLL.getHybridLiveBoxView(context);
        } else {
            hybridLiveBoxView = null;
        }
        this.x2 = hybridLiveBoxView;
        Gson gson = new Gson();
        LiveCardData liveCardData = this.y;
        if (liveCardData == null || (live = liveCardData.getLive()) == null) {
            live = "";
        }
        String json = GsonProtectorUtils.toJson(gson, live);
        String str = this.z;
        if (str != null && this.u != null) {
            b3(C591040Mzz.LIZ(str));
        }
        IHybridLiveBoxView iHybridLiveBoxView = this.x2;
        if (iHybridLiveBoxView != null) {
            Intrinsics.checkNotNull(json);
            iHybridLiveBoxView.setLiveData(json);
        }
        this.y2 = true;
        IHybridLiveBoxView iHybridLiveBoxView2 = this.x2;
        if (iHybridLiveBoxView2 != null) {
            iHybridLiveBoxView2.stream(new Function2<String, Map<String, ? extends Object>, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$playVideo$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Map<String, ? extends Object> map) {
                    String str3;
                    String roomId;
                    String id;
                    boolean zAreEqual;
                    String str4;
                    String promotionId;
                    int iIntValue;
                    String strRcPriorityFromProduct;
                    String resourceId;
                    String productId;
                    String roomId2;
                    String strRcPriorityFromProduct2;
                    CommonData.Product product;
                    String productId2;
                    CommonData.User user;
                    LiveCardData.Live live2;
                    CommonData.Extra extra;
                    CommonData.Product product2;
                    CommonData.CardCommon cardCommon;
                    CommonData.Product product3;
                    Integer commodityType;
                    CommonData.Product product4;
                    CommonData.User user2;
                    CommonData.User user3;
                    LiveCardData.Live live3;
                    Object obj;
                    String str5;
                    String type = str2;
                    Map<String, ? extends Object> map2 = map;
                    Intrinsics.checkNotNullParameter(type, "type");
                    int iHashCode = type.hashCode();
                    if (iHashCode != 113751) {
                        String str6 = "";
                        if (iHashCode != 3443508) {
                            if (iHashCode == 96784904 && type.equals("error")) {
                                if (map2 != null) {
                                    obj = map2.get("msg");
                                } else {
                                    obj = null;
                                }
                                if ((obj instanceof String) && (str5 = (String) obj) != null) {
                                    str6 = str5;
                                }
                                C591700N2n.LIZIZ(this.this$0, 2, -1, str6, 0, 8);
                            }
                        } else if (type.equals("play")) {
                            this.this$0.H2 = System.currentTimeMillis();
                            NativeLiveCard nativeLiveCard = this.this$0;
                            Intrinsics.checkNotNullParameter(nativeLiveCard, "<this>");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                            linkedHashMap.put("_param_live_platform", "live");
                            linkedHashMap.put("action_type", "click");
                            linkedHashMap.put("entrance_type", "live");
                            if (Intrinsics.areEqual(ToolsKt.LJIIIZ(nativeLiveCard).get("page_name"), "order_homepage")) {
                                str3 = "order_center";
                            } else {
                                str3 = "xtab_homepage";
                            }
                            linkedHashMap.put("enter_from_merge", str3);
                            LiveCardData liveCardData2 = nativeLiveCard.y;
                            if (liveCardData2 == null || (live3 = liveCardData2.getLive()) == null || (roomId = live3.getRoomId()) == null) {
                                roomId = "";
                            }
                            linkedHashMap.put("room_id", roomId);
                            LiveCardData liveCardData3 = nativeLiveCard.y;
                            if (liveCardData3 != null && (user3 = liveCardData3.getUser()) != null) {
                                id = user3.getId();
                            } else {
                                id = null;
                            }
                            linkedHashMap.put("anchor_id", id);
                            LiveCardData liveCardData4 = nativeLiveCard.y;
                            if (liveCardData4 != null && (user2 = liveCardData4.getUser()) != null) {
                                zAreEqual = Intrinsics.areEqual(user2.isFollowed(), Boolean.TRUE);
                            } else {
                                zAreEqual = false;
                            }
                            if (zAreEqual) {
                                str4 = ProfileManager.VERSION;
                            } else {
                                str4 = "0";
                            }
                            linkedHashMap.put("follow_status", str4);
                            linkedHashMap.put("click_order", Integer.valueOf(ToolsKt.LJFF(nativeLiveCard)));
                            LiveCardData liveCardData5 = nativeLiveCard.y;
                            if (liveCardData5 == null || (product4 = liveCardData5.getProduct()) == null || (promotionId = product4.getPromotionId()) == null) {
                                promotionId = "";
                            }
                            linkedHashMap.put("commodity_id", promotionId);
                            LiveCardData liveCardData6 = nativeLiveCard.y;
                            if (liveCardData6 != null && (product3 = liveCardData6.getProduct()) != null && (commodityType = product3.getCommodityType()) != null) {
                                iIntValue = commodityType.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            linkedHashMap.put("commodity_type", Integer.valueOf(iIntValue));
                            LiveCardData liveCardData7 = nativeLiveCard.y;
                            if (liveCardData7 == null || (strRcPriorityFromProduct = liveCardData7.rcPriorityFromProduct()) == null) {
                                strRcPriorityFromProduct = "";
                            }
                            linkedHashMap.put("recommend_info", strRcPriorityFromProduct);
                            linkedHashMap.put("request_id", ToolsKt.LJIIJ(nativeLiveCard));
                            linkedHashMap.put("outflow_order", String.valueOf(ToolsKt.LJFF(nativeLiveCard)));
                            LiveCardData liveCardData8 = nativeLiveCard.y;
                            if (liveCardData8 == null || (cardCommon = liveCardData8.getCardCommon()) == null || (resourceId = cardCommon.getResourceId()) == null) {
                                resourceId = "";
                            }
                            linkedHashMap.put("resource_id", resourceId);
                            LiveCardData liveCardData9 = nativeLiveCard.y;
                            if (liveCardData9 == null || (product2 = liveCardData9.getProduct()) == null || (productId = product2.getProductId()) == null) {
                                productId = "";
                            }
                            linkedHashMap.put("product_id", productId);
                            linkedHashMap.put("tab_id", ToolsKt.LJIILL(nativeLiveCard));
                            linkedHashMap.put("tab_name", ToolsKt.LJIILLIIL(nativeLiveCard));
                            linkedHashMap.put("enter_method", "h5");
                            LiveCardData liveCardData10 = nativeLiveCard.y;
                            if (liveCardData10 != null && (extra = liveCardData10.getExtra()) != null && Intrinsics.areEqual(extra.isLifeCard(), Boolean.TRUE)) {
                                linkedHashMap.put("is_life", ProfileManager.VERSION);
                                linkedHashMap.put("enter_method", "life_h5");
                            }
                            ToolsKt.LJJIII(nativeLiveCard.getItemData(), linkedHashMap);
                            String id2 = null;
                            ToolsKt.LJIJJLI(nativeLiveCard, "livesdk_live_window_show_start", null, linkedHashMap, null);
                            NativeLiveCard nativeLiveCard2 = this.this$0;
                            Intrinsics.checkNotNullParameter(nativeLiveCard2, "<this>");
                            C591790N2w.LIZIZ(nativeLiveCard2, "feed_ad_play", null);
                            NativeLiveCard nativeLiveCard3 = this.this$0;
                            Intrinsics.checkNotNullParameter(nativeLiveCard3, "<this>");
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                            linkedHashMap2.put("ecom_type", "live");
                            LiveCardData liveCardData11 = nativeLiveCard3.y;
                            if (liveCardData11 == null || (live2 = liveCardData11.getLive()) == null || (roomId2 = live2.getRoomId()) == null) {
                                roomId2 = "";
                            }
                            linkedHashMap2.put("room_id", roomId2);
                            LiveCardData liveCardData12 = nativeLiveCard3.y;
                            if (liveCardData12 != null && (user = liveCardData12.getUser()) != null) {
                                id2 = user.getId();
                            }
                            linkedHashMap2.put("anchor_id", id2);
                            LiveCardData liveCardData13 = nativeLiveCard3.y;
                            if (liveCardData13 == null || (strRcPriorityFromProduct2 = liveCardData13.rcPriorityFromProduct()) == null) {
                                strRcPriorityFromProduct2 = "";
                            }
                            linkedHashMap2.put("recommend_info", strRcPriorityFromProduct2);
                            linkedHashMap2.put("request_id", ToolsKt.LJIIJ(nativeLiveCard3));
                            linkedHashMap2.put("outflow_order", String.valueOf(ToolsKt.LJFF(nativeLiveCard3)));
                            LiveCardData liveCardData14 = nativeLiveCard3.y;
                            if (liveCardData14 != null && (product = liveCardData14.getProduct()) != null && (productId2 = product.getProductId()) != null) {
                                str6 = productId2;
                            }
                            linkedHashMap2.put("product_id", str6);
                            ToolsKt.LJJIII(nativeLiveCard3.getItemData(), linkedHashMap2);
                            ToolsKt.LJIJJLI(nativeLiveCard3, "ecom_card_auto_play", null, linkedHashMap2, null);
                        }
                    } else if (type.equals("sei")) {
                        NativeLiveCard nativeLiveCard4 = this.this$0;
                        if (nativeLiveCard4.y2) {
                            nativeLiveCard4.y2 = false;
                            nativeLiveCard4.E = System.currentTimeMillis();
                            C591700N2n.LIZIZ(this.this$0, 1, 0, null, 0, 14);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (this.x2 != null) {
            N2().addView(this.x2, new FrameLayout.LayoutParams(-1, -1));
        }
        ToolsKt.LJJIIJ(K2());
        this.k = true;
    }

    public final void a3(Bitmap bitmap) {
        if (this.itemView.getContext() == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = G2().getWidth();
        int height2 = G2().getHeight();
        if (width > 0 && height > 0 && width2 > 0 && height2 > 0) {
            float f = height / width;
            this.P3 = f;
            if (f <= 1.0f) {
                G2().setPadding(G2().getPaddingLeft(), C589700Mxp.LIZLLL(30), G2().getPaddingRight(), (G2().getHeight() - G2().getWidth()) - C589700Mxp.LIZLLL(30));
            } else if (f >= 1.25f) {
                PointF pointF = new PointF(0.5f, 0.0f);
                GenericDraweeHierarchy hierarchy = G2().getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                }
                GenericDraweeHierarchy hierarchy2 = G2().getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setActualImageFocusPoint(pointF);
                }
            }
            if (height > width) {
                return;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, width2, width2, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), C589700Mxp.LIZLLL(32));
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() * 1.68d), (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() * 1.68d), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, "createScaledBitmap(...)");
            Bitmap.Config config = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2.copy(config2, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, "copy(...)");
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bitmap bitmapLIZ = ToolsKt.LIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, 2);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() - C589700Mxp.LIZLLL(32), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), C589700Mxp.LIZLLL(32));
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth() * 1.68d), (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight() * 1.68d), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3, "createScaledBitmap(...)");
            Bitmap.Config config3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3.getConfig();
            Bitmap.Config config4 = Bitmap.Config.ARGB_8888;
            if (config3 != config4) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3.copy(config4, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3, "copy(...)");
            }
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Bitmap bitmapLIZ2 = ToolsKt.LIZ(context2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap3, 2);
            C589700Mxp.LJIILJJIL(C2());
            C589700Mxp.LJIILJJIL(A2());
            int i = height2 - width2;
            ToolsKt.LJJI(C2(), 0.0f, null, null, Integer.valueOf(i), null, null, null, null, false, null, 1015);
            ToolsKt.LJJI(A2(), 0.0f, null, null, Integer.valueOf(i), null, null, null, null, false, null, 1015);
            Matrix matrix = new Matrix();
            matrix.postTranslate((width2 - bitmapLIZ.getWidth()) / 2.0f, i - bitmapLIZ.getHeight());
            C2().setImageMatrix(matrix);
            C2().setImageBitmap(bitmapLIZ);
            Matrix matrix2 = new Matrix();
            matrix2.postTranslate((width2 - bitmapLIZ2.getWidth()) / 2.0f, 0.0f);
            A2().setImageMatrix(matrix2);
            A2().setImageBitmap(bitmapLIZ2);
        }
    }

    public final String t2(boolean z) {
        String schema;
        boolean zAreEqual;
        String productId;
        String resourceId;
        String strRcPriorityFromProduct;
        CommonData.MarketingData marketIngData;
        String transMeta;
        LiveCardData.Live live;
        List<String> relationTags;
        String str;
        LiveCardData.Live live2;
        List<String> relationTags2;
        CommonData.CardCommon cardCommon;
        CommonData.Product product;
        LiveCardData liveCardData = this.y;
        String str2 = "";
        if (liveCardData == null || (schema = liveCardData.getSchema()) == null) {
            schema = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("pop_type", "ecom_list_panel");
        }
        linkedHashMap.put("click_order", Integer.valueOf(ToolsKt.LJFF(this)));
        linkedHashMap.put("request_id", ToolsKt.LJIIJ(this));
        linkedHashMap.put("enter_from_merge", m2());
        LiveCardData liveCardData2 = this.y;
        if (liveCardData2 != null) {
            zAreEqual = Intrinsics.areEqual(liveCardData2.isAd(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            long jLIZJ = C591790N2w.LIZJ(this);
            String strLIZLLL = C591790N2w.LIZLLL(this);
            linkedHashMap.put("is_other_channel", "effective_ad");
            linkedHashMap.put("creative_id", Long.valueOf(jLIZJ));
            linkedHashMap.put("log_extra", strLIZLLL);
            linkedHashMap.put("is_effect_ad", Boolean.TRUE);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("creativeID", Long.valueOf(jLIZJ));
            jsonObject.addProperty("logExtra", strLIZLLL);
            linkedHashMap.put("effect_ad_extra", jsonObject.toString());
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("is_other_channel", "effective_ad");
            jsonObject2.addProperty("creative_id", Long.valueOf(jLIZJ));
            jsonObject2.addProperty("log_extra", strLIZLLL);
            linkedHashMap.put("extra_params", jsonObject2.toString());
        }
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("should_show_panel", (Number) 0);
        if (z) {
            jsonObject3.addProperty("pop_goods_detail", (Number) 1);
        } else {
            jsonObject3.addProperty("pop_goods_detail", (Number) 0);
        }
        LiveCardData liveCardData3 = this.y;
        if (liveCardData3 == null || (product = liveCardData3.getProduct()) == null || (productId = product.getProductId()) == null) {
            productId = "";
        }
        jsonObject3.addProperty("product_id", productId);
        JsonObject jsonObject4 = new JsonObject();
        jsonObject4.addProperty("previous_page", ToolsKt.LJ(this));
        jsonObject4.addProperty("outflow_order", Integer.valueOf(ToolsKt.LJFF(this)));
        jsonObject4.addProperty("click_order", Integer.valueOf(ToolsKt.LJFF(this)));
        LiveCardData liveCardData4 = this.y;
        if (liveCardData4 == null || (cardCommon = liveCardData4.getCardCommon()) == null || (resourceId = cardCommon.getResourceId()) == null) {
            resourceId = "";
        }
        jsonObject4.addProperty("resource_id", resourceId);
        jsonObject4.addProperty("entrance_type", "live");
        LiveCardData liveCardData5 = this.y;
        if (liveCardData5 == null || (strRcPriorityFromProduct = liveCardData5.rcPriorityFromProduct()) == null) {
            strRcPriorityFromProduct = "";
        }
        jsonObject4.addProperty("recommend_info", strRcPriorityFromProduct);
        jsonObject4.addProperty("tab_id", ToolsKt.LJIILL(this));
        jsonObject4.addProperty("tab_name", ToolsKt.LJIILLIIL(this));
        LiveCardData liveCardData6 = this.y;
        if (liveCardData6 != null && (live = liveCardData6.getLive()) != null && (relationTags = live.getRelationTags()) != null && !relationTags.isEmpty()) {
            LiveCardData liveCardData7 = this.y;
            if (liveCardData7 == null || (live2 = liveCardData7.getLive()) == null || (relationTags2 = live2.getRelationTags()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(relationTags2, 0)) == null) {
                str = "";
            }
            jsonObject4.addProperty("relation_tags", str);
        }
        LiveCardData liveCardData8 = this.y;
        if (liveCardData8 != null && Intrinsics.areEqual(liveCardData8.isAd(), Boolean.TRUE)) {
            jsonObject4.addProperty("is_other_channel", "effective_ad");
        }
        jsonObject4.addProperty("carrier_source", m2());
        LiveCardData liveCardData9 = this.y;
        if (liveCardData9 != null && (marketIngData = liveCardData9.getMarketIngData()) != null && (transMeta = marketIngData.getTransMeta()) != null) {
            str2 = transMeta;
        }
        jsonObject4.addProperty("trans_meta", str2);
        jsonObject3.add("pass_through_log_data", jsonObject4);
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("ecom_scene_id", ToolsKt.LJIIJJI(this));
        jsonObject3.add("multi_room_data", jsonObject5);
        jsonObject3.addProperty("carrier_source", m2());
        linkedHashMap.put("ecom_live_params", URLEncoder.encode(jsonObject3.toString()));
        return ToolsKt.LJIJ(schema, linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Float, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    public final void d3(float f) {
        Integer numValueOf;
        CommonModel$LayoutStyle infoLayout;
        CommonModel$LayoutStyle logoLayout;
        CommonModel$LayoutStyle logoLayout2;
        CommonModel$LayoutStyle logoTextLayout;
        int iIntValue;
        int i;
        List list;
        LiveCardModel.Live live;
        String animateImageUrl;
        CommonModel$LayoutStyle redPacketLayout;
        LiveCardModel.ElementStyle elementStyle;
        int animateImageWidth;
        int animateImageHeight;
        String content;
        LiveCardModel.Live live2;
        LiveCardModel.Live live3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LiveCardModel.Live live4;
        LiveCardModel.Live live5;
        CommonModel$LayoutStyle redPacketLayout2;
        ConstraintLayout.LayoutParams layoutParams;
        Integer left;
        LiveCardModel.ElementStyle elementStyle2;
        int iIntValue2;
        float f2;
        int iLIZLLL;
        int iLIZLLL2;
        LiveCardModel.ElementStyle elementStyle3;
        CommonModel$LayoutStyle arriveTimeIconLayout;
        Integer bottom;
        LiveCardModel.ElementStyle elementStyle4;
        CommonModel$LayoutStyle arriveTimeIconLayout2;
        Integer left2;
        CommonModel$LayoutStyle arriveTimeIconLayout3;
        int iLIZLLL3;
        LiveCardModel.ElementStyle elementStyle5;
        CommonModel$LayoutStyle arriveTimeIconLayout4;
        Integer right;
        LiveCardModel.ElementStyle elementStyle6;
        LiveCardModel.ElementStyle elementStyle7;
        CommonModel$CusTextStyle arriveTimeTextStyle;
        Integer fontSize;
        LiveCardModel.ElementStyle elementStyle8;
        CommonModel$LayoutStyle arriveTimeTextLayout;
        Integer height;
        LiveCardModel.ElementStyle elementStyle9;
        CommonModel$CusTextStyle logoTextStyle;
        Integer fontSize2;
        LiveCardModel.ElementStyle elementStyle10;
        LiveCardModel.ElementStyle elementStyle11;
        LiveCardModel.ElementStyle elementStyle12;
        LiveCardModel.ElementStyle elementStyle13;
        LiveCardModel.ElementStyle elementStyle14;
        Double height2;
        Integer num;
        this.H3 = f;
        C583840MoN c583840MoN = this.P;
        String content2 = null;
        if (c583840MoN != null && (num = c583840MoN.LIZ) != null && num.intValue() > 0) {
            numValueOf = Integer.valueOf(C589700Mxp.LIZLLL(num));
        } else {
            numValueOf = null;
        }
        LiveCardModel liveCardModel = this.C2;
        if (liveCardModel != null && (elementStyle14 = liveCardModel.getElementStyle()) != null && (height2 = elementStyle14.getHeight()) != null && height2.doubleValue() > 0.0d) {
            Z2(ToolsKt.LIZJ(Double.valueOf(height2.doubleValue()), this.itemView.getContext(), ((Boolean) this.k4.getValue()).booleanValue(), numValueOf));
        }
        BottomInfoView bottomInfoViewX2 = x2();
        LiveCardModel liveCardModel2 = this.C2;
        if (liveCardModel2 != null && (elementStyle13 = liveCardModel2.getElementStyle()) != null) {
            infoLayout = elementStyle13.getInfoLayout();
        } else {
            infoLayout = null;
        }
        ToolsKt.LJJI(bottomInfoViewX2, f, infoLayout, null, null, Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), Integer.valueOf(C589700Mxp.LIZLLL(8)), false, null, 780);
        View viewM2 = M2();
        LiveCardModel liveCardModel3 = this.C2;
        if (liveCardModel3 != null && (elementStyle12 = liveCardModel3.getElementStyle()) != null) {
            logoLayout = elementStyle12.getLogoLayout();
        } else {
            logoLayout = null;
        }
        ToolsKt.LJJI(viewM2, 0.0f, logoLayout, null, 18, 8, 8, null, null, true, numValueOf, 197);
        ToolsKt.LJJII(C589700Mxp.LIZLLL(10) * f, M2());
        SimpleDraweeView simpleDraweeViewK2 = K2();
        LiveCardModel liveCardModel4 = this.C2;
        if (liveCardModel4 != null && (elementStyle11 = liveCardModel4.getElementStyle()) != null) {
            logoLayout2 = elementStyle11.getLogoLayout();
        } else {
            logoLayout2 = null;
        }
        ToolsKt.LJJI(simpleDraweeViewK2, 0.0f, logoLayout2, 18, 18, null, null, 4, null, true, numValueOf, 177);
        TextView textViewJ2 = J2();
        LiveCardModel liveCardModel5 = this.C2;
        if (liveCardModel5 != null && (elementStyle10 = liveCardModel5.getElementStyle()) != null) {
            logoTextLayout = elementStyle10.getLogoTextLayout();
        } else {
            logoTextLayout = null;
        }
        ToolsKt.LJJI(textViewJ2, 0.0f, logoTextLayout, null, null, null, null, 8, null, true, numValueOf, 189);
        TextView textViewJ22 = J2();
        LiveCardModel liveCardModel6 = this.C2;
        int iIntValue3 = 11;
        if (liveCardModel6 != null && (elementStyle9 = liveCardModel6.getElementStyle()) != null && (logoTextStyle = elementStyle9.getLogoTextStyle()) != null && (fontSize2 = logoTextStyle.getFontSize()) != null) {
            iIntValue = fontSize2.intValue();
        } else {
            iIntValue = 11;
        }
        textViewJ22.setTextSize(1, iIntValue * this.H3);
        if (v2().getVisibility() == 0) {
            LiveCardModel liveCardModel7 = this.C2;
            if (liveCardModel7 != null && (elementStyle8 = liveCardModel7.getElementStyle()) != null && (arriveTimeTextLayout = elementStyle8.getArriveTimeTextLayout()) != null && (height = arriveTimeTextLayout.getHeight()) != null) {
                iIntValue2 = height.intValue();
            } else {
                iIntValue2 = -2;
            }
            ProductTextView productTextViewV2 = v2();
            if (iIntValue2 > 0) {
                f2 = f;
            } else {
                f2 = 1.0f;
            }
            ToolsKt.LJJI(productTextViewV2, f2, null, null, Integer.valueOf(iIntValue2), null, null, null, null, false, null, 1014);
            ProductTextView productTextViewV22 = v2();
            LiveCardModel liveCardModel8 = this.C2;
            if (liveCardModel8 != null && (elementStyle7 = liveCardModel8.getElementStyle()) != null && (arriveTimeTextStyle = elementStyle7.getArriveTimeTextStyle()) != null && (fontSize = arriveTimeTextStyle.getFontSize()) != null) {
                iIntValue3 = fontSize.intValue();
            }
            productTextViewV22.setTextSize(1, iIntValue3 * this.H3);
            if (w2().getVisibility() == 0) {
                SimpleDraweeView simpleDraweeViewW2 = w2();
                LiveCardModel liveCardModel9 = this.C2;
                if (liveCardModel9 != null && (elementStyle6 = liveCardModel9.getElementStyle()) != null) {
                    arriveTimeIconLayout3 = elementStyle6.getArriveTimeIconLayout();
                } else {
                    arriveTimeIconLayout3 = null;
                }
                list = 0;
                i = 4;
                ToolsKt.LJJI(simpleDraweeViewW2, f, arriveTimeIconLayout3, Integer.valueOf(C589700Mxp.LIZLLL(12)), Integer.valueOf(C589700Mxp.LIZLLL(12)), Integer.valueOf(C589700Mxp.LIZLLL(6)), null, null, Integer.valueOf(C589700Mxp.LIZLLL(8)), false, null, 864);
                ProductTextView productTextViewV23 = v2();
                LiveCardModel liveCardModel10 = this.C2;
                if (liveCardModel10 != null && (elementStyle5 = liveCardModel10.getElementStyle()) != null && (arriveTimeIconLayout4 = elementStyle5.getArriveTimeIconLayout()) != null && (right = arriveTimeIconLayout4.getRight()) != null) {
                    iLIZLLL3 = right.intValue();
                } else {
                    iLIZLLL3 = C589700Mxp.LIZLLL(2);
                }
                ToolsKt.LJJI(productTextViewV23, f, null, null, null, Integer.valueOf(iLIZLLL3), null, null, null, false, null, 1006);
            } else {
                i = 4;
                ProductTextView productTextViewV24 = v2();
                LiveCardModel liveCardModel11 = this.C2;
                if (liveCardModel11 != null && (elementStyle4 = liveCardModel11.getElementStyle()) != null && (arriveTimeIconLayout2 = elementStyle4.getArriveTimeIconLayout()) != null && (left2 = arriveTimeIconLayout2.getLeft()) != null) {
                    iLIZLLL = left2.intValue();
                } else {
                    iLIZLLL = C589700Mxp.LIZLLL(6);
                }
                Integer numValueOf2 = Integer.valueOf(iLIZLLL + C589700Mxp.LIZLLL(2));
                LiveCardModel liveCardModel12 = this.C2;
                if (liveCardModel12 != null && (elementStyle3 = liveCardModel12.getElementStyle()) != null && (arriveTimeIconLayout = elementStyle3.getArriveTimeIconLayout()) != null && (bottom = arriveTimeIconLayout.getBottom()) != null) {
                    iLIZLLL2 = bottom.intValue();
                } else {
                    iLIZLLL2 = C589700Mxp.LIZLLL(8);
                }
                ToolsKt.LJJI(productTextViewV24, f, null, null, null, numValueOf2, null, null, Integer.valueOf(iLIZLLL2), false, null, 878);
                list = null;
            }
        } else {
            i = 4;
            list = null;
        }
        LiveCardModel liveCardModel13 = this.C2;
        if (liveCardModel13 != null && (live = liveCardModel13.getLive()) != null && (animateImageUrl = live.getAnimateImageUrl()) != null && animateImageUrl.length() != 0) {
            if (((Boolean) this.m4.getValue()).booleanValue()) {
                LiveCardModel liveCardModel14 = this.C2;
                if (liveCardModel14 != null && (elementStyle2 = liveCardModel14.getElementStyle()) != null) {
                    redPacketLayout2 = elementStyle2.getRedPacketLayout();
                } else {
                    redPacketLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = P2().getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                    if (redPacketLayout2 != null) {
                        left = redPacketLayout2.getLeft();
                    } else {
                        left = null;
                    }
                    if (left != null && redPacketLayout2.getTop() != null) {
                        layoutParams.leftToLeft = G2().getId();
                        layoutParams.topToTop = G2().getId();
                        layoutParams.rightToRight = -1;
                        layoutParams.bottomToBottom = -1;
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                        ToolsKt.LJJI(P2(), this.H3, redPacketLayout2, Integer.valueOf(C589700Mxp.LIZLLL(30)), null, Integer.valueOf(C589700Mxp.LIZLLL(Integer.valueOf(i))), Integer.valueOf(C589700Mxp.LIZLLL(10)), null, null, false, null, 968);
                    } else {
                        layoutParams.leftToLeft = -1;
                        layoutParams.topToTop = -1;
                        layoutParams.rightToRight = G2().getId();
                        layoutParams.bottomToBottom = G2().getId();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
                        ToolsKt.LJJI(P2(), this.H3, redPacketLayout2, Integer.valueOf(C589700Mxp.LIZLLL(30)), null, null, null, Integer.valueOf(C589700Mxp.LIZLLL(Integer.valueOf(i))), Integer.valueOf(C589700Mxp.LIZLLL(10)), false, null, 824);
                    }
                }
            } else {
                SimpleDraweeView simpleDraweeViewP2 = P2();
                LiveCardModel liveCardModel15 = this.C2;
                if (liveCardModel15 != null && (elementStyle = liveCardModel15.getElementStyle()) != null) {
                    redPacketLayout = elementStyle.getRedPacketLayout();
                } else {
                    redPacketLayout = null;
                }
                ToolsKt.LJJI(simpleDraweeViewP2, f, redPacketLayout, Integer.valueOf(C589700Mxp.LIZLLL(30)), null, null, null, Integer.valueOf(C589700Mxp.LIZLLL(Integer.valueOf(i))), Integer.valueOf(C589700Mxp.LIZLLL(10)), false, null, 824);
            }
            P2().setVisibility(0);
            SimpleDraweeView simpleDraweeViewP22 = P2();
            SimpleDraweeView view = P2();
            Intrinsics.checkNotNullParameter(view, "view");
            C346890Dc4 c346890Dc4 = new C346890Dc4(view);
            C0N38 c0n38 = this.L;
            if (!C585190MqY.LIZ(simpleDraweeViewP22, c346890Dc4, animateImageUrl, c0n38.LIZ, c0n38.LJ)) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderLIZLLL = ToolsKt.LIZLLL(P2(), animateImageUrl);
                pipelineDraweeControllerBuilderLIZLLL.setAutoPlayAnimations(true);
                P2().setController(pipelineDraweeControllerBuilderLIZLLL.build());
            }
            LiveCardModel liveCardModel16 = this.C2;
            if (liveCardModel16 != null && (live5 = liveCardModel16.getLive()) != null) {
                animateImageWidth = live5.getAnimateImageWidth();
            } else {
                animateImageWidth = 0;
            }
            LiveCardModel liveCardModel17 = this.C2;
            if (liveCardModel17 != null && (live4 = liveCardModel17.getLive()) != null) {
                animateImageHeight = live4.getAnimateImageHeight();
            } else {
                animateImageHeight = 0;
            }
            if (animateImageWidth > 0 && animateImageHeight > 0) {
                if (((Boolean) this.m4.getValue()).booleanValue()) {
                    list = 0;
                    ToolsKt.LJJI(P2(), f, null, Integer.valueOf(C589700Mxp.LIZLLL(Integer.valueOf(animateImageWidth))), Integer.valueOf(C589700Mxp.LIZLLL(Integer.valueOf(animateImageHeight))), null, null, null, null, false, null, 1010);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = P2().getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams.width = C589700Mxp.LIZLLL(Integer.valueOf(animateImageWidth));
                        marginLayoutParams.height = C589700Mxp.LIZLLL(Integer.valueOf(animateImageHeight));
                    }
                }
            }
            if (((Boolean) this.m4.getValue()).booleanValue()) {
                LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                LiveCardModel liveCardModel18 = this.C2;
                if (liveCardModel18 != null && (live3 = liveCardModel18.getLive()) != null) {
                    content = live3.getContent();
                } else {
                    content = null;
                }
                if (loaderUtils.isNotNullOrEmpty(content)) {
                    ProductTextView productTextViewR2 = R2();
                    LiveCardModel liveCardModel19 = this.C2;
                    if (liveCardModel19 != null && (live2 = liveCardModel19.getLive()) != null) {
                        content2 = live2.getContent();
                    }
                    Float[] fArr = new Float[i];
                    fArr[0] = Float.valueOf(6.0f);
                    fArr[1] = Float.valueOf(6.0f);
                    fArr[2] = Float.valueOf(6.0f);
                    fArr[3] = Float.valueOf(6.0f);
                    productTextViewR2.LJIJJLI(new ProductTextWithImage.Companion.TextBaseUIParams(content2, new ProductStyle(list, list, "#FFFFFFFF", Float.valueOf(8.0f), Integer.valueOf(LivePhotoEditExperiments.DEFAULT), list, "DouyinNumberABC-Medium", list, list, Float.valueOf(1.0f), Float.valueOf(1.0f), list, list, list, list, list, 1, new Shape(CollectionsKt__CollectionsKt.listOf((Object[]) fArr), list, list, "#B2000000"), list, list, list)));
                    C589700Mxp.LJIILJJIL(R2());
                } else {
                    C589700Mxp.LJFF(R2());
                }
            }
        } else {
            P2().setVisibility(8);
            C589700Mxp.LJFF(R2());
        }
        c3();
        x2().setViewScaleSize(f);
        FeedbackView feedbackView = this.T2.LIZLLL;
        if (feedbackView != null) {
            feedbackView.setViewScale(f);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String source, String pageSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        super.onPageVisibleChange(z, source, pageSource);
        if (Intrinsics.areEqual(source, "page") && Intrinsics.areEqual(pageSource, "other")) {
            return;
        }
        if (z) {
            if (!this.o3) {
                this.G2 = System.currentTimeMillis();
                C591790N2w.LIZIZ(this, "feed_ad_show", null);
                this.o3 = true;
            }
            ToolsKt.LJJIIJ(P2());
            return;
        }
        C591790N2w.LIZIZ(this, "feed_ad_show_over", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.G2))));
        this.G2 = System.currentTimeMillis();
        this.o3 = false;
        ToolsKt.LJJIIJZLJL(P2());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0N2A, android.view.View$OnLongClickListener] */
    public NativeLiveCard(final View itemView, boolean z, Integer num, boolean z2, Fragment fragment, View view, int i, C586590Mso pageStateChangeObserver, C0N38 imageXMonitorTag, final C591040Mzz c591040Mzz, C0N1J c0n1j, final String str, String str2, boolean z3, MutableLiveData<Float> mutableLiveData, LifecycleOwner lifecycleOwner, C583840MoN c583840MoN, String str3) {
        super(itemView, fragment, view, i, num, pageStateChangeObserver, c591040Mzz, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(pageStateChangeObserver, "pageStateChangeObserver");
        Intrinsics.checkNotNullParameter(imageXMonitorTag, "imageXMonitorTag");
        this.I = new C0N28(itemView);
        this.f7178J = z;
        this.K = z2;
        this.L = imageXMonitorTag;
        this.M = c0n1j;
        this.N = z3;
        this.f7179O = mutableLiveData;
        this.P = c583840MoN;
        this.Q = str3;
        this.T = LazyKt__LazyJVMKt.lazy(new Function0<ECRoundedConstraintLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveCardRootView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ECRoundedConstraintLayout invoke() {
                return (ECRoundedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgp);
            }
        });
        this.U = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveViewContainer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.paf);
            }
        });
        this.V = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveCoverImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3r);
            }
        });
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 300));
        this.f7180X = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveLayerMessage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7g);
            }
        });
        this.f7181Y = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$windVanePanel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4_k_res_0x7f0acac1);
            }
        });
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 296));
        this.H0 = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveLayerPlayIcon$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7h);
            }
        });
        this.L0 = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveLayerMerchantImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7e);
            }
        });
        this.P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(291));
        this.V0 = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveLayerMerchantName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7f);
            }
        });
        this.b1 = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveWidgetImage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pa7);
            }
        });
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 303));
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 298));
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 297));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 301));
        this.x1 = LazyKt__LazyJVMKt.lazy(new Function0<ProductView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$productView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ProductView invoke() {
                return (ProductView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qm_);
            }
        });
        this.y1 = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$maskView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fa0);
            }
        });
        this.C1 = LazyKt__LazyJVMKt.lazy(new Function0<BottomInfoView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$bottomInfoView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ BottomInfoView invoke() {
                return (BottomInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b84);
            }
        });
        this.H1 = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveWatchedView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pa2);
            }
        });
        this.L1 = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$liveMuteImg$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ImageView invoke() {
                return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgg);
            }
        });
        this.P1 = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$livePlayInfoContainer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7i);
            }
        });
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 293));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 294));
        this.b2 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 295));
        this.g2 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 304));
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 299));
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 302));
        this.y2 = true;
        this.G2 = System.currentTimeMillis();
        this.H2 = System.currentTimeMillis();
        this.P2 = "";
        this.T2 = new FeedBackWidget(1, this);
        this.o3 = true;
        this.G3 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(293));
        this.H3 = 1.0f;
        this.P3 = 1.0f;
        AObjectS152S0100000_14 aObjectS152S0100000_14 = new AObjectS152S0100000_14(this, 21);
        this.V3 = aObjectS152S0100000_14;
        this.b4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(294));
        this.k4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(289));
        this.l4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(292));
        this.m4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(290));
        this.n4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(288));
        T2().E1(imageXMonitorTag.LIZ, imageXMonitorTag.LIZLLL);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0N2l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC591680N2l.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC591680N2l viewOnClickListenerC591680N2l, View view2) {
                String roomId;
                String btmCD;
                Map<String, Object> bcm;
                Object obj;
                String str4;
                Object objCarryRCInfoWindVaneParams;
                String str5;
                String cover;
                int iIntValue;
                int iIntValue2;
                float f;
                LiveCardModel.Experiment experiment;
                String str6;
                CommonData.Product product;
                CommonData.UrlStruct cover2;
                List<String> urlList;
                CommonData.Product product2;
                CommonData.UrlStruct cover3;
                List<String> urlList2;
                LiveCardData.Live live;
                LiveCardData.Live.Cover cover4;
                Integer height;
                LiveCardData.Live live2;
                LiveCardData.Live.Cover cover5;
                Integer width;
                LiveCardModel.Live live3;
                CommonData.WindVaneEventData windVaneData;
                String windVaneSchema;
                CommonData.WindVaneEventData windVaneData2;
                Object obj2;
                Object obj3;
                String roomId2;
                ECNAMallCardExtra eCNAMallCardExtraLIZJ;
                Map<String, String> bcmData;
                String roomId3;
                LiveCardData.Live live4;
                LiveCardData.Live live5;
                String str7;
                CommonData.Extra extra;
                Map<String, Object> bcm2;
                String str8;
                CommonData.Extra extra2;
                Map<String, Object> bcm3;
                String strLIZ;
                String str9;
                CommonData.Extra extra3;
                LiveCardData.Live live6;
                viewOnClickListenerC591680N2l.getClass();
                C591670N2k c591670N2k = C591670N2k.LIZ;
                NativeLiveCard nativeLiveCard = viewOnClickListenerC591680N2l.a;
                String str10 = nativeLiveCard.P2;
                LiveCardData liveCardData = nativeLiveCard.y;
                String simpleName = null;
                if (liveCardData != null && (live6 = liveCardData.getLive()) != null) {
                    roomId = live6.getRoomId();
                } else {
                    roomId = null;
                }
                c591670N2k.getClass();
                C591670N2k.LIZ(str10, roomId);
                C591790N2w.LJI(viewOnClickListenerC591680N2l.a, false, System.currentTimeMillis() - viewOnClickListenerC591680N2l.a.G2);
                LiveCardData liveCardData2 = viewOnClickListenerC591680N2l.a.y;
                if (liveCardData2 == null || (btmCD = liveCardData2.getBtmCD()) == null) {
                    btmCD = "c9582.d6936";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(btmCD);
                sb.append("_i");
                sb.append(ToolsKt.LJFF(viewOnClickListenerC591680N2l.a) + 1);
                String strRelease = StringBuilderCache.release(sb);
                C591700N2n.LIZLLL(viewOnClickListenerC591680N2l.a, false, strRelease);
                NativeLiveCard nativeLiveCard2 = viewOnClickListenerC591680N2l.a;
                if (nativeLiveCard2.v2) {
                    C591700N2n.LIZ(nativeLiveCard2, nativeLiveCard2.y, null, 6);
                }
                NativeLiveCard nativeLiveCard3 = viewOnClickListenerC591680N2l.a;
                LiveCardData liveCardData3 = nativeLiveCard3.y;
                if (liveCardData3 != null && (extra3 = liveCardData3.getExtra()) != null) {
                    bcm = extra3.getBcm();
                } else {
                    bcm = null;
                }
                if (bcm != null) {
                    obj = bcm.get("bcm_em_id");
                } else {
                    obj = null;
                }
                if ((obj instanceof String) && (str9 = (String) obj) != null && str9.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(bcm);
                    linkedHashMap.put("card_type", "直播间");
                    ToolsKt.LJIJJLI(nativeLiveCard3, "marketing_click", strRelease, linkedHashMap, ECHybridGsonUtilKt.toJSONObject(bcm));
                }
                String strF2 = viewOnClickListenerC591680N2l.a.F2();
                JsonObject jsonObject = new JsonObject();
                NativeLiveCard nativeLiveCard4 = viewOnClickListenerC591680N2l.a;
                if (!HybridAppInfoService.INSTANCE.isToutiao() && !Intrinsics.areEqual(ToolsKt.LJIIIZ(nativeLiveCard4).get("page_name"), "order_homepage")) {
                    str4 = "xtab_homepage";
                } else {
                    str4 = "order_center";
                }
                jsonObject.addProperty("enter_from", str4);
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C591760N2t c591760N2t = C591760N2t.LIZIZ;
                InterfaceC585640MrH iHybridHostECSchemaMonitorService = c591760N2t.getIHybridHostECSchemaMonitorService();
                if (iHybridHostECSchemaMonitorService != null && (strLIZ = iHybridHostECSchemaMonitorService.LIZ("ecom_native_mall_live")) != null) {
                    View view3 = itemView;
                    InterfaceC585640MrH iHybridHostECSchemaMonitorService2 = c591760N2t.getIHybridHostECSchemaMonitorService();
                    if (iHybridHostECSchemaMonitorService2 != null) {
                        Context context = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iHybridHostECSchemaMonitorService2.monitor(context, "ecom_na_mall_live_schema", strF2, string, strLIZ);
                    }
                }
                if (BtmSDK.INSTANCE.useV2Api()) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "live"));
                    LiveCardData liveCardData4 = viewOnClickListenerC591680N2l.a.y;
                    if (liveCardData4 != null && (extra2 = liveCardData4.getExtra()) != null && (bcm3 = extra2.getBcm()) != null) {
                        obj2 = bcm3.get("bcm_em_id");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof String) && (str8 = (String) obj2) != null && str8.length() != 0) {
                        mapMutableMapOf.put("bcm_em_id", str8);
                    }
                    LiveCardData liveCardData5 = viewOnClickListenerC591680N2l.a.y;
                    if (liveCardData5 != null && (extra = liveCardData5.getExtra()) != null && (bcm2 = extra.getBcm()) != null) {
                        obj3 = bcm2.get("bcm_em");
                    } else {
                        obj3 = null;
                    }
                    if ((obj3 instanceof String) && (str7 = (String) obj3) != null && str7.length() != 0) {
                        mapMutableMapOf.put("bcm_em", str7);
                    }
                    LiveCardData liveCardData6 = viewOnClickListenerC591680N2l.a.y;
                    if (liveCardData6 != null && (live5 = liveCardData6.getLive()) != null) {
                        roomId2 = live5.getRoomId();
                    } else {
                        roomId2 = null;
                    }
                    if (!TextUtils.isEmpty(roomId2)) {
                        LiveCardData liveCardData7 = viewOnClickListenerC591680N2l.a.y;
                        if (liveCardData7 != null && (live4 = liveCardData7.getLive()) != null) {
                            roomId3 = live4.getRoomId();
                        } else {
                            roomId3 = null;
                        }
                        mapMutableMapOf.put("room_id", roomId3);
                    }
                    ECHybridListItemVO itemData = viewOnClickListenerC591680N2l.a.getItemData();
                    if (itemData != null && (eCNAMallCardExtraLIZJ = itemData.LIZJ()) != null && (bcmData = eCNAMallCardExtraLIZJ.getBcmData()) != null) {
                        mapMutableMapOf.putAll(bcmData);
                    }
                    C0N2Y c0n2y = C0N2Y.LIZ;
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", strRelease), TuplesKt.to("bcm", mapMutableMapOf));
                    PageFinder pageFinderVia = PageFinder.via(itemView);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Context context2 = itemView.getContext();
                    c0n2y.getClass();
                    strF2 = C0N2Y.LIZ(strF2, mapMapOf, pageFinderVia, context2, false);
                } else {
                    ToolsKt.LJJ(viewOnClickListenerC591680N2l.a, itemView, strRelease, new JSONObject().put("type", "live"));
                }
                NativeLiveCard nativeLiveCard5 = viewOnClickListenerC591680N2l.a;
                Pair[] pairArr = new Pair[3];
                LiveCardData liveCardData8 = nativeLiveCard5.y;
                if (liveCardData8 != null) {
                    objCarryRCInfoWindVaneParams = liveCardData8.carryRCInfoWindVaneParams();
                } else {
                    objCarryRCInfoWindVaneParams = null;
                }
                pairArr[0] = TuplesKt.to("wind_vane_params", objCarryRCInfoWindVaneParams);
                pairArr[1] = TuplesKt.to("index", Integer.valueOf(ToolsKt.LJFF(nativeLiveCard5)));
                pairArr[2] = TuplesKt.to("section_index", Integer.valueOf(ToolsKt.LJIILJJIL(nativeLiveCard5)));
                Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
                LiveCardData liveCardData9 = nativeLiveCard5.y;
                if (liveCardData9 != null && (windVaneData = liveCardData9.getWindVaneData()) != null && (windVaneSchema = windVaneData.getWindVaneSchema()) != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(windVaneSchema)) {
                    LiveCardData liveCardData10 = nativeLiveCard5.y;
                    if (liveCardData10 != null) {
                        windVaneData2 = liveCardData10.getWindVaneData();
                    } else {
                        windVaneData2 = null;
                    }
                    mapMutableMapOf2.put("wind_vane_data", C591350N1e.LIZLLL(windVaneData2));
                }
                LiveCardData liveCardData11 = nativeLiveCard5.y;
                if (liveCardData11 != null && Intrinsics.areEqual(liveCardData11.getDisableVane(), Boolean.TRUE)) {
                    LastActionRecorderKt.LIZ(nativeLiveCard5, false, null);
                } else {
                    LastActionRecorderKt.LIZ(nativeLiveCard5, true, new ALambdaS487S0200000_14(mapMutableMapOf2, (Map<String, Object>) nativeLiveCard5, (NativeLiveCard) 56));
                }
                C0N33.LIZIZ();
                NativeLiveCard nativeLiveCard6 = viewOnClickListenerC591680N2l.a;
                if (nativeLiveCard6.x2 != null && nativeLiveCard6.f7178J) {
                    nativeLiveCard6.V2 = true;
                }
                if (((Number) nativeLiveCard6.l4.getValue()).intValue() > 0 && ((String) viewOnClickListenerC591680N2l.a.n4.getValue()).length() > 0 && (str5 = str) != null && str5.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) viewOnClickListenerC591680N2l.a.n4.getValue(), (CharSequence) str, false, 2, (Object) null)) {
                    Lazy lazy = TransitionAnimationHelper.LIZ;
                    TransitionAnimationHelper.LJII(viewOnClickListenerC591680N2l.a.D2(), "live");
                    LiveCardModel liveCardModel = viewOnClickListenerC591680N2l.a.C2;
                    if (liveCardModel != null && (live3 = liveCardModel.getLive()) != null) {
                        cover = live3.getCover();
                    } else {
                        cover = null;
                    }
                    LiveCardData liveCardData12 = viewOnClickListenerC591680N2l.a.y;
                    if (liveCardData12 != null && (live2 = liveCardData12.getLive()) != null && (cover5 = live2.getCover()) != null && (width = cover5.getWidth()) != null) {
                        iIntValue = width.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    LiveCardData liveCardData13 = viewOnClickListenerC591680N2l.a.y;
                    if (liveCardData13 != null && (live = liveCardData13.getLive()) != null && (cover4 = live.getCover()) != null && (height = cover4.getHeight()) != null) {
                        iIntValue2 = height.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue > 0 && iIntValue2 > 0) {
                        f = iIntValue2 / iIntValue;
                    } else {
                        f = 1.0f;
                    }
                    LiveCardModel liveCardModel2 = viewOnClickListenerC591680N2l.a.C2;
                    if (liveCardModel2 != null && (experiment = liveCardModel2.getExperiment()) != null && experiment.getLiveCardChangeCover()) {
                        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                        LiveCardData liveCardData14 = viewOnClickListenerC591680N2l.a.y;
                        if (liveCardData14 != null && (product2 = liveCardData14.getProduct()) != null && (cover3 = product2.getCover()) != null && (urlList2 = cover3.getUrlList()) != null) {
                            str6 = urlList2.get(0);
                        } else {
                            str6 = null;
                        }
                        if (loaderUtils.isNotNullOrEmpty(str6)) {
                            LiveCardData liveCardData15 = viewOnClickListenerC591680N2l.a.y;
                            if (liveCardData15 != null && (product = liveCardData15.getProduct()) != null && (cover2 = product.getCover()) != null && (urlList = cover2.getUrlList()) != null) {
                                cover = urlList.get(0);
                            } else {
                                cover = null;
                            }
                            f = viewOnClickListenerC591680N2l.a.P3;
                        }
                    }
                    ECRoundedConstraintLayout view4 = viewOnClickListenerC591680N2l.a.D2();
                    if (cover == null) {
                        cover = "";
                    }
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Rect rect = new Rect();
                    if (view4.getGlobalVisibleRect(rect)) {
                        C0N33.LIZLLL = rect.left;
                        C0N33.LJ = rect.top;
                        C0N33.LJFF = rect.width();
                        C0N33.LJI = rect.height();
                    }
                    C0N33.LJII = cover;
                    C0N33.LJIIIIZZ = f;
                    C0N33.LIZ = 343L;
                }
                if (((Number) viewOnClickListenerC591680N2l.a.l4.getValue()).intValue() == 1) {
                    C0N33.LJIIIZ = true;
                }
                NativeLiveCard nativeLiveCard7 = viewOnClickListenerC591680N2l.a;
                IHybridLiveBoxView iHybridLiveBoxView = nativeLiveCard7.x2;
                if (iHybridLiveBoxView != null && nativeLiveCard7.f7178J) {
                    iHybridLiveBoxView.enterDetail(MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", strF2)));
                } else {
                    if (((Number) nativeLiveCard7.l4.getValue()).intValue() == 2) {
                        C0N33.LJIIIZ = true;
                    }
                    C0N30.LIZIZ.LIZIZ(itemView.getContext(), strF2, null);
                }
                ToolsKt.LJIJJ(viewOnClickListenerC591680N2l.a, strF2, "go_live_inner");
                String str11 = str;
                if (str11 != null) {
                    ToolsKt.LJIJI(viewOnClickListenerC591680N2l.a, str11, "go_live_inner");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC591680N2l.toString());
                        sb2.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveCard$cardClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveCard$cardClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(N2(), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(x2(), onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(T2(), new View.OnClickListener() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                String roomId;
                Map<String, String> mapEmptyMap;
                String str4;
                String strLIZ;
                ECNAMallCardExtra eCNAMallCardExtraLIZJ;
                LiveCardData.Live live;
                anonymousClass1.getClass();
                C591670N2k c591670N2k = C591670N2k.LIZ;
                NativeLiveCard nativeLiveCard = NativeLiveCard.this;
                String str5 = nativeLiveCard.P2;
                LiveCardData liveCardData = nativeLiveCard.y;
                String simpleName = null;
                if (liveCardData != null && (live = liveCardData.getLive()) != null) {
                    roomId = live.getRoomId();
                } else {
                    roomId = null;
                }
                c591670N2k.getClass();
                C591670N2k.LIZ(str5, roomId);
                LastActionRecorderKt.LIZ(NativeLiveCard.this, false, null);
                C591790N2w.LJI(NativeLiveCard.this, true, System.currentTimeMillis() - NativeLiveCard.this.G2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c9582.d6936_i");
                sb.append(ToolsKt.LJFF(NativeLiveCard.this) + 1);
                String strRelease = StringBuilderCache.release(sb);
                C591700N2n.LIZLLL(NativeLiveCard.this, true, strRelease);
                C591820N2z c591820N2z = C591820N2z.LIZ;
                ECHybridListItemVO itemData = NativeLiveCard.this.getItemData();
                if (itemData == null || (eCNAMallCardExtraLIZJ = itemData.LIZJ()) == null || (mapEmptyMap = eCNAMallCardExtraLIZJ.getSchemaMap()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                int iLJFF = ToolsKt.LJFF(NativeLiveCard.this);
                final NativeLiveCard nativeLiveCard2 = NativeLiveCard.this;
                Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard$1$schema$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        return nativeLiveCard2.t2(true);
                    }
                };
                c591820N2z.getClass();
                String strLIZ2 = C591820N2z.LIZ(mapEmptyMap, true, iLJFF, function0);
                JsonObject jsonObject = new JsonObject();
                NativeLiveCard nativeLiveCard3 = NativeLiveCard.this;
                if (!HybridAppInfoService.INSTANCE.isToutiao() && !Intrinsics.areEqual(ToolsKt.LJIIIZ(nativeLiveCard3).get("page_name"), "order_homepage")) {
                    str4 = "xtab_homepage";
                } else {
                    str4 = "order_center";
                }
                jsonObject.addProperty("enter_from", str4);
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C591760N2t c591760N2t = C591760N2t.LIZIZ;
                InterfaceC585640MrH iHybridHostECSchemaMonitorService = c591760N2t.getIHybridHostECSchemaMonitorService();
                if (iHybridHostECSchemaMonitorService != null && (strLIZ = iHybridHostECSchemaMonitorService.LIZ("ecom_native_mall_live")) != null) {
                    View view3 = itemView;
                    InterfaceC585640MrH iHybridHostECSchemaMonitorService2 = c591760N2t.getIHybridHostECSchemaMonitorService();
                    if (iHybridHostECSchemaMonitorService2 != null) {
                        Context context = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iHybridHostECSchemaMonitorService2.monitor(context, "ecom_na_mall_live_schema", strLIZ2, string, strLIZ);
                    }
                }
                if (BtmSDK.INSTANCE.useV2Api()) {
                    C0N2Y c0n2y = C0N2Y.LIZ;
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", strRelease), TuplesKt.to("bcm", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "live"))));
                    PageFinder pageFinderVia = PageFinder.via(itemView);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Context context2 = itemView.getContext();
                    c0n2y.getClass();
                    strLIZ2 = C0N2Y.LIZ(strLIZ2, mapMapOf, pageFinderVia, context2, false);
                } else {
                    ToolsKt.LJJ(NativeLiveCard.this, itemView, strRelease, new JSONObject().put("type", "live"));
                }
                NativeLiveCard nativeLiveCard4 = NativeLiveCard.this;
                IHybridLiveBoxView iHybridLiveBoxView = nativeLiveCard4.x2;
                if (iHybridLiveBoxView != null && nativeLiveCard4.f7178J) {
                    nativeLiveCard4.V2 = true;
                    iHybridLiveBoxView.enterDetail(MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", strLIZ2)));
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
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ3);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveCard$1", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveCard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ?? r5 = new View.OnLongClickListener() { // from class: X.0N2A
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, C0N2A.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(C0N2A c0n2a, View view2) {
                String simpleName;
                String itemId = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0n2a.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveCard$2", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveCard$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                NativeLiveCard nativeLiveCard = c0n2a.a;
                Object cachedApiResponse = nativeLiveCard.getCachedApiResponse("negfeedback", "neg_feedback_styles_new", null, null);
                Boolean boolLIZ = C0N2B.LIZIZ.LIZ();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolLIZ, bool) ? !(Intrinsics.areEqual(cachedApiResponse, "null") || !Intrinsics.areEqual("0", nativeLiveCard.Q) || !Intrinsics.areEqual("xtab_homepage", nativeLiveCard.v)) : !(cachedApiResponse == null || Intrinsics.areEqual(cachedApiResponse, "null"))) {
                    NativeLiveCard nativeLiveCard2 = c0n2a.a;
                    nativeLiveCard2.getClass();
                    Map<String, Object> mapLIZ = C591650N2i.LIZ(nativeLiveCard2);
                    mapLIZ.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("position", Integer.valueOf(nativeLiveCard2.getAdapterPosition()));
                    ECHybridListItemVO itemData = nativeLiveCard2.getItemData();
                    if (itemData != null) {
                        itemId = itemData.getItemId();
                    }
                    pairArr[1] = TuplesKt.to("cardId", itemId);
                    pairArr[2] = TuplesKt.to("cardType", ProfileManager.VERSION);
                    mapLIZ.putAll(MapsKt__MapsKt.mapOf(pairArr));
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.open_new_dislike", nativeLiveCard2.P2, mapLIZ, true, false));
                } else {
                    ECRoundedConstraintLayout eCRoundedConstraintLayoutD2 = c0n2a.a.D2();
                    if ((eCRoundedConstraintLayoutD2 instanceof ViewGroup) && eCRoundedConstraintLayoutD2 != null) {
                        NativeLiveCard nativeLiveCard3 = c0n2a.a;
                        FeedBackWidget feedBackWidget = nativeLiveCard3.T2;
                        String str4 = nativeLiveCard3.P2;
                        Lazy lazy = ToolsKt.LIZ;
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
                        layoutParams.leftToLeft = 0;
                        layoutParams.rightToRight = 0;
                        layoutParams.topToTop = 0;
                        layoutParams.bottomToBottom = 0;
                        feedBackWidget.LIZJ(str4, eCRoundedConstraintLayoutD2, layoutParams, nativeLiveCard3.H3);
                    }
                }
                if (bool != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.C3 = r5;
        N2().setHapticFeedbackEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(N2(), r5);
        x2().setHapticFeedbackEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(x2(), r5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(T2(), r5);
        D2().setBackgroundColor(-1);
        I2().setTextColor(-1);
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIL()) {
            K2().setImageResource(R.drawable.__res_0x7f085af4);
            I2().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FEFFFFFF"));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(L2(), new View.OnClickListener() { // from class: X.0N02
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, C0N02.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(C0N02 c0n02, View view2) {
                String simpleName;
                NativeLiveCard nativeLiveCard = c0n02.a;
                String str4 = nativeLiveCard.z;
                if (str4 != null && c591040Mzz != null) {
                    boolean z4 = !C591040Mzz.LIZ(str4);
                    C591040Mzz.LIZIZ(str4, z4);
                    nativeLiveCard.b3(z4);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0n02.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.l.NativeLiveCard$muteClickListener$1", "com_bytedance_android_shopping_mall_homepage_card_live_NativeLiveCard$muteClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (lifecycleOwner != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, aObjectS152S0100000_14);
        }
        ECRoundedConstraintLayout eCRoundedConstraintLayoutD2 = D2();
        ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 36);
        eCRoundedConstraintLayoutD2.getClass();
        eCRoundedConstraintLayoutD2.f = aLambdaS951S0100000_14;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(z2(), onClickListener);
    }
}
