package com.ss.android.ugc.aweme.commercialize;

import X.AnonymousClass1939;
import X.AnonymousClass1955;
import X.C10VM;
import X.C1355280lGN;
import X.C146D;
import X.C1544500qBZ;
import X.C1558450qY4;
import X.C1564750qiE;
import X.C1565510qjS;
import X.C1566580qlB;
import X.C1566660qlJ;
import X.C1573410qwC;
import X.C1573440qwF;
import X.C1573610qwW;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C195J;
import X.C195O;
import X.C195Z;
import X.C21401518iQ;
import X.C21405218j1;
import X.C21426618mT;
import X.C951690alQ;
import X.InterfaceC21422818lr;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import X.RunnableC215218194j;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.AdV1CardComponent;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.client.AdQuickSlideServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageMaskLayer;
import com.ss.android.ugc.aweme.experiment.AdHalfWebPagePreloadDelayExperiment;
import com.ss.android.ugc.aweme.experiment.AdHalfWebPagePreloadThreshold;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS139S0101000_40;
import kotlin.jvm.internal.ALambdaS184S0101000_40;
import kotlin.jvm.internal.ALambdaS47S0000100_35;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class AdV1CardComponent extends BaseAdFeedComponent {
    public static final /* synthetic */ int K = 0;
    public RunnableC215218194j A;
    public final Handler B;
    public C10VM C;
    public AdHalfWebPageContainer D;
    public AdHalfWebPageMaskLayer E;
    public ViewGroup F;
    public C195J G;
    public String H;
    public final AObjectS181S0100000_44 I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9127J;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_V1_CARD;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.A = null;
        AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = this.E;
        if (adHalfWebPageMaskLayer != null) {
            adHalfWebPageMaskLayer.setVisibility(8);
        }
        this.D = null;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new FrameLayout[]{this.D, this.E});
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJLI();
        C1573440qwF c1573440qwF = (C1573440qwF) this.f9127J.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
        AdHalfWebPageContainer adHalfWebPageContainer = this.D;
        if (adHalfWebPageContainer != null) {
            adHalfWebPageContainer.LJ();
        }
        C10VM c10vm = this.C;
        if (c10vm != null) {
            ((AnonymousClass1955) c10vm).LJIIJJI();
        }
        this.C = null;
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.q) != null) {
            c1673830tYA.removeObserver(this.I);
        }
        this.A = null;
        this.H = "";
    }

    public final boolean LJJLIIIJL() {
        Long creativeId;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
        Long creativeId2 = null;
        if (awemeRawAdLIZIZ != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        C10VM c10vm = this.C;
        if (c10vm != null) {
            aweme = ((AnonymousClass1955) c10vm).LIZLLL;
        } else {
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            creativeId2 = awemeRawAdLIZIZ2.getCreativeId();
        }
        return !Intrinsics.areEqual(creativeId, creativeId2);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean zLJFF = CommerceService.LJIILLIIL().LJFF(this.a.getAweme());
        if (!zLJFF) {
            linkedHashSet.add(C21405218j1.LIZ(new ALambdaS47S0000100_35(C1566660qlJ.LIZ(this.a.getAweme()) * 1000, 3)));
        }
        if (CommonAdDataBaseUtils.LJJLIIIJJI(this.a.getAweme())) {
            C1573410qwC c1573410qwC = new C1573410qwC();
            c1573410qwC.LIZJ = new ALambdaS862S0100000_31(this, 309);
            linkedHashSet.add(c1573410qwC);
        }
        if (zLJFF) {
            C1573610qwW c1573610qwW = new C1573610qwW();
            c1573610qwW.LIZJ = AFLambdaS333S0000000_35.get$arr$(135);
            linkedHashSet.add(c1573610qwW);
        } else if (CommonAdDataBaseUtils.LJJLIIIJJI(this.a.getAweme())) {
            C1573610qwW c1573610qwW2 = new C1573610qwW();
            c1573610qwW2.LIZJ = new ALambdaS862S0100000_31(this, 310);
            linkedHashSet.add(c1573610qwW2);
            return linkedHashSet;
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        this.D = (AdHalfWebPageContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.zp);
        AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = (AdHalfWebPageMaskLayer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.b0s);
        this.E = adHalfWebPageMaskLayer;
        if (adHalfWebPageMaskLayer != null) {
            adHalfWebPageMaskLayer.setVisibility(8);
        }
        this.F = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4);
        C195J c195j = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null) {
            c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
        }
        this.G = c195j;
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AnonymousClass1939 anonymousClass1939LIZ;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.q) != null) {
            c1673830tYA.observe(fragment, this.I, false);
        }
        if (AwemeRawAdExtensions.LJIIJ(this.a.getAweme()) && (anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ()) != null && CommonAdDataBaseUtils.LJJLIIIJJIZ(this.a.getAweme())) {
            anonymousClass1939LIZ.LJJIJIIJIL(this.a.getAweme(), "3");
        }
    }

    public final boolean LJJLIIIJJIZ() {
        AdHalfWebPageContainer adHalfWebPageContainer;
        AdHalfWebPageMaskLayer adHalfWebPageMaskLayer;
        Aweme aweme;
        Fragment fragment;
        Object objCreateFailure;
        if ((this.C != null && !LJJLIIIJL()) || (adHalfWebPageContainer = this.D) == null || (adHalfWebPageMaskLayer = this.E) == null || (aweme = this.a.getAweme()) == null || (fragment = this.a.getFragment()) == null) {
            return false;
        }
        Object obj = null;
        try {
            Fragment fragment2 = this.a.getFragment();
            if (fragment2 != null) {
                objCreateFailure = fragment2.getParentFragmentManager();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.adv11", "inadhalwepagcon25", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        FragmentManager fragmentManager = (FragmentManager) obj;
        if (fragmentManager == null) {
            return false;
        }
        C21426618mT.LIZ("卡片", "初始化");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJI(AwemeRawAdExtensions.LIZIZ(aweme), AdFeedComponentEnum.AD_V1_CARD, 1);
        LJIJI(AwemeRawAdExtensions.LIZIZ(aweme));
        C195O context = AdCardServiceImpl.LIZ().provideAdHalfWebPageControllerBuilder().setContext(this.a.getContext());
        context.LIZ.LIZLLL = aweme;
        context.LIZIZ(adHalfWebPageContainer);
        AnonymousClass1955 anonymousClass1955 = context.LIZ;
        anonymousClass1955.LJI = adHalfWebPageMaskLayer;
        anonymousClass1955.LJIIIIZZ = fragmentManager;
        anonymousClass1955.LJIIIZ = this.F;
        anonymousClass1955.LJII = fragment;
        anonymousClass1955.LIZIZ = this;
        this.C = anonymousClass1955;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        LJJLIIJ(str);
    }

    @Subscribe
    public final void initTopPageEvent(CardStruct cardStruct) {
        C10VM c10vm = this.C;
        if (c10vm != null) {
            ((AnonymousClass1955) c10vm).LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        C1573440qwF c1573440qwF = (C1573440qwF) this.f9127J.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
        AdHalfWebPageContainer adHalfWebPageContainer = this.D;
        if (adHalfWebPageContainer != null) {
            adHalfWebPageContainer.setInCleanMode(command.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        C10VM c10vm = this.C;
        if (c10vm != null) {
            AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) c10vm;
            anonymousClass1955.LJJIIZ = false;
            if (!anonymousClass1955.LJJIFFI) {
                anonymousClass1955.LJIIJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        C10VM c10vm = this.C;
        if (c10vm != null) {
            AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) c10vm;
            anonymousClass1955.LJJIIZ = true;
            if (!anonymousClass1955.LJJIFFI) {
                anonymousClass1955.LJIIL();
            }
        }
    }

    @Subscribe
    public final void onFeedAdClickComplianceEvent(C1564750qiE event) {
        C10VM c10vm;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        int i = event.LIZIZ;
        if (CommonAdDataBaseUtils.LJIJ(aweme) != null && (c10vm = this.C) != null) {
            ((AnonymousClass1955) c10vm).LJIILL(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdV1CardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = provider.LJIIIIZZ(0, null);
        this.H = "";
        this.I = new AObjectS181S0100000_44(this, 69);
        this.f9127J = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 14));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        C195Z c195z;
        C195Z c195z2;
        super.LJJJJJ(str);
        C10VM c10vm = this.C;
        if (c10vm != null) {
            AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) c10vm;
            if (!anonymousClass1955.LJJIFFI) {
                AdHalfWebPageMaskLayer adHalfWebPageMaskLayer = anonymousClass1955.LJI;
                if (adHalfWebPageMaskLayer != null && adHalfWebPageMaskLayer.e && (c195z2 = adHalfWebPageMaskLayer.a) != null) {
                    c195z2.onShow();
                }
                AdHalfWebPageMaskLayer adHalfWebPageMaskLayer2 = anonymousClass1955.LJIILIIL;
                if (adHalfWebPageMaskLayer2 != null && adHalfWebPageMaskLayer2.e && (c195z = adHalfWebPageMaskLayer2.a) != null) {
                    c195z.onShow();
                }
            }
        }
        LJJLIIJ(str);
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        C1673830tYA<C1355280lGN> c1673830tYA;
        if (this.C == null || LJJLIIIJL()) {
            if (this.C == null || LJJLIIIJL()) {
                LJJLIIIJJIZ();
            }
            C10VM c10vm = this.C;
            if (c10vm != null) {
                ((AnonymousClass1955) c10vm).LJI();
            }
        }
        C195J c195j = this.G;
        if (c195j != null && (c1673830tYA = c195j.b) != null) {
            c1673830tYA.setValue(new C1355280lGN(0, str));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        QArchLiveData<String> qArchLiveData;
        C1573440qwF c1573440qwF = (C1573440qwF) this.f9127J.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        String.valueOf(C1566660qlJ.LIZ(this.a.getAweme()));
        C21426618mT.LIZ("卡片", "在视频播放N秒后，尝试展示卡片");
        Lazy lazy = ComponentTraceHelper.LIZ;
        String aid = null;
        ComponentTraceHelper.LJFF(this.a.getAweme(), AdFeedComponentEnum.AD_V1_CARD, 6, null);
        LJJLIIIJLLLLLLLZ("passive_show");
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (qArchLiveData = adFeedUIControlVM.k) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            qArchLiveData.postValue(aid);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.194j] */
    public final void LJJLIIIJLJLI(int i) {
        long jIntValue;
        RunnableC215218194j runnableC215218194j = this.A;
        if (runnableC215218194j != null) {
            QmiHandler.removeCallbacks2(this.B, runnableC215218194j);
        }
        this.A = new Runnable() { // from class: X.194j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdV1CardComponent adV1CardComponent = this.a;
                if (adV1CardComponent.C == null || adV1CardComponent.LJJLIIIJL()) {
                    adV1CardComponent.LJJLIIIJJIZ();
                }
                C10VM c10vm = adV1CardComponent.C;
                if (c10vm != null) {
                    ((AnonymousClass1955) c10vm).LJI();
                }
            }
        };
        if (!LJJLIIIJJIZ()) {
            return;
        }
        if (i * 1000 <= ((Number) AdHalfWebPagePreloadThreshold.LIZ.getValue()).intValue()) {
            jIntValue = ((Number) AdHalfWebPagePreloadDelayExperiment.LIZ.getValue()).intValue() / 10;
        } else {
            jIntValue = ((Number) AdHalfWebPagePreloadDelayExperiment.LIZ.getValue()).intValue();
        }
        Handler handler = this.B;
        RunnableC215218194j runnableC215218194j2 = this.A;
        Intrinsics.checkNotNull(runnableC215218194j2);
        handler.postDelayed(runnableC215218194j2, jIntValue);
    }

    public final void LJJLIIJ(String str) {
        Aweme aweme;
        IAdQuickSlideService iAdQuickSlideServiceLJ;
        if (Intrinsics.areEqual(this.H, str)) {
            return;
        }
        if (str == null) {
            str = "";
        }
        this.H = str;
        if (CommerceService.LJIILLIIL().LJFF(this.a.getAweme()) || (aweme = this.a.getAweme()) == null) {
            return;
        }
        int iLIZ = C1566660qlJ.LIZ(aweme);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdQuickSlideService.class, false);
        if (serviceFromMap != null) {
            iAdQuickSlideServiceLJ = (IAdQuickSlideService) serviceFromMap;
        } else {
            iAdQuickSlideServiceLJ = AdQuickSlideServiceImpl.LJ();
        }
        if (iAdQuickSlideServiceLJ != null && iAdQuickSlideServiceLJ.LIZ()) {
            iAdQuickSlideServiceLJ.LIZIZ(aweme, new ALambdaS139S0101000_40(this, iLIZ, 1), new ALambdaS184S0101000_40(this, iLIZ, 1));
            return;
        }
        LJJLIIIJLJLI(iLIZ);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", "preload");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, "base");
        iAppLogDepend.onEventV3Map("ad_quick_slide_card_preload", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAdCardStatusEvent(X.C1567880qnH r10) {
        /*
            r9 = this;
            if (r10 != 0) goto L3
            return
        L3:
            X.146D r0 = r9.a
            android.content.Context r0 = r0.getContext()
            int r1 = r10.LJFF
            int r0 = r0.hashCode()
            if (r1 == r0) goto L12
            return
        L12:
            X.146D r0 = r9.a
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r0.getAweme()
            if (r8 != 0) goto L1b
            return
        L1b:
            int r7 = X.C1566660qlJ.LIZ(r8)
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r0 = r9.d
            r5 = 0
            if (r0 == 0) goto L66
            java.lang.String r1 = r8.getAid()
            X.18UZ r0 = r0.C
            if (r0 == 0) goto L66
            X.0UZd r0 = r0.b1(r1)
            if (r0 == 0) goto L66
            long r3 = r0.LIZIZ
        L35:
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r1 = r9.d
            if (r1 == 0) goto L64
            int r2 = r1.B
            java.lang.String r0 = r8.getAid()
            X.0tZk r0 = r1.Zk1(r0)
            if (r0 == 0) goto L47
            long r5 = r0.LIZJ
        L47:
            X.0Y1L r0 = X.C0Y1L.LIZIZ()
            boolean r0 = r0.LJII
            if (r0 == 0) goto L63
            int r1 = r10.LIZ
            r0 = 1
            if (r1 != r0) goto L63
            long r0 = (long) r2
            long r3 = r3 * r0
            long r3 = r3 + r5
            int r0 = r7 * 1000
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L63
            java.lang.String r0 = "active_show"
            r9.LJJLIIIJLLLLLLLZ(r0)
        L63:
            return
        L64:
            r2 = 0
            goto L47
        L66:
            r3 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.AdV1CardComponent.onAdCardStatusEvent(X.0qnH):void");
    }

    @Subscribe
    public final void onEvent(C1558450qY4 c1558450qY4) {
        C10VM c10vm;
        if (c1558450qY4 == null) {
            return;
        }
        if (c1558450qY4.LIZLLL != this.a.getContext().hashCode()) {
            return;
        }
        int i = c1558450qY4.LIZJ;
        if (i != 1) {
            if (i == 2 && (c10vm = this.C) != null) {
                ((AnonymousClass1955) c10vm).LJFF(c1558450qY4.LIZIZ, c1558450qY4.LIZ);
                return;
            }
            return;
        }
        C10VM c10vm2 = this.C;
        if (c10vm2 != null) {
            ((AnonymousClass1955) c10vm2).LJ(c1558450qY4.LIZIZ, c1558450qY4.LIZ);
        }
        C10VM c10vm3 = this.C;
        if (c10vm3 == null) {
            return;
        }
        AnonymousClass1955 anonymousClass1955 = (AnonymousClass1955) c10vm3;
        anonymousClass1955.LJIIJ.setCloseButtonOffsetTop(UnitUtils.csspx2px(anonymousClass1955.LIZJ, c1558450qY4.LJ));
    }

    @Subscribe
    public final void onFeedAdClickFormEvent(C1566580qlB feedAdClickFormEvent) {
        Intrinsics.checkNotNullParameter(feedAdClickFormEvent, "feedAdClickFormEvent");
        Aweme aweme = feedAdClickFormEvent.LIZ;
        int i = feedAdClickFormEvent.LIZIZ;
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
        if (cardStructLJIJJ != null && cardStructLJIJJ.getCardType() == 1) {
            if (i != 2 && i != 45) {
                switch (i) {
                }
                return;
            }
            C10VM c10vm = this.C;
            if (c10vm == null) {
                return;
            }
            ((AnonymousClass1955) c10vm).LIZ();
            return;
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        Context context = this.a.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            fragment.getParentFragmentManager();
        }
        iAdOpenUtilsServiceLIZ.LJJIIZ(activity, aweme, i);
    }

    @Subscribe
    public final void onFeedAdClickCouponEvent(C1565510qjS feedAdClickCouponEvent) {
        C10VM c10vm;
        Intrinsics.checkNotNullParameter(feedAdClickCouponEvent, "feedAdClickCouponEvent");
        Aweme aweme = feedAdClickCouponEvent.LIZ;
        int i = feedAdClickCouponEvent.LIZIZ;
        if ((CommonAdDataBaseUtils.LJIIZILJ(aweme) != null || CommonAdDataBaseUtils.LJIJ(aweme) != null) && Arrays.asList(2, 6, 3, 17, 25, 8, 45, 67, 69, 68).contains(Integer.valueOf(i)) && (c10vm = this.C) != null) {
            ((AnonymousClass1955) c10vm).LJIILL(i);
        }
    }
}
