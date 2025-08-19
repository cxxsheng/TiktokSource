package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.C1655770t52;
import X.C1670160tSF;
import X.C1684710tpi;
import X.C1690800tzX;
import X.C1691750u14;
import X.C1692570u2O;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C960800b07;
import X.InterfaceC1659530tB6;
import X.InterpolatorC1218690hi4;
import Y.AObjectS170S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.model.LynxViewBuilderParamsKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.exp.PlayletBtnEnableExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.experiment.EntBillContainerOpt;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentBlockCardSettings;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.payment.qmodule.FeedBlurCoverModule;
import com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentAnnieXCardRootModule;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentCardStatus;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoCoverStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPaymentAnnieXCardPresenter extends C1692570u2O implements IAnnieXLifeCycle, JsEventSubscriber {
    public final View E;
    public final View F;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 818));
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 256));
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public View f11543J;
    public Uri K;
    public AnnieXLynxView L;
    public AnnieXLynxModel M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public AnimatorSet f11544O;
    public int P;
    public final CoroutineScope Q;
    public final CoroutineScope R;
    public final Lazy S;
    public View T;
    public TextView U;
    public String V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11545X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11546Y;
    public final BarrageCleanModeManager Z;

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 817));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 813));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        ToolsExtKt.runInUIThread(new ALambdaS864S0100000_33(this, 814));
    }

    public final C1691750u14 LJJLIIIIJ() {
        return (C1691750u14) this.H.getValue();
    }

    public final String LJJLIIIJJIZ() {
        return (String) this.S.getValue();
    }

    @Override // X.C1692570u2O, com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final boolean LJJJJIZL() {
        if (!LJJLIIIJ() && !LJJLIIIJJI() && !LJJLIIIJILLIZJL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJ() {
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(this.h) && !paymentStatusUtils.hasAwemePaid(this.h)) {
            return true;
        }
        return false;
    }

    public final boolean LJJLIIIJILLIZJL() {
        Aweme aweme;
        Aweme aweme2 = this.h;
        if (aweme2 != null && C1693080u3D.LJIILIIL(aweme2) && ((aweme = this.h) == null || !C1693090u3E.LJIJI(aweme))) {
            return true;
        }
        return false;
    }

    public final boolean LJJLIIIJJI() {
        if (C1693080u3D.LJIILL(this.h) && C1690800tzX.LIZIZ(this.h)) {
            return true;
        }
        return false;
    }

    public final boolean LJJLJ() {
        Aweme aweme;
        if (!LynxViewPreloadExperiment.LIZ() || (aweme = this.h) == null || !aweme.isSeriesAweme() || !Intrinsics.areEqual(this.V, "iap_ent_bill")) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJLJLI() {
        Aweme aweme = this.h;
        if (aweme == null || !aweme.isSeriesAweme()) {
            return false;
        }
        if ((PlayletPaymentEntBillCardExperiment.LIZIZ() && ArraysKt___ArraysKt.contains(FeedPaymentAnnieXCardRootModule.c, this.i)) || (PlayletPaymentEntBillCardExperiment.LIZJ() && !ArraysKt___ArraysKt.contains(FeedPaymentAnnieXCardRootModule.c, this.i))) {
            return true;
        }
        return false;
    }

    public final void LJJLJLI() {
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        int i = this.P - 1000;
        this.P = i;
        if (i <= 0) {
            LJLIL();
            return;
        }
        C1691750u14 c1691750u14LJJLIIIIJ = LJJLIIIIJ();
        if (c1691750u14LJJLIIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIIJ.b) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.v.postDelayed(new Runnable() { // from class: X.0u5w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLJLI();
                }
            }, 1000L);
        } else {
            this.v.postDelayed(new Runnable() { // from class: X.0u5x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLI();
                }
            }, 1000L);
        }
    }

    public final boolean LJJZZIII() {
        long j;
        if (((Boolean) EntBillContainerOpt.LIZIZ.getValue()).booleanValue()) {
            EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.G.getValue();
            if (entBillPreloadViewModel != null) {
                j = entBillPreloadViewModel.a;
            } else {
                j = -1;
            }
            if (EntBillContainerOpt.LIZ(j)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJLI() {
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        C1691750u14 c1691750u14LJJLIIIIJ = LJJLIIIIJ();
        if (c1691750u14LJJLIIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIIJ.b) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.v.postDelayed(new Runnable() { // from class: X.0u5u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLJLI();
                }
            }, 1000L);
        } else {
            this.v.postDelayed(new Runnable() { // from class: X.0u5v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJLI();
                }
            }, 1000L);
        }
    }

    public final void LJLIL() {
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C1691750u14 c1691750u14LJJLIIIIJ = LJJLIIIIJ();
        if (c1691750u14LJJLIIIIJ != null && (mutableLiveData2 = c1691750u14LJJLIIIIJ.b) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            return;
        }
        LJJLI(false);
        C1691750u14 c1691750u14LJJLIIIIJ2 = LJJLIIIIJ();
        if (c1691750u14LJJLIIIIJ2 != null && (mutableLiveData = c1691750u14LJJLIIIIJ2.a) != null) {
            mutableLiveData.postValue(AdsPaymentCardStatus.SHOW);
        }
    }

    public final void LJJZ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LynxViewBuilderParams uri = LynxViewBuilderParamsKt.parseUri(new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), this.K);
        if (LJJZZIII()) {
            str = "liveSaaS";
        } else {
            str = "webcast";
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder(str, linkedHashMap, uri, false);
        Uri uri2 = this.K;
        String eventType = this.g.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        this.M = annieXLynxModelBuilder.build(uri2, true, null, null, eventType);
    }

    public final void LJJLIIJ() {
        boolean z;
        EntBillPreloadViewModel entBillPreloadViewModel;
        if (this.V.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALog.e(LJJLIIIJJIZ(), "initAnnieView currentCardType empty return");
            Lazy lazy = PaymentTeaPerformance.LIZ;
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            FeedParam feedParamLJJ = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
            PaymentTeaPerformance.LIZJ(mAweme, feedParamLJJ, "empty_card_type", "");
            return;
        }
        if (this.M == null) {
            ALog.e(LJJLIIIJJIZ(), "initAnnieView model null!!");
            Lazy lazy2 = PaymentTeaPerformance.LIZ;
            Aweme mAweme2 = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
            FeedParam feedParamLJJ2 = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ2, "getFeedParam(...)");
            PaymentTeaPerformance.LIZJ(mAweme2, feedParamLJJ2, "null_model", "");
        }
        if (this.L != null && this.W && (entBillPreloadViewModel = (EntBillPreloadViewModel) this.G.getValue()) != null && entBillPreloadViewModel.al1(this.h)) {
            ALog.w(LJJLIIIJJIZ(), "initAnnieView already has success updateData return");
            return;
        }
        AnnieXLynxModel annieXLynxModel = this.M;
        if (annieXLynxModel != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, annieXLynxModel, 77));
        }
    }

    public final void LJJLIL() {
        EntBillPreloadViewModel entBillPreloadViewModel;
        boolean z = false;
        if (this.L != null && this.W && (entBillPreloadViewModel = (EntBillPreloadViewModel) this.G.getValue()) != null && entBillPreloadViewModel.al1(this.h)) {
            ALog.w(LJJLIIIJJIZ(), "initAnnieViewOpt already has success updateData return");
            return;
        }
        if (this.V.length() == 0) {
            z = true;
        }
        if (z) {
            ALog.e(LJJLIIIJJIZ(), "initAnnieViewOpt currentCardType empty return");
            Lazy lazy = PaymentTeaPerformance.LIZ;
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            FeedParam feedParamLJJ = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
            PaymentTeaPerformance.LIZJ(mAweme, feedParamLJJ, "empty_card_type", "");
            return;
        }
        if (this.M == null) {
            ALog.e(LJJLIIIJJIZ(), "initAnnieView model null!!");
            Lazy lazy2 = PaymentTeaPerformance.LIZ;
            Aweme mAweme2 = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
            FeedParam feedParamLJJ2 = this.g.LJJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJJ2, "getFeedParam(...)");
            PaymentTeaPerformance.LIZJ(mAweme2, feedParamLJJ2, "null_model", "");
        }
        AnnieXLynxModel annieXLynxModel = this.M;
        if (annieXLynxModel != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, annieXLynxModel, 78));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        ALog.i(LJJLIIIJJIZ(), "onFirstScreen");
        LJLILLLLZI(annieXLynxView, "onFirstScreen");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        C1691750u14 c1691750u14LJJLIIIIJ;
        MutableLiveData<Boolean> mutableLiveData;
        super.LJJIJLIJ(fragment);
        if (Intrinsics.areEqual(this.V, "vip_ent_bill") && (c1691750u14LJJLIIIIJ = LJJLIIIIJ()) != null && (mutableLiveData = c1691750u14LJJLIIIIJ.b) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.f11546Y);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1CZ5
    public final void LJIIJ(C960800b07 params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIJ(params);
        AnnieXLynxView annieXLynxView = this.L;
        if (annieXLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 1);
            jSONObject.put("a_id", this.h.getAid());
            jSONObject.put("remain_duration", params.LIZ);
            annieXLynxView.sendEvent("onFeedPreviewStatusChange", jSONObject, true);
        }
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreviewStart-> sendEvent EVENT_FEED_PREVIEW_STATUS_CHANGE in Previewing, remainTime = ");
        sb.append(params.LIZ);
        ALog.d(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
    }

    public final void LJLIIIL(boolean z) {
        int iIntValue;
        MutableLiveData<AdsPaymentCardStatus> mutableLiveData;
        String str = this.V;
        int iHashCode = str.hashCode();
        if (iHashCode != -97882910) {
            if (iHashCode != 89483453) {
                if (iHashCode != 2088131437 || !str.equals("lvideo_vip_ent_bill")) {
                    return;
                }
            } else {
                if (!str.equals("vip_ent_bill")) {
                    return;
                }
                if (z) {
                    Integer numValueOf = Integer.valueOf(FeedAdsPaymentBlockCardSettings.LIZ());
                    if (numValueOf.intValue() >= 0) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    long j = iIntValue * 1000;
                    if (j == 0) {
                        LJJLI(false);
                        C1691750u14 c1691750u14LJJLIIIIJ = LJJLIIIIJ();
                        if (c1691750u14LJJLIIIIJ != null && (mutableLiveData = c1691750u14LJJLIIIIJ.a) != null) {
                            mutableLiveData.postValue(AdsPaymentCardStatus.SHOW);
                            return;
                        }
                        return;
                    }
                    this.P = (int) j;
                    this.v.postDelayed(new Runnable() { // from class: X.0u5y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJJLJLI();
                        }
                    }, 1000L);
                    return;
                }
                LJLIL();
                return;
            }
        } else if (!str.equals("iap_ent_bill")) {
            return;
        }
        LJJLI(true);
    }

    @Override // X.C1692570u2O, X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ) {
            Aweme aweme = this.h;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!TextUtils.isEmpty(aid)) {
                String str = params.LIZIZ;
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                if (TextUtils.equals(str, aid2)) {
                    getQContext().getUiManager().setVisibility(FeedPaymentAnnieXCardRootModule.class, 8);
                    getQContext().getUiManager().setVisibility(FeedBlurCoverModule.class, 8);
                    LJL(false, "onRefreshDataSuccess");
                }
            }
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
        Map<String, Object> map;
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive jsEvent:");
        sb.append(jsEvent.getEventName());
        sb.append(", ");
        XReadableMap params = jsEvent.getParams();
        String string2 = null;
        if (params != null) {
            map = params.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        sb.append(", currentClientSessionId = ");
        sb.append(this.N);
        ALog.i(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(jsEvent.getEventName(), "pay_panel_visit_recall")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                string = params2.getString("client_session_id");
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(this.N, string)) {
                String strLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceiveJsEvent dismatch, currentClientSessionId = ");
                sb2.append(this.N);
                sb2.append(", receiveClientSessionId = ");
                sb2.append(string);
                ALog.i(strLJJLIIIJJIZ2, StringBuilderCache.release(sb2));
                return;
            }
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "pay_panel_load_recall")) {
            XReadableMap params3 = jsEvent.getParams();
            if (params3 != null) {
                string2 = params3.getString("client_session_id");
            }
            if (Intrinsics.areEqual(this.N, string2)) {
                this.f11545X = true;
                if (LJJLJ()) {
                    LJLILLLLZI(this.L, "onShowAfterLoadRecall");
                }
                AnnieXLynxView annieXLynxView = this.L;
                if (annieXLynxView != null) {
                    annieXLynxView.onShow();
                }
            }
        }
    }

    public final void LJJLI(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        Float fValueOf;
        Object objValueOf = null;
        if (this.F != null && this.E != null && this.f11543J != null) {
            String strLJJLIIIJJIZ = LJJLIIIJJIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doShowAnimation(");
            sb.append(this.V);
            sb.append(")-> leftRootView.translationY=");
            View view = this.E;
            if (view != null) {
                fValueOf = Float.valueOf(view.getTranslationY());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(",paymentTagView.translationY=");
            View view2 = this.F;
            if (view2 != null) {
                objValueOf = Float.valueOf(view2.getTranslationY());
            }
            sb.append(objValueOf);
            sb.append(", isFirstEnd=");
            sb.append(z);
            ALog.i(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
            float f = 20;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.F, "translationY", 0.0f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.F, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC1218690hi4);
            if (!PlayletBtnEnableExp.LIZ()) {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.E, "translationY", 0.0f, TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(interpolatorC1218690hi4);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.E, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat4.setInterpolator(interpolatorC1218690hi4);
                Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                arrayList.add(objectAnimatorOfFloat3);
                Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                arrayList.add(objectAnimatorOfFloat4);
            }
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat);
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            arrayList.add(objectAnimatorOfFloat2);
            if (!z && (Intrinsics.areEqual(this.V, "iap_ent_bill") || Intrinsics.areEqual(this.V, "lvideo_vip_ent_bill"))) {
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f11543J, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat5.setInterpolator(interpolatorC1218690hi4);
                Intrinsics.checkNotNull(objectAnimatorOfFloat5);
                arrayList.add(objectAnimatorOfFloat5);
            } else {
                View view3 = this.f11543J;
                if (view3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view3);
                }
            }
            LJJLL(this.g, true);
            this.f11544O.cancel();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(CollectionsKt___CollectionsKt.toList(arrayList));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0u2t
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ALog.i(this.a.LJJLIIIJJIZ(), "FeedPaymentCardPresenter ###show动画结束###，展示付费卡片");
                    this.a.LJL(true, "doShowAnimation-onAnimationEnd");
                }
            });
            this.f11544O = animatorSet;
            animatorSet.start();
            return;
        }
        String strLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doShowAnimation(");
        sb2.append(this.V);
        sb2.append(")-> null; paymentTagView=");
        View view4 = this.F;
        if (view4 != null) {
            numValueOf = Integer.valueOf(view4.hashCode());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", leftRootView=");
        View view5 = this.E;
        if (view5 != null) {
            numValueOf2 = Integer.valueOf(view5.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(", currentRootContainer=");
        View view6 = this.f11543J;
        if (view6 != null) {
            objValueOf = Integer.valueOf(view6.hashCode());
        }
        sb2.append(objValueOf);
        ALog.i(strLJJLIIIJJIZ2, StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart :uri=");
        sb.append(uri);
        ALog.i(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess :uri=");
        sb.append(uri);
        ALog.i(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        this.L = null;
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail,e:");
        sb.append(e);
        ALog.e(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        String str2;
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        this.L = null;
        Lazy lazy = PaymentTeaPerformance.LIZ;
        Aweme mAweme = this.h;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        FeedParam feedParamLJJ = this.g.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
        if (str == null) {
            str2 = "empty";
        } else {
            str2 = str;
        }
        PaymentTeaPerformance.LIZJ(mAweme, feedParamLJJ, "anniex_load_fail", str2);
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail(annieXLynxView), e:");
        sb.append(str);
        ALog.e(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
    }

    public FeedPaymentAnnieXCardPresenter(View view, View view2) {
        this.E = view;
        this.F = view2;
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.K = uri;
        this.N = "";
        this.f11544O = new AnimatorSet();
        this.Q = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.R = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 815));
        this.V = "";
        this.f11546Y = new AObjectS170S0100000_33(this, 322);
        this.Z = new BarrageCleanModeManager();
    }

    public static Uri LJJL(Uri uri, Aweme aweme) {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        if (PlayletBtnEnableExp.LIZ() && aweme != null && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            for (Object obj : list) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) obj).basicInfo;
                if (commonBtnBasicInfoStruct != null) {
                    str = commonBtnBasicInfoStruct.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "playlet_btn")) {
                    if (obj != null) {
                        Uri uriBuild = uri.buildUpon().appendQueryParameter("annie_card_bottom_height", "58").build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                        return uriBuild;
                    }
                    return uri;
                }
            }
            return uri;
        }
        return uri;
    }

    public final void LJJLL(VideoItemParams videoItemParams, boolean z) {
        Aweme aweme;
        String eventType;
        if (!PlayletBtnEnableExp.LIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.id.b37));
        View view = this.E;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        if (z) {
            BarrageCleanModeManager barrageCleanModeManager = this.Z;
            IFeedViewHolder currentViewHolderP = null;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
                eventType = videoItemParams.getEventType();
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
                }
            } else {
                aweme = null;
                eventType = null;
            }
            barrageCleanModeManager.LIZJ(viewGroup, arrayList, aweme, eventType, currentViewHolderP);
            return;
        }
        this.Z.LIZIZ(arrayList, viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(android.view.View r10, com.ss.android.ugc.aweme.feed.model.VideoItemParams r11) {
        /*
            r9 = this;
            super.LJJIL(r10, r11)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.h
            if (r0 == 0) goto L1b
            if (r11 == 0) goto L1b
            boolean r0 = r9.LJJLIIIJ()
            if (r0 != 0) goto L1c
            boolean r0 = r9.LJJLIIIJJI()
            if (r0 != 0) goto L1c
            boolean r0 = r9.LJJLIIIJILLIZJL()
            if (r0 != 0) goto L1c
        L1b:
            return
        L1c:
            java.lang.String[] r1 = com.ss.android.ugc.aweme.payment.qmodule.root.FeedPaymentAnnieXCardRootModule.c
            java.lang.String r0 = r9.i
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            r2 = 0
            if (r0 != 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.h
            r1 = 1
            if (r0 == 0) goto L39
            boolean r0 = r0.isSeriesAweme()
            if (r0 != r1) goto L39
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment.LIZ()
            if (r0 != 0) goto L39
            return
        L39:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.h
            if (r0 == 0) goto L54
            boolean r0 = r0.isSeriesAweme()
            if (r0 != 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.h
            if (r0 == 0) goto L54
            boolean r0 = X.C1693080u3D.LJIILIIL(r0)
            if (r0 != 0) goto L54
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.OtherPaymentEntBillCardExperiment.LIZ()
            if (r0 != 0) goto L54
            return
        L54:
            boolean r0 = r9.LJJLIIIJ()
            if (r0 != 0) goto L94
            boolean r0 = r9.LJJLIIIJJI()
            if (r0 == 0) goto L8b
            java.lang.String r0 = "vip_ent_bill"
        L62:
            r9.V = r0
            r9.W = r2
            java.lang.String r0 = "pay_panel_visit_recall"
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r0, r9)
            java.lang.String r0 = "pay_panel_load_recall"
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r0, r9)
            r1 = 0
            kotlin.jvm.internal.ALambdaS864S0100000_33 r3 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 816(0x330, float:1.143E-42)
            r3.<init>(r9, r0)
            r4 = 0
            com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt.runOnUiThread(r9, r1, r3)
            kotlinx.coroutines.CoroutineScope r3 = r9.Q
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$onAsyncBind$2 r6 = new com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$onAsyncBind$2
            r6.<init>(r9, r11, r4)
            r7 = 3
            r5 = r4
            r8 = r4
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            return
        L8b:
            boolean r0 = r9.LJJLIIIJILLIZJL()
            if (r0 == 0) goto L94
            java.lang.String r0 = "lvideo_vip_ent_bill"
            goto L62
        L94:
            java.lang.String r0 = "iap_ent_bill"
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter.LJJIL(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public final void LJL(boolean z, String str) {
        QLiveData<Boolean> qLiveData;
        View view;
        QLiveData<Boolean> qLiveData2;
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setViewsState show=");
        sb.append(z);
        sb.append(",source=");
        sb.append(str);
        ALog.i(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
        View view2 = this.f11543J;
        if (view2 != null) {
            ViewExtentionKt.LIZIZ(view2, z);
        }
        if (LandscapeVideoCalcOptExp.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVMLJJJJI = LJJJJI();
            if (feedItemFragmentVMLJJJJI != null && (qLiveData2 = feedItemFragmentVMLJJJJI.r6) != null) {
                qLiveData2.postValue(Boolean.valueOf(!z));
            }
        } else {
            FeedItemFragmentVM feedItemFragmentVMLJJJJI2 = LJJJJI();
            if (feedItemFragmentVMLJJJJI2 != null && (qLiveData = feedItemFragmentVMLJJJJI2.T5) != null) {
                qLiveData.postValue(Boolean.valueOf(z));
            }
        }
        if (!PlayletBtnEnableExp.LIZ() && (view = this.E) != null) {
            ViewExtentionKt.LIZIZ(view, !z);
        }
        View view3 = this.F;
        if (view3 != null) {
            ViewExtentionKt.LIZIZ(view3, !z);
        }
        LJJLL(this.g, true);
        if (!z) {
            if (!PlayletBtnEnableExp.LIZ()) {
                View view4 = this.E;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.E;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
            }
            View view6 = this.F;
            if (view6 != null) {
                view6.setTranslationY(0.0f);
            }
            View view7 = this.F;
            if (view7 != null) {
                view7.setAlpha(1.0f);
            }
            LJJLL(this.g, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5 A[Catch: Exception -> 0x00f7, TryCatch #1 {Exception -> 0x00f7, blocks: (B:30:0x008d, B:31:0x0090, B:34:0x00a5, B:36:0x00aa, B:37:0x00b1, B:39:0x00b6, B:40:0x00bd, B:45:0x00d6, B:46:0x00de, B:47:0x00e8), top: B:56:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[Catch: Exception -> 0x00f7, TryCatch #1 {Exception -> 0x00f7, blocks: (B:30:0x008d, B:31:0x0090, B:34:0x00a5, B:36:0x00aa, B:37:0x00b1, B:39:0x00b6, B:40:0x00bd, B:45:0x00d6, B:46:0x00de, B:47:0x00e8), top: B:56:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6 A[Catch: Exception -> 0x00f7, TryCatch #1 {Exception -> 0x00f7, blocks: (B:30:0x008d, B:31:0x0090, B:34:0x00a5, B:36:0x00aa, B:37:0x00b1, B:39:0x00b6, B:40:0x00bd, B:45:0x00d6, B:46:0x00de, B:47:0x00e8), top: B:56:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJLIIIJLLLLLLLZ(android.content.Context r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter.LJJLIIIJLLLLLLLZ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJLILLLLZI(AnnieXLynxView annieXLynxView, String str) {
        Map mapYk1;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<LVideoCoverStruct> list;
        Object next;
        UrlModel urlModel;
        List<String> urlList;
        Object objFirstOrNull;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct2;
        List<LVideoCoverStruct> list2;
        Object next2;
        UrlModel urlModel2;
        List<String> urlList2;
        Object objFirstOrNull2;
        Map map;
        EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.G.getValue();
        if (entBillPreloadViewModel != null) {
            mapYk1 = entBillPreloadViewModel.Yk1(this.h, TicketEntrance.AUTO_SHOW, this.g);
        } else {
            mapYk1 = null;
        }
        String json = "";
        String str2 = "inj_extra";
        if (mapYk1 != null) {
            Object obj = mapYk1.get("client_data_status_msg");
            if (obj == null) {
                obj = "no_status_msg";
            }
            if (LJJLIIIJILLIZJL() && (aweme2 = this.h) != null && (lVideoBriefStruct2 = aweme2.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null && (list2 = albumInfoStruct2.largeCoverList) != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((int) ((LVideoCoverStruct) next2).style) == 2) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                LVideoCoverStruct lVideoCoverStruct = (LVideoCoverStruct) next2;
                if (lVideoCoverStruct != null && (urlModel2 = lVideoCoverStruct.cover) != null && (urlList2 = urlModel2.getUrlList()) != null && (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) != null) {
                    if (mapYk1.containsKey("inj_extra")) {
                        Object obj2 = mapYk1.get("inj_extra");
                        if (obj2 != null && TypeIntrinsics.isMutableMap(obj2) && (map = (Map) obj2) != null) {
                            map.put("cover", objFirstOrNull2);
                        }
                    } else {
                        mapYk1.put("inj_extra", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cover", objFirstOrNull2)));
                    }
                }
            }
            try {
                str2 = str;
                json = GsonUtil.toJson(mapYk1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.pay.fee89", "ud", "java/lang/Exception", ProfileManager.VERSION);
                TextView textView = this.U;
                if (textView != null) {
                    textView.setText("注入异常");
                }
                String strLJJLIIIJJIZ = LJJLIIIJJIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" update Json error,");
                sb.append(e);
                ALog.e(strLJJLIIIJJIZ, StringBuilderCache.release(sb));
            }
            Intrinsics.checkNotNull(json);
            if (json.length() > 0) {
                if (annieXLynxView != null) {
                    annieXLynxView.updateData(json);
                }
                TextView textView2 = this.U;
                if (textView2 != null) {
                    textView2.setText("已注入");
                }
                TextView textView3 = this.U;
                if (textView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textView3);
                }
                ALog.i(LJJLIIIJJIZ(), str2 + " update Json data, clientDataStatusMsg = " + obj);
                this.W = true;
            }
            if (mapYk1.isEmpty() || !mapYk1.containsKey("client_data_status") || Intrinsics.areEqual(mapYk1.get("client_data_status"), "0")) {
                TextView textView4 = this.U;
                if (textView4 != null) {
                    textView4.setText("注入失败-" + obj);
                }
                TextView textView5 = this.U;
                if (textView5 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textView5);
                }
                ALog.i(LJJLIIIJJIZ(), str2 + " update Json data, but clientDataStatus 0, clientDataStatusMsg = " + obj);
                return;
            }
            return;
        }
        TextView textView6 = this.U;
        if (textView6 != null) {
            textView6.setText("注入null");
        }
        if (LJJLIIIJILLIZJL() && (aweme = this.h) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.largeCoverList) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((int) ((LVideoCoverStruct) next).style) == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LVideoCoverStruct lVideoCoverStruct2 = (LVideoCoverStruct) next;
            if (lVideoCoverStruct2 != null && (urlModel = lVideoCoverStruct2.cover) != null && (urlList = urlModel.getUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                try {
                    json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inj_extra", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cover", objFirstOrNull)))));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.qp.pay.fee89", "ud", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (StringExtKt.isNotNullOrEmpty(json) && annieXLynxView != null) {
                    annieXLynxView.updateData(json);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
    
        if (r2 != false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c2 A[PHI: r5 r6 r9
      0x02c2: PHI (r5v30 java.lang.String) = (r5v27 java.lang.String), (r5v27 java.lang.String), (r5v81 java.lang.String), (r5v81 java.lang.String) binds: [B:211:0x0417, B:213:0x0425, B:128:0x02b2, B:130:0x02c0] A[DONT_GENERATE, DONT_INLINE]
      0x02c2: PHI (r6v10 java.lang.String) = (r6v7 java.lang.String), (r6v7 java.lang.String), (r6v33 java.lang.String), (r6v33 java.lang.String) binds: [B:211:0x0417, B:213:0x0425, B:128:0x02b2, B:130:0x02c0] A[DONT_GENERATE, DONT_INLINE]
      0x02c2: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v2 java.lang.String), (r9v7 java.lang.String), (r9v7 java.lang.String) binds: [B:211:0x0417, B:213:0x0425, B:128:0x02b2, B:130:0x02c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x078c  */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r8v17, types: [T, java.util.HashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJZZI(java.lang.String r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter.LJJZZI(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLIIL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLIIL(z, aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLL(z, aweme, params);
        if (LJJLIIIJILLIZJL()) {
            LJL(false, "onPreviewStart");
        }
        AnnieXLynxView annieXLynxView = this.L;
        if (annieXLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 1);
            jSONObject.put("a_id", this.h.getAid());
            jSONObject.put("remain_duration", params.LIZ);
            annieXLynxView.sendEvent("onFeedPreviewStatusChange", jSONObject, true);
        }
        ALog.i(LJJLIIIJJIZ(), "onPreviewStart-> sendEvent EVENT_FEED_PREVIEW_STATUS_CHANGE");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        Object obj;
        Map map3;
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        String aid = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get("metrics");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.pay.fee89", "otimu", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (obj instanceof Map) {
            map3 = (Map) obj;
        } else {
            map3 = null;
        }
        StringBuilder sb = new StringBuilder();
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                sb.append(((String) entry.getKey()) + " -> " + ((Number) entry.getValue()).longValue());
                sb.append('\n');
            }
        }
        String strLJJLIIIJJIZ = LJJLIIIJJIZ();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onTimingUpdate aid=");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb2.append(aid);
        sb2.append(", timingUpdateStr=");
        sb2.append((Object) sb);
        ALog.i(strLJJLIIIJJIZ, sb2.toString());
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) throws JSONException {
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJJZ(z, aweme, params, bool, bool2);
        if (((!z && !Intrinsics.areEqual(bool, Boolean.TRUE)) || this.L != null) && (annieXLynxView = this.L) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            jSONObject.put("a_id", this.h.getAid());
            annieXLynxView.sendEvent("onFeedPreviewStatusChange", jSONObject, true);
            LJL(true, "onPreviewEnd");
            ALog.i(LJJLIIIJJIZ(), "onPreviewEnd-> sendEvent EVENT_FEED_PREVIEW_STATUS_CHANGE");
        } else {
            ALog.i(LJJLIIIJJIZ(), "onPreviewEnd-> doinitAnnieView");
            BuildersKt__Builders_commonKt.launch$default(this.Q, null, null, new FeedPaymentAnnieXCardPresenter$onPreviewEndNoDuplicate$1(this, null), 3, null);
        }
        QContext qContext = getQContext();
        String mEventType = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        C1655770t52.LIZ(qContext, mEventType);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
