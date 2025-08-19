package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.AbstractC1573270qvy;
import X.AbstractC1573420qwD;
import X.AbstractC1573430qwE;
import X.C146D;
import X.C1566260qkf;
import X.C1567550qmk;
import X.C1569150qpK;
import X.C1569330qpc;
import X.C1569350qpe;
import X.C1572910qvO;
import X.C1572950qvS;
import X.C1573240qvv;
import X.C1573300qw1;
import X.C1673830tYA;
import X.C21629519e6;
import X.C501040Je7;
import X.C951690alQ;
import X.C959500ay1;
import X.InterfaceC1573350qw6;
import X.InterfaceC1573360qw7;
import X.InterfaceC21422818lr;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import Y.AObjectS168S0100000_31;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.lynx.AdMixCardFallbackOptAB;
import com.ss.android.ugc.aweme.ad.lynx.card.api.AdLynxCardServiceProvider;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS964S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdFullScreenCardComponent extends AbstractC1573270qvy {
    public AbstractC1573420qwD<C1566260qkf> A;
    public C1572910qvO B;
    public final AObjectS168S0100000_31 C;
    public final AObjectS168S0100000_31 D;
    public boolean E;
    public final AObjectS168S0100000_31 F;
    public C1573240qvv G;
    public InterfaceC1573350qw6 H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9170J;
    public final Lazy K;
    public final Lazy L;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FullScreenCard;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1573300qw1());
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.H;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.onUnBind();
        }
    }

    public final void LJJLIIIJLJLI() {
        C1573240qvv c1573240qvv = this.G;
        if (c1573240qvv != null) {
            c1573240qvv.LIZ();
        }
        CommercializeFeedDependImpl.LJFF().LJIJJ(false);
        C1573240qvv c1573240qvv2 = this.G;
        if (c1573240qvv2 != null) {
            c1573240qvv2.LJIIIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        C1572910qvO c1572910qvO = this.B;
        if (c1572910qvO != null) {
            c1572910qvO.s.removeObserver(this.C);
            c1572910qvO.f3440t.removeObserver(this.D);
            c1572910qvO.A.removeObserver(this.F);
        }
        LJJLIIIJLJLI();
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.H;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.LIZJ();
        }
    }

    public final void LJJLIIIJL() {
        if (this.G == null) {
            this.G = new C1573240qvv(this.a.getFragment(), new ALambdaS860S0100000_29(this, 227));
        }
        C1573240qvv c1573240qvv = this.G;
        if (c1573240qvv != null) {
            c1573240qvv.LJIIIZ = true;
        }
        CommercializeFeedDependImpl.LJFF().LJIJJ(true);
        C1573240qvv c1573240qvv2 = this.G;
        if (c1573240qvv2 != null) {
            c1573240qvv2.LIZIZ();
        }
        C1573240qvv c1573240qvv3 = this.G;
        if (c1573240qvv3 != null) {
            c1573240qvv3.LJII = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1572910qvO c1572910qvO;
        AdHintData adHintData;
        View rootView;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
        } else {
            c1572910qvO = null;
        }
        this.B = c1572910qvO;
        if (c1572910qvO != null) {
            c1572910qvO.s.observe(fragment, this.C);
            c1572910qvO.f3440t.observe(fragment, this.D);
            c1572910qvO.A.observe(fragment, this.F);
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adHintData = awemeRawAdLIZIZ.getAdHintData();
        } else {
            adHintData = null;
        }
        if ((C21629519e6.LJJLL(aweme) || adHintData != null) && (rootView = this.a.getRootView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ijz);
        }
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.H;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        List<AdLynxContainerModel> adLynxContainerModel;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1573350qw6 c1569330qpc;
        AwemeSplashInfo splashInfo;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZLLL = AdLynxCardManager.LIZLLL(adLynxContainerModel);
        if (adLynxContainerModelLIZLLL == null) {
            return;
        }
        if (this.A == null) {
            this.A = AdLynxCardServiceProvider.LIZ();
        }
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        if (adLynxContainerModelLIZLLL.getZIndexType() == 2) {
            i = R.id.i1j;
        } else {
            i = R.id.y7;
        }
        View rootView = this.a.getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, i)) != null) {
            AbstractC1573420qwD<C1566260qkf> abstractC1573420qwD = this.A;
            if (abstractC1573420qwD != null) {
                AbstractC1573430qwE.LIZ(abstractC1573420qwD, fragment, new ALambdaS305S0300000_31(this, fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 12));
            }
            C146D c146d = this.a;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(c146d.getAweme());
            if (awemeRawAdLIZIZ2 != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null && splashInfo.isPendant) {
                c1569330qpc = new C1569350qpe(c146d);
            } else {
                c1569330qpc = new C1569330qpc(c146d);
            }
            this.H = c1569330qpc;
            c1569330qpc.onBind();
        }
    }

    @Override // X.AbstractC1573270qvy, X.InterfaceC1573360qw7
    public final void LJ(C1569150qpK logModel) {
        InterfaceC1573360qw7 interfaceC1573360qw7;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.H;
        if ((interfaceC1573350qw6 instanceof InterfaceC1573360qw7) && (interfaceC1573360qw7 = (InterfaceC1573360qw7) interfaceC1573350qw6) != null) {
            interfaceC1573360qw7.LJ(logModel);
        }
    }

    @Override // X.AbstractC1573270qvy, X.InterfaceC1573360qw7
    public final void LJJIIJZLJL(JSONObject params) {
        InterfaceC1573360qw7 interfaceC1573360qw7;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.H;
        if ((interfaceC1573350qw6 instanceof InterfaceC1573360qw7) && (interfaceC1573360qw7 = (InterfaceC1573360qw7) interfaceC1573350qw6) != null) {
            interfaceC1573360qw7.LJJIIJZLJL(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1572910qvO c1572910qvO = this.B;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("viewDisappeared", null));
        }
        if (this.E) {
            LJJLIIIJLJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1572910qvO c1572910qvO = this.B;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("viewAppeared", null));
        }
        if (this.E) {
            LJJLIIIJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvO;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1572910qvO c1572910qvO2 = this.B;
        if (c1572910qvO2 != null && (c1673830tYA = c1572910qvO2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvO = this.B) != null && (c1673830tYA2 = c1572910qvO.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFullScreenCardComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = new AObjectS168S0100000_31(this, 57);
        this.D = new AObjectS168S0100000_31(this, 59);
        this.F = new AObjectS168S0100000_31(this, 58);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f9170J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(provider, 633));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(provider, 140));
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(provider, 331));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1572910qvO c1572910qvO;
        AdLynxContainerModel adLynxContainerModelLIZ;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (c1572910qvO = this.B) != null && (adLynxContainerModelLIZ = C1567550qmk.LIZ(awemeRawAdLIZIZ.getAdLynxContainerModel())) != null) {
            C501040Je7 c501040Je7 = new C501040Je7(str, 1000 * Math.max(adLynxContainerModelLIZ.getShowButtonSeconds() + ((C959500ay1) AdMixCardFallbackOptAB.LIZIZ.getValue()).LIZIZ(), 3), 0, new ALambdaS964S0100000_27(c1572910qvO, 1), null, 20);
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null) {
                adFeedPlayerVM.Yk1(c501040Je7, true);
            }
        }
    }
}
