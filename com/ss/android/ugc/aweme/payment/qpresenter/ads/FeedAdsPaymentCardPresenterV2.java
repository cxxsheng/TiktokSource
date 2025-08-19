package com.ss.android.ugc.aweme.payment.qpresenter.ads;

import X.C03O8;
import X.C1102804Cx;
import X.C1136680fZn;
import X.C1140280ffb;
import X.C1684710tpi;
import X.C1690100tyP;
import X.C1690790tzW;
import X.C1690800tzX;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1691630u0s;
import X.C1691750u14;
import X.C1692470u2E;
import X.C1692480u2F;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694440u5P;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C1699130uCy;
import X.C16EO;
import X.C1748690vUu;
import X.C1972707hK;
import X.C1CZ5;
import X.C2209308eO;
import X.C2226908hE;
import X.C2281008px;
import X.C859680XhD;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import X.InterfaceC1691740u13;
import X.InterpolatorC1218690hi4;
import Y.AObjectS170S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.exp.PlayletCoverSize43Experiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel;
import com.ss.android.ugc.aweme.payment.experiment.FeedFreeWatchBlockCardNewUIStyleExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.model.newopt.EntertainmentUICombineType;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentCardStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentBlockCardInfo;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesRankInfoStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS177S0101000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentCardPresenterV2 extends C1690100tyP implements InterfaceC1691740u13 {
    public final View E;
    public final View F;
    public View G;
    public SmartImageView H;
    public boolean H0;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f11532J;
    public DuxImageView K;
    public FrameLayout L;
    public DuxTextView M;
    public SmartImageView N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f11533O;
    public DuxTextSwitcher P;
    public PlayletGoldTaskViewModel P0;
    public ConstraintLayout Q;
    public DuxTextView R;
    public DuxTextView S;
    public DuxTextView T;
    public FrameLayout U;
    public DuxTextView V;
    public boolean V0;
    public int W;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11535Y;
    public boolean Z;

    /* renamed from: X, reason: collision with root package name */
    public volatile boolean f11534X = true;
    public final Lazy L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 611));
    public final AObjectS170S0100000_33 b1 = new AObjectS170S0100000_33(this, 318);
    public final AObjectS170S0100000_33 g1 = new AObjectS170S0100000_33(this, 319);
    public final C1691630u0s p1 = new C1CZ5() { // from class: X.0u0s
        @Override // X.C1CZ5
        public final void LJI(Long l) {
        }

        @Override // X.C1CZ5
        public final void LJIJI() {
        }

        @Override // X.C1CZ5
        public final void LJLJJI(C1670160tSF params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJFF(C1694220u53 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJII(C960790b06 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIIJ(C960800b07 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIILIIL(C1684710tpi params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJIILJJIL(C1695330u6q paymentData) {
            Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        }

        @Override // X.C1CZ5
        public final void LJJI(C1694220u53 params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJJJLZIJ(C964790b6Y params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.C1CZ5
        public final void LJJ(C1694230u54 params) {
            String aid;
            Aweme aweme;
            String aid2;
            Intrinsics.checkNotNullParameter(params, "params");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUnlockProgress: ");
            sb.append(params);
            sb.append(", currentAweme=");
            Aweme aweme2 = this.a.h;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb));
            if (params.LIZIZ.length() > 0 && (aweme = this.a.h) != null && (aid2 = aweme.getAid()) != null && StringsKt__StringsKt.contains$default((CharSequence) aid2, (CharSequence) params.LIZIZ, false, 2, (Object) null) && params.LIZ > 0) {
                List<InterfaceC1695490u76> list = C1695390u6w.LIZ;
                Aweme aweme3 = this.a.h;
                Intrinsics.checkNotNullExpressionValue(aweme3, "access$getMAweme$p$s-1368868896(...)");
                C1695390u6w.LJFF(aweme3, params.LIZ, params.LIZJ, params.LIZLLL, params.LJ);
                this.a.LJLIL(params.LIZ);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.D0 | FeedPlayContextObserver.N0;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 784));
    }

    public final C1691750u14 LJJLIIIJ() {
        return (C1691750u14) this.L0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            interfaceC1685090tqKLJJJZ.LJJII(this.p1);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 782));
    }

    public final CeWatchStatus LJJLIIIJJI() {
        PreviewConfig previewConfigLJIJI = C1693080u3D.LJIJI(this.h);
        if (previewConfigLJIJI != null && previewConfigLJIJI.isPreview) {
            if (this.Z) {
                return CeWatchStatus.TRY;
            }
            return CeWatchStatus.TRY_END;
        }
        return CeWatchStatus.NO_TRY;
    }

    public final void LJJLIIIJJIZ() {
        View view = this.E;
        if (view != null && this.G != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = this.G;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        super.LJJJIL();
        this.f11534X = true;
        this.f11535Y = false;
        this.Z = false;
        C1691750u14 c1691750u14LJJLIIIJ = LJJLIIIJ();
        if (c1691750u14LJJLIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIJ.a) != null) {
            mutableLiveData.postValue(AdsPaymentCardStatus.HIDE);
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            interfaceC1685090tqKLJJJZ.LIZLLL(this.p1);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 781));
    }

    public final List<EntertainmentButtonInfo> LJJL() {
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentUIConfig entertainmentUIConfig2;
        EntertainmentBlockCardInfo entertainmentBlockCardInfo;
        Aweme aweme = this.h;
        boolean z = false;
        if (aweme != null && C1693080u3D.LJFF(aweme)) {
            z = true;
        }
        if (z) {
            Aweme aweme2 = this.h;
            if (aweme2 == null || (entertainmentUIConfig2 = aweme2.entertainmentUiConfig) == null || (entertainmentBlockCardInfo = entertainmentUIConfig2.blockCardInfo) == null) {
                return null;
            }
            return entertainmentBlockCardInfo.flowBottomButtons;
        }
        Aweme aweme3 = this.h;
        if (aweme3 == null || (entertainmentUIConfig = aweme3.entertainmentUiConfig) == null) {
            return null;
        }
        return entertainmentUIConfig.blockCardButtons;
    }

    public final void LJJLJ() {
        View view = this.F;
        if (view != null) {
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
        View view2 = this.E;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
            view2.setAlpha(1.0f);
            view2.setVisibility(0);
        }
        View view3 = this.G;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
            view3.setAlpha(1.0f);
            view3.setVisibility(8);
        }
    }

    public final void LJLI() {
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14LJJLIIIJ = LJJLIIIJ();
        if (c1691750u14LJJLIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIJ.b) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.v.postDelayed(new Runnable() { // from class: X.0u0l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIL();
                }
            }, 1000L);
        } else {
            this.v.postDelayed(new Runnable() { // from class: X.0u0m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLI();
                }
            }, 1000L);
        }
    }

    public final void LJLIIIL() {
        QLiveData<Boolean> qLiveData;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C1691750u14 c1691750u14LJJLIIIJ = LJJLIIIJ();
        if (c1691750u14LJJLIIIJ != null && (mutableLiveData2 = c1691750u14LJJLIIIJ.b) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            return;
        }
        LJJLIIIIJ();
        C1691750u14 c1691750u14LJJLIIIJ2 = LJJLIIIJ();
        if (c1691750u14LJJLIIIJ2 != null && (mutableLiveData = c1691750u14LJJLIIIJ2.a) != null) {
            mutableLiveData.postValue(AdsPaymentCardStatus.SHOW);
        }
        FeedItemFragmentVM feedItemFragmentVMLJJJJI = LJJJJI();
        if (feedItemFragmentVMLJJJJI != null && (qLiveData = feedItemFragmentVMLJJJJI.W6) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    public final void LJJLIL() {
        MutableLiveData<Boolean> mutableLiveData;
        int i = this.W - 1000;
        this.W = i;
        boolean zAreEqual = false;
        if (i <= 0) {
            this.H0 = true;
            this.f11534X = false;
            LJJLIIIJLLLLLLLZ();
            LJLIIIL();
            return;
        }
        C1691750u14 c1691750u14LJJLIIIJ = LJJLIIIJ();
        if (c1691750u14LJJLIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIJ.b) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE);
        }
        if (zAreEqual) {
            this.v.postDelayed(new Runnable() { // from class: X.0u0n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIL();
                }
            }, 1000L);
        } else {
            this.v.postDelayed(new Runnable() { // from class: X.0u0o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLI();
                }
            }, 1000L);
        }
    }

    public final boolean LJLILLLLZI() {
        if (!C1693080u3D.LJIILL(this.h) && !C1693080u3D.LJIILJJIL(this.h)) {
            List<EntertainmentButtonInfo> listLJJL = LJJL();
            if (listLJJL != null) {
                Iterator<T> it = listLJJL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((EntertainmentButtonInfo) next).type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                        if (next == null) {
                            break;
                        }
                    }
                }
            } else if (!IAAWithStandByPaidWayExperiment.LIZ() || !C1692470u2E.LIZJ(this.h)) {
                return false;
            }
        }
        return true;
    }

    public final int[] LJJLIIIJILLIZJL() {
        Aweme aweme;
        float f = 48;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Aweme aweme2 = this.h;
        if ((aweme2 != null && C1693080u3D.LJIIJ(aweme2)) || ((aweme = this.h) != null && C1693080u3D.LJIIZILJ(aweme) && PlayletCoverSize43Experiment.LIZ() && !C1693080u3D.LJIILJJIL(this.h) && !LJJLIIIJLJLI(this.h))) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (LJJLIIIJLJLI(this.h)) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return new int[]{iRoundToInt, iRoundToInt2};
    }

    public final void LJJLIIIJLLLLLLLZ() {
        FeedParam feedParamLJJ;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        List<EntertainmentButtonInfo> listLJJL;
        EntertainmentButtonInfo entertainmentButtonInfo;
        List<EntertainmentButtonInfo> listLJJL2;
        EntertainmentButtonInfo entertainmentButtonInfo2;
        boolean z;
        boolean z2 = true;
        if (LJLILLLLZI()) {
            List<EntertainmentButtonInfo> listLJJL3 = LJJL();
            if (listLJJL3 != null && listLJJL3.size() > 0 && (listLJJL2 = LJJL()) != null && (entertainmentButtonInfo2 = listLJJL2.get(0)) != null) {
                List<EntertainmentButtonInfo> listLJJL4 = LJJL();
                if (listLJJL4 != null && listLJJL4.size() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                LJJLIIJ(entertainmentButtonInfo2, z);
            }
            List<EntertainmentButtonInfo> listLJJL5 = LJJL();
            if (listLJJL5 != null && listLJJL5.size() > 1 && (listLJJL = LJJL()) != null && (entertainmentButtonInfo = listLJJL.get(1)) != null) {
                LJJLIIJ(entertainmentButtonInfo, true);
                return;
            }
            return;
        }
        Aweme aweme = this.h;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        CeButtonStatus ceButtonStatus = CeButtonStatus.EMPHASIZE;
        CeWatchStatus ceWatchStatusLJJLIIIJJI = LJJLIIIJJI();
        Aweme aweme2 = this.h;
        if (aweme2 == null || (entertainmentUIConfig = aweme2.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null || list.size() != 2) {
            z2 = false;
        }
        C1697090u9g.LJIILJJIL(this.i, "ce_iaacontent_button_show", C1691380u0T.LIZLLL(aweme, feedParamLJJ, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI, CePaidEntrance.BLOCK_BUTTON, z2), "FeedAdsPaymentCardPresenterV2", null, 32).LIZIZ(), this.h, null);
    }

    public final void LJJZZI() {
        Aweme aweme;
        String desc;
        SeriesStructV2 seriesStructV2;
        DuxTextView duxTextView;
        String string;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct;
        if (LJJLIIIJLJLI(this.h)) {
            Aweme aweme2 = this.h;
            Object objCreateFailure = null;
            if ((aweme2 == null || (desc = aweme2.getDesc()) == null || desc.length() <= 0) && ((aweme = this.h) == null || (seriesStructV2 = aweme.seriesInfo) == null || (desc = seriesStructV2.desc) == null || desc.length() <= 0)) {
                desc = "";
            }
            if (desc.length() > 0) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    StringBuilder sb = StringBuilderCache.get();
                    Resources resources = getQContext().context().getResources();
                    Object[] objArr = new Object[1];
                    Aweme aweme3 = this.h;
                    if (aweme3 == null || (seriesStructV22 = aweme3.seriesInfo) == null || (seriesStatsStruct = seriesStructV22.stats) == null || (string = Long.valueOf(seriesStatsStruct.currentEpisode).toString()) == null) {
                        string = "0";
                    }
                    objArr[0] = string;
                    sb.append(resources.getString(R.string.__res_0x7f111bac, objArr));
                    sb.append(" | ");
                    String strRelease = StringBuilderCache.release(sb);
                    spannableStringBuilder.append((CharSequence) strRelease);
                    spannableStringBuilder.append((CharSequence) desc);
                    spannableStringBuilder.setSpan(new C2209308eO(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")), strRelease.length() - 2, strRelease.length() - 1, 34);
                    DuxTextView duxTextView2 = this.S;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(spannableStringBuilder);
                    }
                    DuxTextView duxTextView3 = this.S;
                    if (duxTextView3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.qp.ads8.fee365", "setPlayletEpisodeDesc", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && (duxTextView = this.S) != null) {
                    ViewExtensionsKt.makeGone(duxTextView);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            }
            DuxTextView duxTextView4 = this.S;
            if (duxTextView4 != null) {
                ViewExtensionsKt.makeGone(duxTextView4);
                return;
            }
            return;
        }
        DuxTextView duxTextView5 = this.S;
        if (duxTextView5 != null) {
            ViewExtensionsKt.makeGone(duxTextView5);
        }
    }

    public final void LJJLI() {
        Float fValueOf;
        if (this.F != null && this.E != null && this.G != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doHideAnimation-> leftRootView.translationY=");
            sb.append(this.E.getTranslationY());
            sb.append(", rootView.translationY=");
            View view = this.G;
            if (view != null) {
                fValueOf = Float.valueOf(view.getTranslationY());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", paymentTagView.translationY=");
            sb.append(this.F.getTranslationY());
            ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb));
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            View view2 = this.F;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", C1102804Cx.LIZIZ(getView().getContext(), 20), 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            View view3 = this.F;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
            View view4 = this.E;
            Intrinsics.checkNotNull(view4);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view4, "translationY", C1102804Cx.LIZIZ(getView().getContext(), 20), 0.0f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
            View view5 = this.E;
            Intrinsics.checkNotNull(view5);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view5, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
            View view6 = this.G;
            Intrinsics.checkNotNull(view6);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view6, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 30));
            objectAnimatorOfFloat5.setDuration(300L);
            objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
            View view7 = this.G;
            Intrinsics.checkNotNull(view7);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view7, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat6.setDuration(300L);
            objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
            final AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0tyL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    final FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = this.a;
                    new AnimatorListenerAdapter() { // from class: X.0tyK
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Float fValueOf2;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("doHideAnimation onAnimationEnd1-> leftRootView.translationY=");
                            sb2.append(feedAdsPaymentCardPresenterV2.E.getTranslationY());
                            sb2.append(", rootView.translationY=");
                            View view8 = feedAdsPaymentCardPresenterV2.G;
                            Float fValueOf3 = null;
                            if (view8 != null) {
                                fValueOf2 = Float.valueOf(view8.getTranslationY());
                            } else {
                                fValueOf2 = null;
                            }
                            sb2.append(fValueOf2);
                            sb2.append(", paymentTagView.translationY=");
                            sb2.append(feedAdsPaymentCardPresenterV2.F.getTranslationY());
                            ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb2));
                            feedAdsPaymentCardPresenterV2.LJJLJ();
                            feedAdsPaymentCardPresenterV2.LJJLIIIJJIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("doHideAnimation onAnimationEnd2-> leftRootView.translationY=");
                            sb3.append(feedAdsPaymentCardPresenterV2.E.getTranslationY());
                            sb3.append(", rootView.translationY=");
                            View view9 = feedAdsPaymentCardPresenterV2.G;
                            if (view9 != null) {
                                fValueOf3 = Float.valueOf(view9.getTranslationY());
                            }
                            sb3.append(fValueOf3);
                            sb3.append(", paymentTagView.translationY=");
                            sb3.append(feedAdsPaymentCardPresenterV2.F.getTranslationY());
                            ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb3));
                        }
                    };
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0tyM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view8 = this.a.G;
                    if (view8 != null) {
                        ViewExtensionsKt.makeGone(view8);
                    }
                    ViewExtensionsKt.LJIIIIZZ(this.a.E);
                    this.a.E.setTranslationY(C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                    ViewExtensionsKt.LJIIIIZZ(this.a.F);
                    this.a.F.setTranslationY(-C1102804Cx.LIZIZ(r0.getView().getContext(), 20));
                    animatorSet.start();
                }
            });
            animatorSet2.start();
        }
    }

    public final void LJJLIIIIJ() {
        AdsPaymentCardStatus value;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        if (this.F != null && this.E != null && this.G != null) {
            C1691750u14 c1691750u14LJJLIIIJ = LJJLIIIJ();
            if (c1691750u14LJJLIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIJ.a) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (value == AdsPaymentCardStatus.SHOW) {
                return;
            }
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            View view = this.F;
            Intrinsics.checkNotNull(view);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tyN
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewExtensionsKt.makeGone(this.a.E);
                    View view2 = this.a.G;
                    if (view2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view2);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    ViewExtensionsKt.LJIIIIZZ(this.a.E);
                    ViewExtensionsKt.LJIIIIZZ(this.a.F);
                }
            });
            View view2 = this.F;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
            View view3 = this.E;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "translationY", 0.0f, C1102804Cx.LIZIZ(getView().getContext(), 20));
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
            View view4 = this.E;
            Intrinsics.checkNotNull(view4);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
            View view5 = this.G;
            Intrinsics.checkNotNull(view5);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view5, "translationY", C1102804Cx.LIZIZ(getView().getContext(), 30), 0.0f);
            objectAnimatorOfFloat5.setDuration(300L);
            objectAnimatorOfFloat5.setStartDelay(300L);
            objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
            View view6 = this.G;
            Intrinsics.checkNotNull(view6);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat6.setDuration(300L);
            objectAnimatorOfFloat6.setStartDelay(300L);
            objectAnimatorOfFloat6.setInterpolator(interpolatorC1218690hi4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tyJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Float fValueOf;
                    Aweme aweme;
                    EntertainmentProductStruct entertainmentProductStruct;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doShowAnimation onAnimationEnd1-> leftRootView.translationY=");
                    sb.append(this.a.E.getTranslationY());
                    sb.append(", rootView.translationY=");
                    View view7 = this.a.G;
                    Float fValueOf2 = null;
                    if (view7 != null) {
                        fValueOf = Float.valueOf(view7.getTranslationY());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append(", paymentTagView.translationY=");
                    sb.append(this.a.F.getTranslationY());
                    ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb));
                    this.a.LJJLJ();
                    ALog.i("FeedAdsPaymentCardPresenterV2", "###show动画结束###，展示付费卡片");
                    FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = this.a;
                    if (feedAdsPaymentCardPresenterV2.E != null && feedAdsPaymentCardPresenterV2.G != null && !feedAdsPaymentCardPresenterV2.f11535Y) {
                        ALog.i("FeedAdsPaymentCardPresenterV2", "###showPaymentCard### 展示付费卡片");
                        View view8 = feedAdsPaymentCardPresenterV2.E;
                        if (view8 != null) {
                            ViewExtensionsKt.makeGone(view8);
                        }
                        View view9 = feedAdsPaymentCardPresenterV2.G;
                        if (view9 != null) {
                            ViewExtensionsKt.LJIIIIZZ(view9);
                        }
                        if (!C1693080u3D.LJIILJJIL(feedAdsPaymentCardPresenterV2.h) && (aweme = feedAdsPaymentCardPresenterV2.h) != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null) {
                            feedAdsPaymentCardPresenterV2.LJJZZIII(entertainmentProductStruct.subTitle);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doShowAnimation onAnimationEnd2-> leftRootView.translationY=");
                    sb2.append(this.a.E.getTranslationY());
                    sb2.append(", rootView.translationY=");
                    View view10 = this.a.G;
                    if (view10 != null) {
                        fValueOf2 = Float.valueOf(view10.getTranslationY());
                    }
                    sb2.append(fValueOf2);
                    sb2.append(", paymentTagView.translationY=");
                    sb2.append(this.a.F.getTranslationY());
                    ALog.i("FeedAdsPaymentCardPresenterV2", StringBuilderCache.release(sb2));
                }
            });
            animatorSet.start();
        }
    }

    public final void LJJLJLI() {
        List<SeriesContentStruct> list;
        int iRoundToInt;
        SeriesStructV2 seriesStructV2;
        List<SeriesContentStruct> list2;
        SeriesStructV2 seriesStructV22;
        if (LJJLIIIJLJLI(this.h)) {
            Aweme aweme = this.h;
            ArrayList arrayList = null;
            if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null) {
                list = seriesStructV22.seriesContentTypes;
            } else {
                list = null;
            }
            if (C1748690vUu.LIZIZ(list)) {
                Aweme aweme2 = this.h;
                if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null && (list2 = seriesStructV2.seriesContentTypes) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        if (C1748690vUu.LIZ(((SeriesContentStruct) obj).name)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        } else {
                            if (i < 2) {
                            }
                            i = i2;
                        }
                        arrayList.add(next);
                        i = i2;
                    }
                }
                if (C1748690vUu.LIZIZ(arrayList)) {
                    LinearLayout linearLayout = this.f11533O;
                    if (linearLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                    }
                    LinearLayout linearLayout2 = this.f11533O;
                    if (linearLayout2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(linearLayout2);
                    }
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        int i3 = 0;
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SeriesContentStruct seriesContentStruct = (SeriesContentStruct) next2;
                            if (i3 == 0) {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            } else {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            DuxTextView duxTextView = new DuxTextView(getQContext().context(), null, 0);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            layoutParams.setMarginStart(iRoundToInt);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                            float f = 4;
                            float f2 = 0;
                            duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            duxTextView.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f081539));
                            duxTextView.setGravity(17);
                            duxTextView.setText(seriesContentStruct.name);
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                            duxTextView.setTextSize(1, 12.0f);
                            LinearLayout linearLayout3 = this.f11533O;
                            if (linearLayout3 != null) {
                                linearLayout3.addView(duxTextView);
                            }
                            i3 = i4;
                        }
                        return;
                    }
                    return;
                }
                LinearLayout linearLayout4 = this.f11533O;
                if (linearLayout4 != null) {
                    ViewExtensionsKt.makeGone(linearLayout4);
                    return;
                }
                return;
            }
        }
        LinearLayout linearLayout5 = this.f11533O;
        if (linearLayout5 != null) {
            ViewExtensionsKt.makeGone(linearLayout5);
        }
    }

    public final void LJLIL(int i) {
        AdChargeConfig adChargeConfig;
        Aweme aweme = this.h;
        if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null && adChargeConfig.strategyType == 3 && !LJLILLLLZI()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS177S0101000_33(i, this, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        PlayletGoldTaskViewModel playletGoldTaskViewModel = this.P0;
        if (playletGoldTaskViewModel != null) {
            playletGoldTaskViewModel.bl1(getQContext().context());
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        MutableLiveData<C1140280ffb> mutableLiveData;
        super.LJJIJLIJ(fragment);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (fragmentActivityActivity != null) {
            this.P0 = (PlayletGoldTaskViewModel) ViewModelProviders.of(fragmentActivityActivity).get(PlayletGoldTaskViewModel.class);
        }
        PlayletGoldTaskViewModel playletGoldTaskViewModel = this.P0;
        if (playletGoldTaskViewModel != null && (mutableLiveData = playletGoldTaskViewModel.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C2281008px(new ALambdaS917S0100000_33(this, 517)));
        }
    }

    public final boolean LJJLIIIJLJLI(Aweme aweme) {
        List<EntertainmentButtonInfo> listLJJL;
        if (aweme != null && C1693080u3D.LJIIZILJ(aweme) && (listLJJL = LJJL()) != null) {
            for (Object obj : listLJJL) {
                if (((EntertainmentButtonInfo) obj).type == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
                    if (obj != null && ((Boolean) FeedFreeWatchBlockCardNewUIStyleExperiment.LIZ.getValue()).booleanValue()) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void LJJLL(UrlModel urlModel) {
        ViewGroup.LayoutParams layoutParams;
        if (!LJJLIIIJLJLI(this.h)) {
            SmartImageView smartImageView = this.H;
            if (smartImageView != null) {
                Lazy lazy = TransitionAnimationHelper.LIZ;
                TransitionAnimationHelper.LJIIIIZZ(6.0f, smartImageView, false);
            }
        } else {
            SmartImageView smartImageView2 = this.H;
            if (smartImageView2 != null) {
                Lazy lazy2 = TransitionAnimationHelper.LIZ;
                TransitionAnimationHelper.LJIIIIZZ(4.0f, smartImageView2, false);
            }
        }
        int[] iArrLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        int i = iArrLJJLIIIJILLIZJL[0];
        int i2 = iArrLJJLIIIJILLIZJL[1];
        SmartImageView smartImageView3 = this.H;
        if (smartImageView3 != null && (layoutParams = smartImageView3.getLayoutParams()) != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
        }
        if (urlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlModel.getUri(), urlModel.getUrlList()));
            lightenImageRequestBuilderLoad.into(this.H);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081543);
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081543;
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0u0i
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    SmartImageView smartImageView4 = this.LIZIZ.H;
                    if (smartImageView4 != null) {
                        ViewExtensionsKt.LJIIIIZZ(smartImageView4);
                    }
                }
            });
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f081543);
        lightenImageRequestBuilderLoad2.into(this.H);
        lightenImageRequestBuilderLoad2.display();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[PHI: r5
      0x0035: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String) binds: [B:14:0x0027, B:20:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d A[Catch: Exception -> 0x00b7, TryCatch #0 {Exception -> 0x00b7, blocks: (B:19:0x0031, B:22:0x0037, B:24:0x003d, B:25:0x0044), top: B:47:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[Catch: Exception -> 0x00b7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b7, blocks: (B:19:0x0031, B:22:0x0037, B:24:0x003d, B:25:0x0044), top: B:47:0x0031 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b8 -> B:45:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(com.ss.ugc.aweme.EntertainmentButtonInfo r9) {
        /*
            r8 = this;
            r3 = 0
            if (r9 == 0) goto L2f
            java.lang.String r0 = r9.richText
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r5 = "看广告解锁本集"
            if (r0 != 0) goto L8c
            java.lang.String r1 = r8.i
            java.lang.String r0 = "playlet"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L8c
            boolean r0 = X.C1690090tyO.LIZ
            if (r0 != 0) goto L8c
            com.bytedance.dux.text.DuxTextView r6 = r8.T
            if (r6 == 0) goto Le0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            android.content.Context r7 = r0.context()
            if (r9 == 0) goto L35
            java.lang.String r0 = r9.text
            if (r0 == 0) goto L31
            r5 = r0
            goto L31
        L2f:
            r0 = r3
            goto L5
        L31:
            java.lang.String r2 = r9.richText     // Catch: java.lang.Exception -> Lb7
            if (r2 != 0) goto L37
        L35:
            java.lang.String r2 = ""
        L37:
            int r0 = r2.length()     // Catch: java.lang.Exception -> Lb7
            if (r0 != 0) goto L44
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder     // Catch: java.lang.Exception -> Lb7
            r4.<init>(r5)     // Catch: java.lang.Exception -> Lb7
            goto Ldd
        L44:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb7
            r1.append(r5)     // Catch: java.lang.Exception -> Lb7
            r0 = 95
            r1.append(r0)     // Catch: java.lang.Exception -> Lb7
            r1.append(r2)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb7
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder     // Catch: java.lang.Exception -> Lb7
            r4.<init>(r3)     // Catch: java.lang.Exception -> Lb7
            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = "#FFDB7F"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> Lb7
            r2.<init>(r0)     // Catch: java.lang.Exception -> Lb7
            int r0 = r5.length()     // Catch: java.lang.Exception -> Lb7
            int r1 = r0 + 1
            int r0 = r3.length()     // Catch: java.lang.Exception -> Lb7
            r3 = 18
            r4.setSpan(r2, r1, r0, r3)     // Catch: java.lang.Exception -> Lb7
            X.08g0 r2 = new X.08g0     // Catch: java.lang.Exception -> Lb7
            r0 = 2131236244(0x7f081594, float:1.8088705E38)
            r2.<init>(r7, r0)     // Catch: java.lang.Exception -> Lb7
            int r1 = r5.length()     // Catch: java.lang.Exception -> Lb7
            int r0 = r5.length()     // Catch: java.lang.Exception -> Lb7
            int r0 = r0 + 1
            r4.setSpan(r2, r1, r0, r3)     // Catch: java.lang.Exception -> Lb7
            goto Ldd
        L8c:
            boolean r0 = r8.V0
            if (r0 != 0) goto L9f
            com.bytedance.dux.text.DuxTextView r1 = r8.T
            if (r1 == 0) goto Le0
            if (r9 == 0) goto L9b
            java.lang.String r0 = r9.text
            if (r0 == 0) goto L9b
            r5 = r0
        L9b:
            r1.setText(r5)
            return
        L9f:
            com.bytedance.dux.text.DuxTextView r2 = r8.T
            if (r2 == 0) goto Le0
            com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel r1 = r8.P0
            if (r1 == 0) goto Lb3
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            android.content.Context r0 = r0.context()
            android.text.SpannableStringBuilder r3 = r1.Yk1(r0, r5)
        Lb3:
            r2.setText(r3)
            return
        Lb7:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pay.qp.ads8.fee365"
            java.lang.String r2 = "buincstr3btte"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "buildGoldGrowthCard error:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FeedAdsPaymentCardPresenterV2"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>(r5)
        Ldd:
            r6.setText(r4)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2.LJJZ(com.ss.ugc.aweme.EntertainmentButtonInfo):void");
    }

    public final void LJJZZIII(List<String> list) {
        int i;
        String str;
        String str2;
        SeriesStructV2 seriesStructV2;
        SeriesRankInfoStruct seriesRankInfoStruct;
        SeriesStructV2 seriesStructV22;
        SeriesRankInfoStruct seriesRankInfoStruct2;
        Aweme aweme = this.h;
        if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null && (seriesRankInfoStruct2 = seriesStructV22.seriesRankInfo) != null) {
            i = seriesRankInfoStruct2.rank;
        } else {
            i = -1;
        }
        if (LJJLIIIJLJLI(aweme) && i > 0) {
            Aweme aweme2 = this.h;
            if (aweme2 == null || (seriesStructV2 = aweme2.seriesInfo) == null || (seriesRankInfoStruct = seriesStructV2.seriesRankInfo) == null || (str2 = seriesRankInfoStruct.rankCardText) == null) {
                str2 = "短剧最热榜";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append((char) 31532);
            sb.append(i);
            sb.append((char) 21517);
            list = CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb));
            str = "#FFFACE15";
        } else {
            str = "#BFFFFFFF";
        }
        if (list != null) {
            if (list.isEmpty()) {
                return;
            }
            DuxTextSwitcher duxTextSwitcher = this.P;
            if (duxTextSwitcher != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextSwitcher);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            DuxTextSwitcher duxTextSwitcher2 = this.P;
            if (duxTextSwitcher2 != null) {
                duxTextSwitcher2.LIZ(C859680XhD.LIZ(str, arrayList));
            }
            DuxTextSwitcher duxTextSwitcher3 = this.P;
            if (duxTextSwitcher3 != null) {
                duxTextSwitcher3.e = 0;
                duxTextSwitcher3.f = 0;
                duxTextSwitcher3.LIZIZ();
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        DuxTextSwitcher duxTextSwitcher4 = this.P;
        if (duxTextSwitcher4 != null) {
            ViewExtensionsKt.makeGone(duxTextSwitcher4);
        }
    }

    @Override // X.InterfaceC1691740u13
    public final void LIZ(String buySchema) throws JSONException {
        String str;
        String previousPage;
        Boolean boolValueOf;
        String enterBarFrom;
        String strLJIIIIZZ;
        Long lValueOf;
        Long lValueOf2;
        boolean z;
        String playSlideMethod;
        String seriesId;
        String str2;
        MixStruct mixInfo;
        PreviewConfig previewConfigLIZIZ;
        PreviewConfig previewConfigLIZIZ2;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        Intrinsics.checkNotNullParameter(buySchema, "buySchema");
        if (IAAWithStandByPaidWayExperiment.LIZ() && !IAAWithStandByPaidWayExperiment.LIZIZ()) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            String str3 = this.i;
            Aweme aweme = this.h;
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(aweme, str3, false);
            if (mapLJII != null) {
                str = (String) mapLJII.get("from_group_id");
            } else {
                str = null;
            }
            TicketEntrance ticketEntrance = TicketEntrance.PAIDIAA_CONTENT_IAPCARD_CLICK;
            Lazy lazy = PaymentTeaPerformance.LIZ;
            String strLJI = PaymentTeaPerformance.LJI(ticketEntrance, this.h, this.g.LJJ(), "ent_bill", null);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", this.i);
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null && (feedParamLJJ3 = videoItemParams.LJJ()) != null) {
                previousPage = feedParamLJJ3.getPreviousPage();
            } else {
                previousPage = null;
            }
            if (previousPage == null) {
                previousPage = "";
            }
            pairArr[1] = TuplesKt.to("previous_page", previousPage);
            pairArr[2] = TuplesKt.to("ticket_entrance", ticketEntrance.getType());
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null) {
                boolValueOf = Boolean.valueOf(feedParamLJJ2.isFromBarFirstVideo());
            } else {
                boolValueOf = null;
            }
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                enterBarFrom = feedParamLJJ.getEnterBarFrom();
            } else {
                enterBarFrom = null;
            }
            Aweme aweme2 = this.h;
            if (aweme2 != null) {
                strLJIIIIZZ = C1695730u7U.LJIIIIZZ(aweme2);
            } else {
                strLJIIIIZZ = null;
            }
            Aweme aweme3 = this.h;
            if (aweme3 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme3)) != null) {
                lValueOf = Long.valueOf(previewConfigLIZIZ2.startTime);
            } else {
                lValueOf = null;
            }
            Aweme aweme4 = this.h;
            if (aweme4 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme4)) != null) {
                lValueOf2 = Long.valueOf(previewConfigLIZIZ.endTime);
            } else {
                lValueOf2 = null;
            }
            Aweme aweme5 = this.h;
            if (aweme5 != null && C1693080u3D.LJIIZILJ(aweme5)) {
                z = true;
            } else {
                z = false;
            }
            Aweme aweme6 = this.h;
            if (aweme6 != null) {
                playSlideMethod = aweme6.getPlaySlideMethod();
            } else {
                playSlideMethod = null;
            }
            JSONObject jSONObjectLJ = FeedPaymentTrackUtil.Companion.LJ(boolValueOf, enterBarFrom, str, strLJIIIIZZ, "click", lValueOf, lValueOf2, z, playSlideMethod, this.i);
            FeedPaymentTrackUtil.Companion.LJJIFFI(jSONObjectLJ, this.h);
            FeedParam feedParamLJJ4 = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ4, "getFeedParam(...)");
            HashMap mapLJJ = FeedPaymentTrackUtil.Companion.LJJ(null, feedParamLJJ4, true);
            if (mapLJJ != null) {
                for (Map.Entry entry : mapLJJ.entrySet()) {
                    jSONObjectLJ.put((String) entry.getKey(), entry.getValue());
                }
            }
            pairArr[3] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            FeedParam feedParamLJJ5 = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ5, "getFeedParam(...)");
            FeedPaymentTrackUtil.Companion.LJI(feedParamLJJ5, mapHashMapOf, this.h, true);
            mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LIZ(this.g.LJJ()));
            FeedParam feedParamLJJ6 = this.g.LJJ();
            Aweme aweme7 = this.h;
            if (aweme7 != null) {
                seriesId = aweme7.getSeriesId();
            } else {
                seriesId = null;
            }
            mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LIZJ(feedParamLJJ6, seriesId));
            FeedParam feedParamLJJ7 = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ7, "getFeedParam(...)");
            mapHashMapOf.putAll(FeedPaymentTrackUtil.Companion.LJIIJ(feedParamLJJ7));
            if (mapLJII != null) {
                mapHashMapOf.putAll(mapLJII);
            }
            Aweme aweme8 = this.h;
            if (aweme8 != null && (mixInfo = aweme8.getMixInfo()) != null) {
                JSONObject jSONObject = new JSONObject();
                String str4 = mixInfo.mixId;
                if (str4 == null) {
                    str4 = "";
                }
                jSONObject.put("compilation_id", str4);
                jSONObject.put("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo) ? 1 : 0);
                mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            FeedPaymentTrackUtil.Companion.LJIIIIZZ(this.h, mapHashMapOf);
            FeedPaymentTrackUtil.Companion.LJIIIZ(this.h, mapHashMapOf);
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            Aweme aweme9 = this.h;
            paymentStatusUtils.getClass();
            if (C1693090u3E.LJIIL(aweme9)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            mapHashMapOf.put("has_ad_lock", str2);
            Pair[] pairArr2 = new Pair[2];
            pairArr2[0] = TuplesKt.to("enter_from", this.i);
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.h));
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            pairArr2[1] = TuplesKt.to("logid", strLIZIZ);
            C1694440u5P.LIZJ(getQContext().activity(), buySchema, mapHashMapOf, MapsKt__MapsKt.hashMapOf(pairArr2), this.h, null, strLJI);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0u0s] */
    public FeedAdsPaymentCardPresenterV2(View view, View view2) {
        this.E = view;
        this.F = view2;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        Aweme aweme = this.h;
        if (aweme != null && videoItemParams != null) {
            if ((C1692470u2E.LJ(aweme) || C1693080u3D.LJIILL(this.h) || C1693080u3D.LJIILJJIL(this.h)) && !C1693090u3E.LJFF(this.h) && !C1693090u3E.LJJ(this.h) && !C1693090u3E.LJIJJLI(this.h)) {
                this.f11534X = true;
                this.f11535Y = false;
                this.Z = false;
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 783));
            }
        }
    }

    public final void LJL(UrlModel urlModel, String str) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = this.L;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.height = LJJLIIIJILLIZJL()[1];
        }
        DuxTextView duxTextView = this.M;
        if (duxTextView != null) {
            duxTextView.setText(str);
        }
        if (!LJJLIIIJLJLI(this.h)) {
            if (urlModel != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlModel.getUri(), urlModel.getUrlList()));
                lightenImageRequestBuilderLoad.into(this.N);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0u0h
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        SmartImageView smartImageView = this.LIZIZ.N;
                        if (smartImageView != null) {
                            ViewExtensionsKt.makeGone(smartImageView);
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        SmartImageView smartImageView = this.LIZIZ.N;
                        if (smartImageView != null) {
                            ViewExtensionsKt.LJIIIIZZ(smartImageView);
                        }
                    }
                });
                return;
            } else {
                SmartImageView smartImageView = this.N;
                if (smartImageView == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(smartImageView);
                return;
            }
        }
        SmartImageView smartImageView2 = this.N;
        if (smartImageView2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(smartImageView2);
    }

    public final void LJJLIIJ(EntertainmentButtonInfo entertainmentButtonInfo, boolean z) {
        CeButtonStatus ceButtonStatus;
        FeedParam feedParamLJJ;
        String eventType;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        FeedParam feedParamLJJ4;
        if (z) {
            ceButtonStatus = CeButtonStatus.EMPHASIZE;
        } else {
            ceButtonStatus = CeButtonStatus.TRANSPARENT;
        }
        int i = entertainmentButtonInfo.type;
        boolean z2 = true;
        Integer numValueOf = null;
        FeedParam feedParamLJJ5 = null;
        FeedParam feedParamLJJ6 = null;
        Aweme aweme = null;
        Integer numValueOf2 = null;
        if (i == 1) {
            Aweme aweme2 = this.h;
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null) {
                feedParamLJJ5 = videoItemParams.LJJ();
            }
            CeWatchStatus ceWatchStatusLJJLIIIJJI = LJJLIIIJJI();
            List<EntertainmentButtonInfo> listLJJL = LJJL();
            if (listLJJL == null || listLJJL.size() != 2) {
                z2 = false;
            }
            C1697090u9g.LJIILJJIL(this.i, "ce_iaacontent_button_show", C1691380u0T.LIZLLL(aweme2, feedParamLJJ5, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI, CePaidEntrance.BLOCK_BUTTON, z2), "FeedAdsPaymentCardPresenterV2", null, 32).LIZIZ(), this.h, null);
            return;
        }
        if (i == 2) {
            Aweme aweme3 = this.h;
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null) {
                feedParamLJJ6 = videoItemParams2.LJJ();
            }
            CeWatchStatus ceWatchStatusLJJLIIIJJI2 = LJJLIIIJJI();
            List<EntertainmentButtonInfo> listLJJL2 = LJJL();
            if (listLJJL2 == null || listLJJL2.size() != 2) {
                z2 = false;
            }
            C1697090u9g.LJIILJJIL(this.i, "ce_vmembercontent_button_show", C1691380u0T.LJIIJ(aweme3, feedParamLJJ6, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI2, CePaidEntrance.BLOCK_BUTTON, z2), "FeedAdsPaymentCardPresenterV2", null, 32).LIZIZ(), this.h, null);
            return;
        }
        if (i == 4) {
            Aweme aweme4 = this.h;
            VideoItemParams videoItemParams3 = this.g;
            if (videoItemParams3 != null) {
                feedParamLJJ4 = videoItemParams3.LJJ();
            } else {
                feedParamLJJ4 = null;
            }
            CeWatchStatus ceWatchStatusLJJLIIIJJI3 = LJJLIIIJJI();
            List<EntertainmentButtonInfo> listLJJL3 = LJJL();
            if (listLJJL3 == null || listLJJL3.size() != 2) {
                z2 = false;
            }
            C03O8 c03o8LJIIIIZZ = C1691380u0T.LJIIIIZZ(aweme4, feedParamLJJ4, false, new C1691350u0Q(ceButtonStatus, ceWatchStatusLJJLIIIJJI3, CePaidEntrance.BLOCK_BUTTON, z2), "FeedAdsPaymentCardPresenterV2", null, 32);
            String str = this.i;
            Map<String, String> mapLIZIZ = c03o8LJIIIIZZ.LIZIZ();
            VideoItemParams videoItemParams4 = this.g;
            if (videoItemParams4 != null) {
                aweme = videoItemParams4.getAweme();
            }
            C1697090u9g.LJIILJJIL(str, "ce_playahead_button_show", mapLIZIZ, aweme, null);
            return;
        }
        if (i == CeButtonType.BUTTON_TYPE_AD_CHARGE_FREE_WATCH.getValue()) {
            Aweme aweme5 = this.h;
            VideoItemParams videoItemParams5 = this.g;
            if (videoItemParams5 != null) {
                feedParamLJJ3 = videoItemParams5.LJJ();
            } else {
                feedParamLJJ3 = null;
            }
            C03O8 c03o8LJFF = C1691380u0T.LJFF(aweme5, feedParamLJJ3, CePaidEntrance.FEED_FREEBTN, "FeedAdsPaymentCardPresenterV2");
            String str2 = this.i;
            Map<String, String> mapLIZIZ2 = c03o8LJFF.LIZIZ();
            Aweme aweme6 = this.h;
            Fragment fragment = getQContext().getUiManager().getFragment();
            if (fragment != null) {
                numValueOf2 = Integer.valueOf(fragment.hashCode());
            }
            C1690790tzW.LIZIZ(aweme6, str2, "ce_iaacontent_innerblock_show_once", String.valueOf(numValueOf2), mapLIZIZ2);
            return;
        }
        if (i != 3 || !IAAWithStandByPaidWayExperiment.LIZ() || entertainmentButtonInfo.combineType != EntertainmentUICombineType.STANDBY_MODE.getValue()) {
            return;
        }
        Aweme aweme7 = this.h;
        VideoItemParams videoItemParams6 = this.g;
        if (videoItemParams6 != null) {
            feedParamLJJ = videoItemParams6.LJJ();
        } else {
            feedParamLJJ = null;
        }
        C03O8 c03o8LJ = C1691380u0T.LJ(aweme7, feedParamLJJ, TicketEntrance.PAIDIAA_CONTENT_IAPCARD_CLICK, "FeedAdsPaymentCardPresenterV2");
        VideoItemParams videoItemParams7 = this.g;
        if (videoItemParams7 != null && (feedParamLJJ2 = videoItemParams7.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_iapcontent_button_show", c03o8LJ.LIZIZ(), this.h, null);
        String str3 = this.i;
        Map<String, String> mapLIZIZ3 = c03o8LJ.LIZIZ();
        Aweme aweme8 = this.h;
        Fragment fragment2 = getQContext().getUiManager().getFragment();
        if (fragment2 != null) {
            numValueOf = Integer.valueOf(fragment2.hashCode());
        }
        C1690790tzW.LIZIZ(aweme8, str3, "ce_iapcontent_button_show", String.valueOf(numValueOf), mapLIZIZ3);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.Z = true;
        if ((LJJJJL() || LJJJJLI()) && z) {
            EventBusWrapper.post(new C1136680fZn(true));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.Z = false;
        if (z && this.f11534X) {
            if (!C1692470u2E.LJI(this.h) && !C1690800tzX.LIZJ(this.h) && !C1692480u2F.LIZIZ(this.h)) {
                ALog.i("FeedAdsPaymentCardPresenterV2", "###第一次试看结束###，展示付费卡片");
                this.v.post(new Runnable() { // from class: X.0u0j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = this.a;
                        feedAdsPaymentCardPresenterV2.H0 = true;
                        feedAdsPaymentCardPresenterV2.f11534X = false;
                        this.a.LJJLIIIJLLLLLLLZ();
                        this.a.LJLIIIL();
                    }
                });
            } else {
                return;
            }
        }
        if (LJJJJL() || LJJJJLI()) {
            EventBusWrapper.post(new C1136680fZn(false));
        }
    }
}
