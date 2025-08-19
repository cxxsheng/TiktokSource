package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.AbstractC1573420qwD;
import X.AbstractC1573430qwE;
import X.C146D;
import X.C14HE;
import X.C1554350qRS;
import X.C1566260qkf;
import X.C1566690qlM;
import X.C1567500qmf;
import X.C1569150qpK;
import X.C1569170qpM;
import X.C1569510qpu;
import X.C1570200qr1;
import X.C1572560qup;
import X.C1572910qvO;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1572950qvS;
import X.C1573300qw1;
import X.C1573400qwB;
import X.C1573440qwF;
import X.C1573630qwY;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C192F;
import X.C193I;
import X.C195J;
import X.C196Y;
import X.C21400218iD;
import X.C21401518iQ;
import X.C21426618mT;
import X.C21615119bm;
import X.C702902i0;
import X.C920003bv;
import X.C951690alQ;
import X.C951700alR;
import X.InterfaceC1564960qiZ;
import X.InterfaceC21422818lr;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import X.InterpolatorC836940Wld;
import X.ViewOnLayoutChangeListenerC1573250qvw;
import X.ViewOnLayoutChangeListenerC1573290qw0;
import Y.AObjectS144S0100000_4;
import Y.AObjectS168S0100000_31;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.lynx.card.api.AdLynxCardServiceProvider;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.lynx.SearchLynxButtonClickComponent;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AdMixCardComponent extends BaseLynxCardComponent {
    public final Lazy C1;
    public final Lazy H0;
    public final Lazy H1;
    public FeedItemFragmentVM K;
    public C951700alR L;
    public final AObjectS168S0100000_31 L0;
    public C1572560qup M;
    public C195J N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9171O;
    public final Lazy P;
    public final AObjectS168S0100000_31 P0;
    public final Lazy Q;
    public View R;
    public final List<AnimatorSet> S;
    public int T;
    public C1569150qpK U;
    public int V;
    public final AObjectS144S0100000_4 V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final ViewOnLayoutChangeListenerC1573250qvw f9172X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9173Y;
    public boolean Z;
    public final AObjectS168S0100000_31 b1;
    public final AObjectS168S0100000_31 g1;
    public final AObjectS168S0100000_31 p1;
    public final C702902i0 u1;
    public final AObjectS168S0100000_31 v1;
    public final AObjectS168S0100000_31 x1;
    public final ViewOnLayoutChangeListenerC1573290qw0 y1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.MixCard;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1573300qw1());
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.Q.getValue());
    }

    public final boolean LJJLJ() {
        return C193I.LJIIJJI(this.a.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.lynxcard.BaseLynxCardComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        LJJZ();
        this.W = false;
        AbstractC1573420qwD<C1566260qkf> abstractC1573420qwD = this.C;
        if (abstractC1573420qwD != null) {
            abstractC1573420qwD.LIZLLL();
        }
    }

    public final void onShowNativeAreaEvent() {
        View viewLJJLIIIJL = LJJLIIIJL();
        ((ArrayList) this.S).clear();
        View view = (View) this.f9171O.getValue();
        if (view != null) {
            ((ArrayList) this.S).add(LJJLL(view));
        }
        if (viewLJJLIIIJL != null) {
            ((ArrayList) this.S).add(LJJLL(viewLJJLIIIJL));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Object> qArchLiveData;
        super.LJJJJLI();
        C1573440qwF c1573440qwF = (C1573440qwF) this.H0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
        this.W = false;
        C1572910qvO c1572910qvO = this.A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.b) != null) {
            qArchLiveData.setValue(null);
        }
        LJJZ();
        this.V = 0;
        this.U = null;
        View view = (View) this.P.getValue();
        if (view != null) {
            view.removeOnLayoutChangeListener(this.y1);
        }
        View view2 = (View) this.E.getValue();
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(this.f9172X);
        }
    }

    public final void LJJZ() {
        C1673830tYA<Object> c1673830tYA;
        QArchLiveData<Object> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        EventBusWrapper.unregister(this);
        C1572910qvO c1572910qvO = this.A;
        if (c1572910qvO != null) {
            c1572910qvO.s.removeObserver(this.L0);
            c1572910qvO.f3440t.removeObserver(this.P0);
            c1572910qvO.p.removeObserver(this.V0);
            c1572910qvO.n.removeObserver(this.b1);
            c1572910qvO.z.removeObserver(this.u1);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.K;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u) != null) {
            qLiveData.removeObserver(this.g1);
        }
        C951700alR c951700alR = this.L;
        if (c951700alR != null && (qArchLiveData = c951700alR.c) != null) {
            qArchLiveData.removeObserver(this.p1);
        }
        C195J c195j = this.N;
        if (c195j != null && (c1673830tYA = c195j.e) != null) {
            c1673830tYA.removeObserver(this.x1);
        }
        this.L = null;
        this.K = null;
    }

    public final void onHideNativeAreaEvent() {
        QLiveData<Boolean> qLiveData;
        View viewLJJLIIIJL = LJJLIIIJL();
        ((ArrayList) this.S).clear();
        View view = (View) this.f9171O.getValue();
        if (view != null) {
            ((ArrayList) this.S).add(LJJLJLI(view));
        }
        if (viewLJJLIIIJL != null) {
            ((ArrayList) this.S).add(LJJLJLI(viewLJJLIIIJL));
        }
        LJJLIL(new int[2]);
        View view2 = (View) this.P.getValue();
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(this.y1);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.K;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u) != null) {
            qLiveData.removeObserver(this.g1);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.lynxcard.BaseLynxCardComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        String aid;
        String creativeIdStr;
        String logExtra;
        String string;
        String str;
        Fragment fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AbstractC1573420qwD<C1566260qkf> abstractC1573420qwD;
        Aweme awemeLJJLIIIJLJLI;
        C1572910qvO c1572910qvO;
        String strLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        C21426618mT.LIZ("面板样式", "判断需要显示面板");
        super.LJJIJLIJ();
        Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        String str2 = "";
        if (awemeLJJLIIIJLJLI2 == null || (aid = awemeLJJLIIIJLJLI2.getAid()) == null) {
            aid = "";
        }
        Aweme awemeLJJLIIIJLJLI3 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI3)) == null || (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Aweme awemeLJJLIIIJLJLI4 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI4)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        Aweme awemeLJJLIIIJLJLI5 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI5 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI5)) == null || (groupId = awemeRawAdLIZIZ.getGroupId()) == null || (string = groupId.toString()) == null) {
            string = "";
        }
        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
        if (iFeedAdTraceLogServiceLJ != null && (strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(aid)) != null) {
            str2 = strLIZIZ;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_bind", creativeIdStr, logExtra, string, str2, "card_mix"));
        if (LJJLJ()) {
            str = "search_feed";
        } else {
            str = "feed";
        }
        c1570200qr1LIZ.LJI = str;
        c1570200qr1LIZ.LIZLLL = 40001;
        c1570200qr1LIZ.LIZIZ();
        if (this.a.getFragment() != null && (awemeLJJLIIIJLJLI = LJJLIIIJLJLI()) != null && (c1572910qvO = this.A) != null) {
            c1572910qvO.a = RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdReward(awemeLJJLIIIJLJLI);
        }
        if (this.C == null && (fragment = this.a.getFragment()) != null) {
            this.C = AdLynxCardServiceProvider.LIZ();
            View viewLJJLIIJ = LJJLIIJ();
            if (viewLJJLIIJ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIJ, R.id.i1j)) != null && (abstractC1573420qwD = this.C) != null) {
                AbstractC1573430qwE.LIZ(abstractC1573420qwD, fragment, new ALambdaS305S0300000_31(this, fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 13));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1572910qvO c1572910qvO;
        FeedItemFragmentVM feedItemFragmentVM;
        C951700alR c951700alR;
        C1572560qup c1572560qup;
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<C192F> c1673830tYA2;
        QArchLiveData<Object> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            EventBusWrapper.register(this);
            C195J c195j = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.K = feedItemFragmentVM;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c951700alR = (C951700alR) viewModelProviderLIZ2.get(C951700alR.class);
            } else {
                c951700alR = null;
            }
            this.L = c951700alR;
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c1572560qup = (C1572560qup) viewModelProviderLIZ3.get(C1572560qup.class);
            } else {
                c1572560qup = null;
            }
            this.M = c1572560qup;
            ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ4 != null) {
                c195j = (C195J) viewModelProviderLIZ4.get(C195J.class);
            }
            this.N = c195j;
            C1572910qvO c1572910qvO2 = this.A;
            if (c1572910qvO2 != null) {
                c1572910qvO2.s.observe(fragment, this.L0);
                c1572910qvO2.f3440t.observe(fragment, this.P0);
                c1572910qvO2.p.observe(fragment, this.V0);
                c1572910qvO2.n.observe(fragment, this.b1);
                c1572910qvO2.z.observe(fragment, this.u1);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.K;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.u) != null) {
                qLiveData.observe(fragment, this.g1);
            }
            C951700alR c951700alR2 = this.L;
            if (c951700alR2 != null && (qArchLiveData = c951700alR2.c) != null) {
                qArchLiveData.observe(fragment, this.p1);
            }
            C195J c195j2 = this.N;
            if (c195j2 != null && (c1673830tYA2 = c195j2.a) != null) {
                c1673830tYA2.observe(fragment, this.v1, false);
            }
            C195J c195j3 = this.N;
            if (c195j3 != null && (c1673830tYA = c195j3.e) != null) {
                c1673830tYA.observe(fragment, this.x1, false);
            }
        }
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null && (c1572910qvO = this.A) != null) {
            c1572910qvO.a = RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdReward(awemeLJJLIIIJLJLI);
        }
        this.f9173Y = false;
        LJJLIL(new int[2]);
        View view = (View) this.P.getValue();
        if (view != null) {
            view.removeOnLayoutChangeListener(this.y1);
        }
        View view2 = (View) this.P.getValue();
        if (view2 != null) {
            view2.addOnLayoutChangeListener(this.y1);
        }
        C1572910qvO c1572910qvO3 = this.A;
        if (c1572910qvO3 != null) {
            c1572910qvO3.w = LJJLJ();
        }
        this.R = LJJLIIIJL();
        View view3 = (View) this.E.getValue();
        if (view3 != null) {
            view3.addOnLayoutChangeListener(this.f9172X);
        }
    }

    @Override // X.AbstractC1573270qvy, X.InterfaceC1573360qw7
    public final void LJJIIJZLJL(JSONObject params) {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI == null || (context = this.a.getContext()) == null) {
            return;
        }
        SplashAdServices.LJI().LIZJ(context, awemeLJJLIIIJLJLI, params);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        this.Z = false;
        C1572910qvO c1572910qvO = this.A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.v) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        this.Z = true;
        C1572910qvO c1572910qvO = this.A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.v) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvO;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1573440qwF c1573440qwF = (C1573440qwF) this.H0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        C1572910qvO c1572910qvO2 = this.A;
        if (c1572910qvO2 != null && (c1673830tYA = c1572910qvO2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvO = this.A) != null && (c1673830tYA2 = c1572910qvO.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        C1573440qwF c1573440qwF = (C1573440qwF) this.H0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
        C1572910qvO c1572910qvO = this.A;
        if (c1572910qvO == null) {
            return;
        }
        if (command.LIZ) {
            c1572910qvO.b.setValue(4);
        } else {
            c1572910qvO.c.setValue(3);
        }
    }

    public final void LJJLIL(int[] iArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJJLIIJ = LJJLIIJ();
        if (viewLJJLIIJ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJLIIJ, R.id.i1j)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(iArr[0], layoutParams2.topMargin, layoutParams2.rightMargin, iArr[1]);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.invalidate();
        }
    }

    @Subscribe
    public final void onAggregatedEvent(C1573400qwB c1573400qwB) {
        C1572910qvO c1572910qvO;
        QArchLiveData<Boolean> qArchLiveData;
        if (C1569510qpu.LIZJ(AwemeRawAdExtensions.LIZIZ(LJJLIIIJLJLI())) && (this.a.getContext() instanceof IMainActivity) && c1573400qwB != null && (c1572910qvO = this.A) != null && (qArchLiveData = c1572910qvO.C) != null) {
            qArchLiveData.setValue(Boolean.valueOf(c1573400qwB.LIZ));
        }
    }

    public static AnimatorSet LJJLL(final View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 15.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(460L);
        objectAnimatorOfFloat2.setDuration(460L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03ax
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                view.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        return animatorSet;
    }

    public final AnimatorSet LJJLJLI(final View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, 15.0f);
        objectAnimatorOfFloat.setDuration(460L);
        objectAnimatorOfFloat2.setDuration(460L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.04XG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(4);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        return animatorSet;
    }

    @Subscribe
    public final void onComplianceUserSelect(C1573630qwY params) {
        Aweme awemeLJJLIIIJLJLI;
        Context context;
        C1569150qpK c1569150qpK;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.Z || (awemeLJJLIIIJLJLI = LJJLIIIJLJLI()) == null || (context = this.a.getContext()) == null || (c1569150qpK = this.U) == null) {
            return;
        }
        int i = params.LIZ;
        this.V = i;
        if (i == 1 && params.LIZIZ == 45 && params.LIZJ == 1) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            String strLIZ = c1569150qpK.LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            iFeedRawAdLogServiceLJLLI.LJJIJIL(context, awemeLJJLIIIJLJLI, "click_call", "compliance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", strLIZ)));
            String strLIZ2 = c1569150qpK.LIZ();
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            iFeedRawAdLogServiceLJLLI.LJJLIIIJLJLI(context, awemeLJJLIIIJLJLI, "compliance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", str)));
            C196Y.LIZIZ.LJIILIIL(awemeLJJLIIIJLJLI, "button", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.02i0] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0qw0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0qvw] */
    public AdMixCardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f9171O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 332));
        this.P = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 334));
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(this, 333));
        this.S = new ArrayList();
        this.f9172X = new View.OnLayoutChangeListener() { // from class: X.0qvw
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                QArchLiveData<int[]> qArchLiveData;
                int[] iArr = new int[2];
                int height = 0;
                iArr[0] = -1;
                Aweme awemeLJJLIIIJLJLI = this.a.LJJLIIIJLJLI();
                if (awemeLJJLIIIJLJLI != null && AwemeRawAdExtensions.LJIIJ(awemeLJJLIIIJLJLI)) {
                    int iLJJLIIIJLLLLLLLZ = (int) (this.a.LJJLIIIJLLLLLLLZ() + i4);
                    View view2 = (View) this.a.H.getValue();
                    if (view2 != null) {
                        height = view2.getHeight();
                    }
                    iArr[1] = iLJJLIIIJLLLLLLLZ + height;
                } else {
                    iArr[1] = (int) (this.a.LJJLIIIJLLLLLLLZ() + i4);
                }
                C1572910qvO c1572910qvO = this.a.A;
                if (c1572910qvO != null && (qArchLiveData = c1572910qvO.e) != null) {
                    qArchLiveData.setValue(iArr);
                }
            }
        };
        this.Z = true;
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(this, provider, 59));
        this.L0 = new AObjectS168S0100000_31(this, 62);
        this.P0 = new AObjectS168S0100000_31(this, 66);
        this.V0 = new AObjectS144S0100000_4(this, 25);
        this.b1 = new AObjectS168S0100000_31(this, 63);
        this.g1 = new AObjectS168S0100000_31(this, 60);
        this.p1 = new AObjectS168S0100000_31(this, 61);
        this.u1 = new Observer() { // from class: X.02i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Float f = (Float) obj;
                AdMixCardComponent adMixCardComponent = this.a;
                Intrinsics.checkNotNull(f);
                float fFloatValue = f.floatValue();
                adMixCardComponent.getClass();
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIJJI(fFloatValue, fFloatValue);
            }
        };
        this.v1 = new AObjectS168S0100000_31(this, 65);
        this.x1 = new AObjectS168S0100000_31(this, 64);
        this.y1 = new View.OnLayoutChangeListener() { // from class: X.0qw0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int height;
                AdMixCardComponent adMixCardComponent = this.a;
                if (adMixCardComponent.T == 0 && adMixCardComponent.f9173Y) {
                    int[] iArr = new int[2];
                    if (view != null) {
                        height = view.getHeight();
                    } else {
                        height = 0;
                    }
                    iArr[1] = height;
                    this.a.LJJLIL(iArr);
                }
            }
        };
        this.C1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(provider, 635));
        this.H1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(provider, 634));
    }

    @Override // X.AbstractC1573270qvy, X.InterfaceC1573360qw7
    public final void LJ(C1569150qpK logModel) {
        Context context;
        QLiveData<VideoItemParams> qLiveData;
        Context context2;
        View rootView;
        String type;
        String type2;
        String type3;
        Map<String, CardStruct> cardInfos;
        QArchLiveData<Object> qArchLiveData;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI == null || (context = this.a.getContext()) == null) {
            return;
        }
        this.U = logModel;
        VideoItemParams value = null;
        View rootView2 = null;
        String type4 = null;
        value = null;
        if (Intrinsics.areEqual(logModel.LIZIZ(), "action") && C1567500qmf.LIZ(AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null) {
            C1572560qup c1572560qup = this.M;
            if (c1572560qup != null && (qArchLiveData = c1572560qup.a) != null) {
                qArchLiveData.setValue(null);
            }
            AdLynxCardManager.LIZ.getClass();
            AdLynxCardManager.LJIIIZ(logModel, awemeLJJLIIIJLJLI, context);
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        if (awemeRawAdLIZIZ != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && cardInfos.get(GeckoXAdapter.DEFAULT_BUCKET_ID) != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getType(), "dial") && this.V != 1) {
            IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
            String strLJII = logModel.LJII();
            C146D c146d = this.a;
            if (c146d != null) {
                rootView2 = c146d.getRootView();
            }
            String strLJJIJL = iAdOpenUtilsServiceLIZ.LJJIJL(rootView2, awemeLJJLIIIJLJLI, strLJII);
            AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
            C21615119bm c21615119bmLIZLLL = this.a.LIZLLL();
            InterfaceC1564960qiZ interfaceC1564960qiZLJ = this.a.LJ();
            adLynxCardManager.getClass();
            AdLynxCardManager.LJIIJJI(logModel, awemeLJJLIIIJLJLI, context, strLJJIJL, c21615119bmLIZLLL, interfaceC1564960qiZLJ, null);
            return;
        }
        if (LJJLJ()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
            if (awemeRawAdLIZIZ2 != null) {
                type = awemeRawAdLIZIZ2.getType();
            } else {
                type = null;
            }
            String str = "counsel";
            if (!Intrinsics.areEqual(type, "dial")) {
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
                if (awemeRawAdLIZIZ3 != null) {
                    type3 = awemeRawAdLIZIZ3.getType();
                } else {
                    type3 = null;
                }
                if (!Intrinsics.areEqual(type3, "counsel")) {
                    SearchLynxButtonClickComponent searchLynxButtonClickComponent = new SearchLynxButtonClickComponent(this.a);
                    C1569170qpM c1569170qpM = new C1569170qpM();
                    c1569170qpM.LJIIL(logModel.LJIIIIZZ());
                    c1569170qpM.LJIIJJI(logModel.LJII());
                    c1569170qpM.LJII(logModel.LIZ());
                    c1569170qpM.LJIIIZ(logModel.LJ());
                    c1569170qpM.LJIIJ(logModel.LJI());
                    c1569170qpM.LJIIIIZZ(logModel.LIZLLL());
                    searchLynxButtonClickComponent.LJJJZ(new C1566690qlM(c1569170qpM, 0));
                    return;
                }
            }
            String strLJII2 = logModel.LJII();
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
            if (awemeRawAdLIZIZ4 != null) {
                type2 = awemeRawAdLIZIZ4.getType();
            } else {
                type2 = null;
            }
            if (!Intrinsics.areEqual(type2, "counsel") || Intrinsics.areEqual(strLJII2, "blank")) {
                str = strLJII2;
            }
            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
            if (awemeRawAdLIZIZ5 != null) {
                type4 = awemeRawAdLIZIZ5.getType();
            }
            if (Intrinsics.areEqual(type4, "dial")) {
                IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                String strLIZ = logModel.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                iFeedRawAdLogServiceLJLLI.LJJLIIIJLJLI(context, awemeLJJLIIIJLJLI, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", strLIZ)));
            }
            C21400218iD.LIZJ();
            CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(awemeLJJLIIIJLJLI, str, "draw_ad"), context).execute();
            return;
        }
        Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI2 != null && (context2 = this.a.getContext()) != null) {
            IAdOpenUtilsService iAdOpenUtilsServiceLIZ2 = AdOpenUtilsService.LIZ();
            Aweme awemeLJJLIIIJLJLI3 = LJJLIIIJLJLI();
            String strLJII3 = logModel.LJII();
            C146D c146d2 = this.a;
            if (c146d2 != null) {
                rootView = c146d2.getRootView();
            } else {
                rootView = null;
            }
            AdLynxCardManager.LIZ.LJIIJ(logModel, awemeLJJLIIIJLJLI2, context2, iAdOpenUtilsServiceLIZ2.LJJIJL(rootView, awemeLJJLIIIJLJLI3, strLJII3), this.a.LIZLLL(), this.a.LJ());
        }
        String eventType = this.a.getEventType();
        FeedItemFragmentVM feedItemFragmentVM = this.K;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
            value = qLiveData.getValue();
        }
        C1678560tfn.LIZ("mp_click", awemeLJJLIIIJLJLI, eventType, value);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent.LJJJJI(java.lang.String):void");
    }

    public final void LJJZZI(C1572910qvO adMixCardVM, View view) {
        int height;
        int iLJ;
        int height2;
        int height3;
        Intrinsics.checkNotNullParameter(adMixCardVM, "adMixCardVM");
        if (view != null) {
            QArchLiveData<int[]> qArchLiveData = adMixCardVM.e;
            View view2 = (View) this.F.getValue();
            FragmentActivity activity = null;
            if (view2 != null && view2.getHeight() > 0 && view2.getVisibility() == 0) {
                height = (int) (view2.getHeight() + LJJLIIIJLLLLLLLZ());
            } else {
                height = 0;
            }
            int i = C14HE.LJIIL;
            if (C920003bv.LIZ.LJIIIIZZ) {
                iLJ = 0;
            } else {
                Fragment fragment = this.a.getFragment();
                if (fragment != null) {
                    activity = fragment.getActivity();
                }
                iLJ = C14HE.LJ(activity);
            }
            View view3 = (View) this.H.getValue();
            if (view3 != null) {
                height2 = view3.getHeight();
            } else {
                height2 = 0;
            }
            View view4 = (View) this.E.getValue();
            if (view4 != null) {
                height3 = view4.getHeight();
            } else {
                height3 = 0;
            }
            float fLJJLIIIJLLLLLLLZ = height + iLJ + LJJLIIIJLLLLLLLZ() + height3;
            Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
            if (awemeLJJLIIIJLJLI != null && AwemeRawAdExtensions.LJIIJ(awemeLJJLIIIJLJLI)) {
                fLJJLIIIJLLLLLLLZ += height2;
            }
            qArchLiveData.setValue(new int[]{-1, (int) fLJJLIIIJLLLLLLLZ});
        }
    }
}
