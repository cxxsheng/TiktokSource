package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard;

import X.C146D;
import X.C1566270qkg;
import X.C1567820qnB;
import X.C1569150qpK;
import X.C1569330qpc;
import X.C1569350qpe;
import X.C1572910qvO;
import X.C1572950qvS;
import X.C1573140qvl;
import X.C1573240qvv;
import X.C1573300qw1;
import X.C1673830tYA;
import X.InterfaceC1573350qw6;
import X.InterfaceC1573360qw7;
import X.InterfaceC1673490tXc;
import X.InterfaceC21422818lr;
import X.InterfaceC951730alU;
import Y.AObjectS168S0100000_31;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdFullScreenCardMigratorController extends BaseMixCardMigratorController {
    public final RelativeLayout H0;
    public String S;
    public final ComponentShowManager T;
    public final Lazy U;
    public C1573240qvv V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9163X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9164Y;
    public InterfaceC1573350qw6 Z;

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final String LJJLJ() {
        return "AD_FULL_SCREEN_CARD_LOKI";
    }

    @Override // X.AbstractC1673700tXx
    public final String LJJJLZIJ() {
        return AdFeedComponentEnum.FullScreenCard.toString();
    }

    @Override // X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1573300qw1());
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.onUnBind();
        }
        this.T.LIZIZ();
    }

    public final void LJLILLLLZI() {
        C1573240qvv c1573240qvv = this.V;
        if (c1573240qvv != null) {
            c1573240qvv.LIZ();
        }
        CommercializeFeedDependImpl.LJFF().LJIJJ(false);
        C1573240qvv c1573240qvv2 = this.V;
        if (c1573240qvv2 != null) {
            c1573240qvv2.LJIIIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        InterfaceC1573350qw6 c1569330qpc;
        AwemeSplashInfo splashInfo;
        super.LJJIJLIJ();
        C146D c146d = this.a;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c146d.getAweme());
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && splashInfo.isPendant) {
            c1569330qpc = new C1569350qpe(c146d);
        } else {
            c1569330qpc = new C1569330qpc(c146d);
        }
        this.Z = c1569330qpc;
        c1569330qpc.onBind();
        this.T.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1567820qnB c1567820qnB;
        EventBusWrapper.register(this);
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1567820qnB = (C1567820qnB) this.f9167J.getValue()) != null) {
            c1567820qnB.b.observe(fragment, this.f9163X, false);
            c1567820qnB.c.observe(fragment, this.f9164Y, false);
        }
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        C1567820qnB c1567820qnB = (C1567820qnB) this.f9167J.getValue();
        if (c1567820qnB != null) {
            c1567820qnB.b.removeObserver(this.f9163X);
            c1567820qnB.c.removeObserver(this.f9164Y);
        }
        LJLILLLLZI();
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
        if (interfaceC1573350qw6 != null) {
            interfaceC1573350qw6.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final int LJJLJLI() {
        if (Intrinsics.areEqual(this.S, "bottom_anchor")) {
            RelativeLayout relativeLayout = this.H0;
            if (relativeLayout != null && Integer.valueOf(relativeLayout.getHeight()) != null) {
                return UIUtils.INSTANCE.px2dip(this.a.getContext(), this.H0.getHeight());
            }
            return super.LJJLJLI();
        }
        return super.LJJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final int LJJLL() {
        if (Intrinsics.areEqual(this.S, "bottom_anchor")) {
            RelativeLayout relativeLayout = this.H0;
            if (relativeLayout != null && Integer.valueOf(relativeLayout.getWidth()) != null) {
                return UIUtils.INSTANCE.px2dip(this.a.getContext(), this.H0.getWidth());
            }
            return super.LJJLL();
        }
        return super.LJJLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final Integer LJJZZIII() {
        List<AdLynxContainerModel> adLynxContainerModel;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZLLL = AdLynxCardManager.LIZLLL(adLynxContainerModel);
        if (adLynxContainerModelLIZLLL == null) {
            return null;
        }
        return Integer.valueOf(Math.max(adLynxContainerModelLIZLLL.getShowButtonSeconds(), 5));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final C1566270qkg LJLIIIL() {
        AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
        Aweme aweme = this.a.getAweme();
        Fragment fragment = this.a.getFragment();
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
        AdFullScreenCardMigratorController$transformModel$1 adFullScreenCardMigratorController$transformModel$1 = new AdFullScreenCardMigratorController$transformModel$1(this);
        adLynxCardManager.getClass();
        return AdLynxCardManager.LJIIZILJ(aweme, fragment, 23, "icon", null, false, interfaceC1573350qw6, 0, adFullScreenCardMigratorController$transformModel$1);
    }

    public final void LJLIL() {
        if (this.V == null) {
            this.V = new C1573240qvv(this.a.getFragment(), new ALambdaS860S0100000_29(this, 226));
        }
        C1573240qvv c1573240qvv = this.V;
        if (c1573240qvv != null) {
            c1573240qvv.LJIIIZ = true;
        }
        CommercializeFeedDependImpl.LJFF().LJIJJ(true);
        C1573240qvv c1573240qvv2 = this.V;
        if (c1573240qvv2 != null) {
            c1573240qvv2.LIZIZ();
        }
        C1573240qvv c1573240qvv3 = this.V;
        if (c1573240qvv3 != null) {
            c1573240qvv3.LJII = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final LokiLayoutParams LJJZZI() {
        List<AdLynxContainerModel> adLynxContainerModel;
        String str;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJJLIL());
        if (awemeRawAdLIZIZ != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZLLL = AdLynxCardManager.LIZLLL(adLynxContainerModel);
        if (adLynxContainerModelLIZLLL != null && adLynxContainerModelLIZLLL.getZIndexType() == 2) {
            str = "default";
        } else {
            str = "bottom_anchor";
        }
        this.S = str;
        return new LokiLayoutParams(str, null, null, Boolean.FALSE, null, null, null, "left_container", null, null, null, null, 0, 0, 0, 0, 0, 0, "", null, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        if (this.W) {
            LJLILLLLZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final void LJJLIIIJLLLLLLLZ(JSONObject params) {
        InterfaceC1573360qw7 interfaceC1573360qw7;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
        if ((interfaceC1573350qw6 instanceof InterfaceC1573360qw7) && (interfaceC1573360qw7 = (InterfaceC1573360qw7) interfaceC1573350qw6) != null) {
            interfaceC1573360qw7.LJJIIJZLJL(params);
        }
    }

    @Override // X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvO;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1572910qvO c1572910qvO2 = (C1572910qvO) this.U.getValue();
        if (c1572910qvO2 != null && (c1673830tYA = c1572910qvO2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvO = (C1572910qvO) this.U.getValue()) != null && (c1673830tYA2 = c1572910qvO.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1572910qvO c1572910qvO = (C1572910qvO) this.U.getValue();
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("viewAppeared", null));
        }
        if (this.W) {
            LJLIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final void LJJLIIIJL(C1573140qvl jsbEvent) {
        C1569150qpK c1569150qpK;
        InterfaceC1573360qw7 interfaceC1573360qw7;
        Intrinsics.checkNotNullParameter(jsbEvent, "jsbEvent");
        jsbEvent.getClass();
        if (Intrinsics.areEqual(jsbEvent.LIZIZ, "AD_FULL_SCREEN_CARD_LOKI")) {
            Object obj = jsbEvent.LIZ;
            if ((obj instanceof C1569150qpK) && (c1569150qpK = (C1569150qpK) obj) != null) {
                InterfaceC1573350qw6 interfaceC1573350qw6 = this.Z;
                if ((interfaceC1573350qw6 instanceof InterfaceC1573360qw7) && (interfaceC1573360qw7 = (InterfaceC1573360qw7) interfaceC1573350qw6) != null) {
                    interfaceC1573360qw7.LJ(c1569150qpK);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFullScreenCardMigratorController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.S = "";
        this.T = new ComponentShowManager(provider, this, CommonFeedComponentEnum.LokiComponent);
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 317));
        this.f9163X = new AObjectS168S0100000_31(this, 49);
        this.f9164Y = new AObjectS168S0100000_31(this, 48);
        this.H0 = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id.p1u);
    }
}
