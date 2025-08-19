package com.ss.android.ugc.aweme.commercialize.button;

import X.AnonymousClass1976;
import X.C085A;
import X.C13HR;
import X.C146D;
import X.C1567830qnC;
import X.C1570310qrC;
import X.C1572910qvO;
import X.C1573440qwF;
import X.C1673220tXB;
import X.C1673230tXC;
import X.C1673720tXz;
import X.C1673830tYA;
import X.C193E;
import X.C196C;
import X.C196E;
import X.C21376718eQ;
import X.C21401518iQ;
import X.C21426618mT;
import X.C215289197c;
import X.C2234208iP;
import X.C490801ot;
import X.C877410YNk;
import X.C951690alQ;
import X.InterfaceC1565800qjv;
import X.InterfaceC21376618eP;
import X.InterfaceC21422818lr;
import X.InterfaceC215292197f;
import X.InterfaceC944310aZW;
import Y.ACListenerS56S0200000_44;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import Y.ARunnableS21S0110000_44;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.ab.MixCardToLokiExp;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.BrandShineStyleManager;
import com.ss.android.ugc.aweme.commercialize.experiment.FeedBrandNativeButtonShowStrategyExp;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.exp.NativeButtonTouchDelegateChangeExp;
import com.ss.android.ugc.aweme.commercialize.feed.exp.NativeButtonTouchDelegateRemoveExp;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.service.IAdLynxService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NativeButtonComponent extends BaseAdFeedComponent implements InterfaceC21376618eP {
    public C1673220tXB A;
    public FeedItemFragmentVM B;
    public ButtonAdBottomLabelView C;
    public C1673720tXz D;
    public boolean E;
    public boolean F;
    public final Lazy G;
    public final AObjectS181S0100000_44 H;
    public final AObjectS181S0100000_44 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS181S0100000_44 f9134J;
    public final AObjectS95S0200000_44 K;
    public final C196C L;
    public final C196E M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public int f9135O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final Lazy T;
    public final int U;
    public final ACListenerS56S0200000_44 V;

    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final long LJJLIIIIJ() {
        return 300L;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.NATIVE_BUTTON;
    }

    @Override // X.InterfaceC21376618eP
    public final Map LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJJZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.C);
    }

    public final Aweme LJJLIIIJJIZ() {
        return this.a.getAweme();
    }

    public final int[] LJJLIIIJL() {
        return (int[]) this.T.getValue();
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJLI() {
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        ButtonAdBottomLabelView buttonAdBottomLabelView2;
        if (!C21376718eQ.LIZ(this) || (buttonAdBottomLabelView = this.C) == null || buttonAdBottomLabelView.getVisibility() != 0 || (buttonAdBottomLabelView2 = this.C) == null || !buttonAdBottomLabelView2.C) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.C, this.N});
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJ() {
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (c1673830tYA = c1673720tXz.e) == null || (value = c1673830tYA.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    public final boolean LJJLIIIJLJLI() {
        String eventType = this.a.getEventType();
        if (!TextUtils.equals(eventType, "general_search") && !TextUtils.equals(eventType, "search_result") && !TextUtils.equals(eventType, "search_ecommerce") && !TextUtils.equals(eventType, "search_order_center")) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (C13HR.LIZ(this.a.getAweme())) {
            return false;
        }
        if (!AwemeRawAdExtensions.LIZLLL(LJJLIIIJJIZ())) {
            if (!MixCardToLokiExp.LIZ().LIZJ()) {
                return false;
            }
            IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            if (!iAdLynxServiceLJIIJJI.LJFF(awemeRawAdLIZIZ)) {
                return false;
            }
        }
        if (this.F) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        LinearLayout linearLayout;
        if (((CommonAdDataBaseUtils.LJJZZI(LJJLIIIJJIZ()) && CommonAdDataBaseUtils.LJLJJLL(LJJLIIIJJIZ())) || SplashAdServices.getSplashAdService().LJIILL(LJJLIIIJJIZ())) && (buttonAdBottomLabelView = this.C) != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(buttonAdBottomLabelView, R.id.ge4)) != null) {
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(800L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) linearLayout, 108));
            this.a.LJIIIIZZ(2, null).postDelayed(new Runnable() { // from class: X.0lJI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimatorOfFloat.start();
                }
            }, 430L);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C1673230tXC> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA3;
        QLiveData<FollowStatus> qLiveData;
        super.LJJJJL();
        FeedItemFragmentVM feedItemFragmentVM = this.B;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10067t) != null) {
            qLiveData.removeObserver(this.K);
        }
        C1673220tXB c1673220tXB = this.A;
        if (c1673220tXB != null && (c1673830tYA3 = c1673220tXB.b) != null) {
            c1673830tYA3.removeObserver(this.I);
        }
        C1673720tXz c1673720tXz = this.D;
        if (c1673720tXz != null && (c1673830tYA2 = c1673720tXz.a) != null) {
            c1673830tYA2.removeObserver(this.H);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.h) != null) {
            c1673830tYA.removeObserver(this.f9134J);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView = this.C;
        if (buttonAdBottomLabelView != null) {
            buttonAdBottomLabelView.LJII();
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView2 = this.C;
        if (buttonAdBottomLabelView2 != null) {
            buttonAdBottomLabelView2.setVisibility(8);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView3 = this.C;
        if (buttonAdBottomLabelView3 != null) {
            buttonAdBottomLabelView3.removeOnLayoutChangeListener(this.L);
        }
        View view = this.N;
        if (view != null) {
            view.setVisibility(8);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView4 = this.C;
        if (buttonAdBottomLabelView4 != null) {
            buttonAdBottomLabelView4.setVisibilityChangedListener(null);
        }
    }

    public final boolean LJJLIL() {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        boolean zLJFF = iAdLynxServiceLJIIJJI.LJFF(awemeRawAdLIZIZ);
        if (!AdFeedComponentEnum.LYNX_BUTTON.shouldLoad(this.a) && !zLJFF && !AdFeedComponentEnum.SEARCH_LYNX_BUTTON.shouldLoad(this.a) && !AwemeRawAdExtensions.LJIIJ(this.a.getAweme()) && !AwemeRawAdExtensions.LJIILJJIL(this.a.getAweme()) && !AwemeRawAdExtensions.LJ(this.a.getAweme()) && !AdLynxServiceImpl.LJIIJJI().LIZLLL(this.a) && !AdLynxServiceImpl.LJIIJJI().LIZ(this.a)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QLiveData<Boolean> qLiveData;
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJJJLI();
        C1573440qwF c1573440qwF = (C1573440qwF) this.G.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && AwemeRawAdExtensions.LJII(awemeLJJLIIIJJIZ) && awemeLJJLIIIJJIZ.isAd()) {
            String downloadUrl = null;
            if (1 != 0 && (buttonAdBottomLabelView = this.C) != null) {
                int iHashCode = buttonAdBottomLabelView.hashCode();
                ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
                Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null) {
                    downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
                }
                iTTDownloaderLJIIJ.unbind(downloadUrl, iHashCode);
            }
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView2 = this.C;
        if (buttonAdBottomLabelView2 != null) {
            buttonAdBottomLabelView2.LJII();
        }
        SplashAdServices.getSplashServiceV2().LJIIZILJ(1);
        FeedItemFragmentVM feedItemFragmentVM = this.B;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b7) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView3 = this.C;
        if (buttonAdBottomLabelView3 != null && NativeButtonHideDescAB.LIZ(buttonAdBottomLabelView3.r)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) buttonAdBottomLabelView3.a.getLayoutParams();
            marginLayoutParams.bottomMargin = buttonAdBottomLabelView3.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070306);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(buttonAdBottomLabelView3.r);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getDrawConvertAreaUseDef()) {
                marginLayoutParams.bottomMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView3.a, marginLayoutParams);
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        String logExtra;
        UrlModel clickTrackUrlList;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        Aweme aweme = this.a.getAweme();
        String logExtra2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iCommercialFlowFeedServiceLIZ.LJJIIJ(awemeRawAdLIZIZ, Boolean.valueOf(this.E), Boolean.TRUE, new InterfaceC1565800qjv() { // from class: X.196F
            @Override // X.InterfaceC1565800qjv
            public final void LIZ() throws NumberFormatException {
                long j;
                AwemeRawAd awemeRawAdLIZIZ5;
                String liveGroupId;
                AwemeRawAd awemeRawAdLIZIZ6;
                NativeButtonComponent nativeButtonComponent = this.LIZ;
                Aweme awemeLJJLIIIJJIZ = nativeButtonComponent.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = nativeButtonComponent.C;
                    if (buttonAdBottomLabelView != null) {
                        String clickedButtonColor = awemeRawAdLIZIZ6.getClickedButtonColor();
                        if (!TextUtils.isEmpty(clickedButtonColor)) {
                            buttonAdBottomLabelView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor));
                        }
                        buttonAdBottomLabelView.LJIIZILJ(awemeRawAdLIZIZ6.getClickedBtnText());
                    }
                    nativeButtonComponent.E = true;
                    awemeRawAdLIZIZ6.setAppointmentStatus(true);
                }
                NativeButtonComponent nativeButtonComponent2 = this.LIZ;
                boolean z = nativeButtonComponent2.E;
                Aweme awemeLJJLIIIJJIZ2 = nativeButtonComponent2.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null && (liveGroupId = awemeRawAdLIZIZ5.getLiveGroupId()) != null) {
                    j = Long.parseLong(liveGroupId);
                } else {
                    j = 0;
                }
                EventBusWrapper.post(new C0YUX(z, j));
            }

            @Override // X.InterfaceC1565800qjv
            public final void onCancelClick() throws NumberFormatException {
                long j;
                AwemeRawAd awemeRawAdLIZIZ5;
                String liveGroupId;
                AwemeRawAd awemeRawAdLIZIZ6;
                NativeButtonComponent nativeButtonComponent = this.LIZ;
                Aweme awemeLJJLIIIJJIZ = nativeButtonComponent.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = nativeButtonComponent.C;
                    if (buttonAdBottomLabelView != null) {
                        String learnMoreBgColor = awemeRawAdLIZIZ6.getLearnMoreBgColor();
                        if (!TextUtils.isEmpty(learnMoreBgColor)) {
                            buttonAdBottomLabelView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor));
                        }
                        buttonAdBottomLabelView.LJIIZILJ(awemeRawAdLIZIZ6.getButtonText());
                    }
                    nativeButtonComponent.E = false;
                    awemeRawAdLIZIZ6.setAppointmentStatus(false);
                }
                NativeButtonComponent nativeButtonComponent2 = this.LIZ;
                boolean z = nativeButtonComponent2.E;
                Aweme aweme2 = nativeButtonComponent2.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (liveGroupId = awemeRawAdLIZIZ5.getLiveGroupId()) != null) {
                    j = Long.parseLong(liveGroupId);
                } else {
                    j = 0;
                }
                EventBusWrapper.post(new C0YUX(z, j));
            }
        });
        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
        Context context = this.a.getContext();
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            logExtra = awemeRawAdLIZIZ3.getLogExtra();
        } else {
            logExtra = null;
        }
        iFeedRawAdLogServiceLJLLI.LJIIL(context, creativeIdStr, logExtra);
        C1570310qrC c1570310qrC = C1570310qrC.LIZIZ;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
            clickTrackUrlList = awemeRawAdLIZIZ2.getClickTrackUrlList();
        } else {
            clickTrackUrlList = null;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ5 != null) {
            creativeId = awemeRawAdLIZIZ5.getCreativeId();
        } else {
            creativeId = null;
        }
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ6 != null) {
            logExtra2 = awemeRawAdLIZIZ6.getLogExtra();
        }
        c1570310qrC.LIZ("click", clickTrackUrlList, creativeId, logExtra2);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        boolean z;
        boolean z2;
        Aweme awemeLJJLIIIJJIZ;
        Aweme awemeLJJLIIIJJIZ2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme awemeLJJLIIIJJIZ3;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme awemeLJJLIIIJJIZ4;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        AwemeRawAd awemeRawAdLIZIZ6;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 163));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 172));
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 162));
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(303));
        Lazy lazy5 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 169));
        Lazy lazy6 = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(302));
        Lazy lazy7 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 165));
        Lazy lazy8 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 167));
        Aweme aweme = this.a.getAweme();
        Long creativeId = null;
        if (aweme != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ6.getCreativeId();
        }
        if (FeedAdComponentPowerDowngradeOpt.LIZ() && creativeId != null) {
            creativeId.longValue();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = FeedAdComponentPowerDowngradeOpt.LJI.get(creativeId);
            if (copyOnWriteArrayList != null) {
                Iterator<T> it = ((C490801ot) FeedAdComponentPowerDowngradeOpt.LIZIZ.getValue()).LIZLLL().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (copyOnWriteArrayList.contains(it.next())) {
                        linkedHashSet.add(lazy8.getValue());
                        break;
                    }
                }
            }
        }
        if (LJJLIIIJLJLI() && LJJLIL() && !LJJLIIJ()) {
            linkedHashSet.add(lazy2.getValue());
        }
        if (((Boolean) FeedBrandNativeButtonShowStrategyExp.LIZ.getValue()).booleanValue() && (buttonAdBottomLabelView = this.C) != null && buttonAdBottomLabelView.LIZLLL(this.a)) {
            z = true;
        } else {
            z = false;
        }
        if (!LJJLIIIJLJLI() && LJJLIL() && !LJJLIIJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            linkedHashSet.add(lazy.getValue());
        } else if (z2) {
            linkedHashSet.add(lazy3.getValue());
        }
        if (AwemeRawAdExtensions.LJIIJJI(LJJLIIIJJIZ())) {
            linkedHashSet.add(lazy4.getValue());
            Aweme awemeLJJLIIIJJIZ5 = LJJLIIIJJIZ();
            if ((awemeLJJLIIIJJIZ5 == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ5)) == null || awemeRawAdLIZIZ5.getButtonStyle() != 4) && ((awemeLJJLIIIJJIZ4 = LJJLIIIJJIZ()) == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ4)) == null || awemeRawAdLIZIZ4.getButtonStyle() != 3)) {
                linkedHashSet.add(lazy5.getValue());
            }
        }
        if (LJJLIIJ()) {
            linkedHashSet.add(lazy4.getValue());
            linkedHashSet.add(lazy7.getValue());
        }
        if (AwemeRawAdExtensions.LJIIJ(LJJLIIIJJIZ())) {
            linkedHashSet.add(lazy4.getValue());
        }
        if ((AdFeedComponentEnum.LYNX_BUTTON.shouldLoad(this.a) || AdLynxServiceImpl.LJIIJJI().LIZLLL(this.a) || AdFeedComponentEnum.SEARCH_LYNX_BUTTON.shouldLoad(this.a) || AdLynxServiceImpl.LJIIJJI().LIZ(this.a)) && (((awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) == null || awemeRawAdLIZIZ2.getButtonStyle() != 4) && ((awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) == null || awemeRawAdLIZIZ.getButtonStyle() != 3))) {
            linkedHashSet.add(lazy5.getValue());
        }
        if (AdFeedComponentEnum.MixCard.shouldLoad(this.a) && ((awemeLJJLIIIJJIZ3 = LJJLIIIJJIZ()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ3)) == null || awemeRawAdLIZIZ3.getIndicatorData() == null)) {
            linkedHashSet.add(lazy6.getValue());
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673220tXB c1673220tXB;
        FeedItemFragmentVM feedItemFragmentVM;
        boolean appointmentStatus;
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        C1673220tXB c1673220tXB2;
        C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA;
        boolean zBooleanValue;
        C1673830tYA<C1673230tXC> c1673830tYA2;
        QLiveData<FollowStatus> qLiveData;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        Boolean value;
        ButtonAdBottomLabelView buttonAdBottomLabelView2;
        super.LJJIJLIJ();
        C21426618mT.LIZ("NativeButton", "执行bind 判断具备显示条件");
        Lazy lazy = ComponentTraceHelper.LIZ;
        C1673720tXz c1673720tXz = null;
        ComponentTraceHelper.LJFF(LJJLIIIJJIZ(), AdFeedComponentEnum.NATIVE_BUTTON, 1, null);
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class);
        } else {
            c1673220tXB = null;
        }
        this.A = c1673220tXB;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ2 != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ2.get(FeedItemFragmentVM.class);
        } else {
            feedItemFragmentVM = null;
        }
        this.B = feedItemFragmentVM;
        ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ3 != null) {
            viewModelProviderLIZ3.get(C1567830qnC.class);
        }
        ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ4 != null) {
            viewModelProviderLIZ4.get(C1572910qvO.class);
        }
        ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ5 != null) {
            c1673720tXz = (C1673720tXz) viewModelProviderLIZ5.get(C1673720tXz.class);
        }
        this.D = c1673720tXz;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ != null) {
            appointmentStatus = awemeRawAdLIZIZ.getAppointmentStatus();
        } else {
            appointmentStatus = false;
        }
        this.E = appointmentStatus;
        if (NativeButtonHideDescAB.LIZ(LJJLIIIJJIZ())) {
            buttonAdBottomLabelView = (ButtonAdBottomLabelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.fwq), R.id.ryg);
        } else {
            buttonAdBottomLabelView = (ButtonAdBottomLabelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.b99), R.id.ryg);
        }
        this.C = buttonAdBottomLabelView;
        if (!((Boolean) NativeButtonTouchDelegateRemoveExp.LIZ.getValue()).booleanValue() && (buttonAdBottomLabelView2 = this.C) != null) {
            buttonAdBottomLabelView2.addOnLayoutChangeListener(this.L);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView3 = this.C;
        if (buttonAdBottomLabelView3 != null) {
            buttonAdBottomLabelView3.setVisibilityChangedListener(this.M);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView4 = this.C;
        if (buttonAdBottomLabelView4 != null) {
            buttonAdBottomLabelView4.LIZJ(this.a);
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView5 = this.C;
        if (buttonAdBottomLabelView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonAdBottomLabelView5, this.V);
        }
        if ((AwemeRawAdExtensions.LJIIJ(LJJLIIIJJIZ()) || AwemeRawAdExtensions.LJIIJJI(LJJLIIIJJIZ()) || LJJLIIJ()) && (c1673220tXB2 = this.A) != null && (c1673830tYA = c1673220tXB2.b) != null) {
            c1673830tYA.observe(fragment, this.I, false);
        }
        C1673720tXz c1673720tXz2 = this.D;
        if (c1673720tXz2 != null && (c1673830tYA4 = c1673720tXz2.a) != null && (value = c1673830tYA4.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.F = zBooleanValue;
        ButtonAdBottomLabelView buttonAdBottomLabelView6 = this.C;
        if (buttonAdBottomLabelView6 != null) {
            buttonAdBottomLabelView6.setCompatNABtn(zBooleanValue);
        }
        C1673720tXz c1673720tXz3 = this.D;
        if (c1673720tXz3 != null && (c1673830tYA3 = c1673720tXz3.a) != null) {
            c1673830tYA3.observe(fragment, this.H, false);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.B;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.f10067t) != null) {
            qLiveData.observe(fragment, this.K);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.h) != null) {
            c1673830tYA2.observe(fragment, this.f9134J, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.196G] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        float f;
        Aweme awemeLJJLIIIJJIZ;
        super.LJJJJJL();
        Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null) {
            if (awemeRawAdLIZIZ.isHardAd() && Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType())) {
                Aweme awemeLJJLIIIJJIZ3 = LJJLIIIJJIZ();
                if ((awemeLJJLIIIJJIZ3 != null && awemeLJJLIIIJJIZ3.getFollowStatus() == 1) || ((awemeLJJLIIIJJIZ = LJJLIIIJJIZ()) != null && awemeLJJLIIIJJIZ.getFollowStatus() == 2)) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView2 = this.C;
                    if (buttonAdBottomLabelView2 != null) {
                        buttonAdBottomLabelView2.setVisibility(8);
                    }
                } else {
                    ButtonAdBottomLabelView buttonAdBottomLabelView3 = this.C;
                    if (buttonAdBottomLabelView3 != null) {
                        buttonAdBottomLabelView3.setVisibility(0);
                    }
                }
            }
            final ButtonAdBottomLabelView buttonAdBottomLabelView4 = this.C;
            if (buttonAdBottomLabelView4 != null) {
                C21426618mT.LIZIZ("NativeButton", "执行select");
                buttonAdBottomLabelView4.LJIILL();
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(buttonAdBottomLabelView4.r);
                if (awemeRawAdLIZIZ2 == null || awemeRawAdLIZIZ2.getUseAuroraPortal() == 1) {
                    if (buttonAdBottomLabelView4.L == null) {
                        buttonAdBottomLabelView4.M.setRadius(8.0f);
                        buttonAdBottomLabelView4.N.setRadius(8.0f);
                        buttonAdBottomLabelView4.L = new BrandShineStyleManager(buttonAdBottomLabelView4.M, buttonAdBottomLabelView4.N, buttonAdBottomLabelView4.Q.getContext());
                    }
                    buttonAdBottomLabelView4.L.LIZ(buttonAdBottomLabelView4.r);
                }
                buttonAdBottomLabelView4.LJIL();
                buttonAdBottomLabelView4.C = false;
                if (buttonAdBottomLabelView4.LIZLLL(buttonAdBottomLabelView4.Q)) {
                    buttonAdBottomLabelView4.LJIJ();
                    if (!buttonAdBottomLabelView4.C) {
                        buttonAdBottomLabelView4.C = true;
                        AdShowUtilsServiceImpl.LJI().LIZJ(buttonAdBottomLabelView4, 0, 0, true);
                        buttonAdBottomLabelView4.LIZIZ(buttonAdBottomLabelView4, new ARunnableS21S0110000_44(buttonAdBottomLabelView4, 4));
                        if (!((Boolean) FeedBrandNativeButtonShowStrategyExp.LIZ.getValue()).booleanValue() && buttonAdBottomLabelView4.LJIJJ() && !buttonAdBottomLabelView4.LJIILJJIL() && !buttonAdBottomLabelView4.b) {
                            buttonAdBottomLabelView4.LJFF(buttonAdBottomLabelView4.getColorChangeSeconds());
                        }
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) buttonAdBottomLabelView4.a.getLayoutParams();
                    marginLayoutParams.bottomMargin = buttonAdBottomLabelView4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070306);
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(buttonAdBottomLabelView4.r);
                    if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getDrawConvertAreaUseDef()) {
                        marginLayoutParams.bottomMargin = 0;
                        FeedRawAdLogServiceImpl.LJLLI().LJJJZ(buttonAdBottomLabelView4.getContext(), buttonAdBottomLabelView4.Q, false);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView4.a, marginLayoutParams);
                }
                if (!buttonAdBottomLabelView4.b) {
                    int defaultColor = buttonAdBottomLabelView4.getDefaultColor();
                    if (buttonAdBottomLabelView4.LJIJJ() && !C193E.LIZ(buttonAdBottomLabelView4.r)) {
                        f = 0.6f;
                    } else {
                        defaultColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(buttonAdBottomLabelView4.r));
                        f = 1.0f;
                    }
                    buttonAdBottomLabelView4.LJIJI(f, defaultColor, 0);
                }
                if (buttonAdBottomLabelView4.E == null) {
                    buttonAdBottomLabelView4.E = new InterfaceC215292197f() { // from class: X.196G
                        @Override // X.InterfaceC215292197f
                        public final void onChanged() {
                            buttonAdBottomLabelView4.LIZ();
                        }
                    };
                }
                C215289197c.LIZIZ(buttonAdBottomLabelView4.E);
                AdViewTagService.LIZJ().LIZIZ(buttonAdBottomLabelView4, buttonAdBottomLabelView4.r, "feed_button", "button");
            }
            Aweme awemeLJJLIIIJJIZ4 = LJJLIIIJJIZ();
            if (awemeLJJLIIIJJIZ4 != null && AwemeRawAdExtensions.LJII(awemeLJJLIIIJJIZ4) && (buttonAdBottomLabelView = this.C) != null) {
                buttonAdBottomLabelView.LJIIIIZZ();
            }
            SplashAdServices.getSplashServiceV2().LJIJ(this, 1);
        }
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        Rect rect = new Rect();
        ButtonAdBottomLabelView buttonAdBottomLabelView = this.C;
        if (buttonAdBottomLabelView != null) {
            buttonAdBottomLabelView.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        ButtonAdBottomLabelView buttonAdBottomLabelView = this.C;
        if (buttonAdBottomLabelView != null) {
            buttonAdBottomLabelView.LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        int i;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (TopViewFeedModuleDelayOpt.LIZLLL().LIZ() && (buttonAdBottomLabelView = this.C) != null) {
            if (command.LIZ) {
                i = 8;
            } else {
                i = 0;
            }
            buttonAdBottomLabelView.setVisibility(i);
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.G.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.196C] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.196E] */
    public NativeButtonComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 16));
        this.H = new AObjectS181S0100000_44(this, 71);
        this.I = new AObjectS181S0100000_44(this, 73);
        this.f9134J = new AObjectS181S0100000_44(this, 72);
        this.K = new AObjectS95S0200000_44(this, provider, 7);
        this.L = new View.OnLayoutChangeListener(this) { // from class: X.196C
            public final /* synthetic */ NativeButtonComponent b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(final View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Handler handlerLJIIIIZZ = provider.LJIIIIZZ(0, null);
                final NativeButtonComponent nativeButtonComponent = this.b;
                handlerLJIIIIZZ.post(new Runnable() { // from class: X.196B
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        ViewGroup viewGroup;
                        RelativeLayout.LayoutParams layoutParams;
                        NativeButtonComponent nativeButtonComponent2 = nativeButtonComponent;
                        View view2 = view;
                        Intrinsics.checkNotNull(view2);
                        if (NativeButtonHideDescAB.LIZ(nativeButtonComponent2.a.getAweme())) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nativeButtonComponent2.a.getRootView(), R.id.fwq);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nativeButtonComponent2.a.getRootView(), R.id.b99);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() == 0) {
                                View view3 = nativeButtonComponent2.N;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                                View view4 = nativeButtonComponent2.N;
                                if (view4 != null) {
                                    view4.setClickable(false);
                                    return;
                                }
                                return;
                            }
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nativeButtonComponent2.a.getRootView(), R.id.ig__res_0x7f0a3aac).getAlpha() < 1.0f) {
                                View view5 = nativeButtonComponent2.N;
                                if (view5 != null) {
                                    view5.setVisibility(8);
                                }
                                View view6 = nativeButtonComponent2.N;
                                if (view6 == null) {
                                    return;
                                }
                                view6.setClickable(false);
                                return;
                            }
                            View view7 = nativeButtonComponent2.N;
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            View view8 = nativeButtonComponent2.N;
                            if (view8 != null) {
                                view8.setClickable(true);
                            }
                            if (((Boolean) NativeButtonTouchDelegateChangeExp.LIZ.getValue()).booleanValue()) {
                                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nativeButtonComponent2.a.getRootView(), R.id.yq);
                                if (viewGroup == null) {
                                    return;
                                }
                            } else {
                                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nativeButtonComponent2.a.getRootView(), R.id.jm);
                                if (viewGroup == null) {
                                    return;
                                }
                            }
                            View view9 = nativeButtonComponent2.N;
                            if (view9 == null) {
                                View view10 = new View(nativeButtonComponent2.a.getContext());
                                nativeButtonComponent2.N = view10;
                                view10.setId(R.id._07_res_0x7f0a0492);
                                SceneContextHookUtil.setViewInvokePoint(view10, "com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent.expandClickArea()");
                                View view11 = nativeButtonComponent2.N;
                                if (view11 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, nativeButtonComponent2.V);
                                }
                                viewGroup.addView(nativeButtonComponent2.N);
                                layoutParams = new RelativeLayout.LayoutParams(view2.getWidth() + (nativeButtonComponent2.U * 2), view2.getHeight() + (nativeButtonComponent2.U * 2));
                                layoutParams.addRule(12);
                            } else {
                                ViewGroup.LayoutParams layoutParams2 = view9.getLayoutParams();
                                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                                } else {
                                    layoutParams = null;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, nativeButtonComponent2.LJJLIIIJL());
                            int i9 = nativeButtonComponent2.LJJLIIIJL()[0];
                            int i10 = nativeButtonComponent2.LJJLIIIJL()[1];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, nativeButtonComponent2.LJJLIIIJL());
                            int i11 = nativeButtonComponent2.LJJLIIIJL()[0];
                            int i12 = nativeButtonComponent2.LJJLIIIJL()[1];
                            if (i10 == nativeButtonComponent2.P && nativeButtonComponent2.Q == viewGroup.getPaddingBottom() && i9 == nativeButtonComponent2.f9135O && i12 == nativeButtonComponent2.S && i11 == nativeButtonComponent2.R) {
                                return;
                            }
                            nativeButtonComponent2.f9135O = i9;
                            nativeButtonComponent2.P = i10;
                            nativeButtonComponent2.R = i11;
                            nativeButtonComponent2.S = i12;
                            nativeButtonComponent2.Q = viewGroup.getPaddingBottom();
                            int height = (((viewGroup.getHeight() - viewGroup.getPaddingBottom()) + i10) - i12) - view2.getHeight();
                            int i13 = i11 - i9;
                            if (layoutParams != null) {
                                layoutParams.bottomMargin = height - nativeButtonComponent2.U;
                                layoutParams.leftMargin = i13 - nativeButtonComponent2.U;
                            }
                            View view12 = nativeButtonComponent2.N;
                            if (view12 == null) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view12, layoutParams);
                        }
                    }
                });
            }
        };
        this.M = new AnonymousClass1976() { // from class: X.196E
            @Override // X.AnonymousClass1976
            public final void onChanged() {
                ButtonAdBottomLabelView buttonAdBottomLabelView = this.LIZ.C;
                if (buttonAdBottomLabelView != null && buttonAdBottomLabelView.isShown()) {
                    View view = this.LIZ.N;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = this.LIZ.N;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        };
        this.f9135O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(304));
        this.U = (int) C085A.LIZIZ(12);
        this.V = new ACListenerS56S0200000_44(this, provider, 1);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        CharSequence charSequenceLJI;
        ButtonAdBottomLabelView buttonAdBottomLabelView;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && AwemeRawAdExtensions.LJII(awemeLJJLIIIJJIZ) && (buttonAdBottomLabelView = this.C) != null) {
            buttonAdBottomLabelView.LJIIIIZZ();
        }
        ButtonAdBottomLabelView buttonAdBottomLabelView2 = this.C;
        if (buttonAdBottomLabelView2 != null && AwemeRawAdExtensions.LJI(buttonAdBottomLabelView2.r)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(buttonAdBottomLabelView2.r);
            if (awemeRawAdLIZIZ != null) {
                charSequenceLJI = awemeRawAdLIZIZ.getButtonText();
            } else {
                charSequenceLJI = "";
            }
            if (LiveAdOuterService.LJIIL().LJI()) {
                charSequenceLJI = buttonAdBottomLabelView2.f9132m.getString(R.string.__res_0x7f11199e);
            }
            if (AwemeRawAdExtensions.LJIIIIZZ(buttonAdBottomLabelView2.r) && CommonAdDataBaseUtils.LJJJJJL(buttonAdBottomLabelView2.B)) {
                charSequenceLJI = C877410YNk.LJI(buttonAdBottomLabelView2.getContext(), awemeRawAdLIZIZ, buttonAdBottomLabelView2.getContext().getDrawable(R.drawable.__res_0x7f081f87));
            }
            if (!TextUtils.isEmpty(charSequenceLJI)) {
                buttonAdBottomLabelView2.LJIJJ();
                buttonAdBottomLabelView2.LJIIZILJ(charSequenceLJI);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(X.InterfaceC951730alU r7) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent.LJIIZILJ(X.0alU):void");
    }
}
