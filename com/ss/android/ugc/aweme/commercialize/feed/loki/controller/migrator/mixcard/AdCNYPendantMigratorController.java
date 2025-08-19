package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard;

import X.C146D;
import X.C1566270qkg;
import X.C1569150qpK;
import X.C1570200qr1;
import X.C1572520qul;
import X.C1572910qvO;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1572950qvS;
import X.C1573140qvl;
import X.C1573300qw1;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C21401518iQ;
import X.C951690alQ;
import X.InterfaceC1673490tXc;
import X.InterfaceC21422818lr;
import X.InterfaceC951730alU;
import X.RunnableC1573330qw4;
import Y.AObjectS157S0100000_19;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CNYUtils;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdCNYPendantMigratorController extends BaseMixCardMigratorController {
    public final AObjectS157S0100000_19 H0;
    public final RunnableC1573330qw4 L0;
    public final AObjectS168S0100000_31 P0;
    public final ComponentShowManager S;
    public final Lazy T;
    public C1572520qul U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9161X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9162Y;
    public final AObjectS168S0100000_31 Z;

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final String LJJLJ() {
        return "AD_CNY_PENDANT_LOKI";
    }

    @Override // X.AbstractC1673700tXx
    public final String LJJJLZIJ() {
        return AdFeedComponentEnum.CNYPendant.toString();
    }

    @Override // X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C1573300qw1());
        return linkedHashSet;
    }

    public final C1572910qvO LJLIL() {
        return (C1572910qvO) this.T.getValue();
    }

    public final boolean LJLJI() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return AdLynxCardManager.LJIILIIL(awemeRawAdLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJJJL();
        C1572910qvO c1572910qvOLJLIL = LJLIL();
        if (c1572910qvOLJLIL != null) {
            c1572910qvOLJLIL.u.removeObserver(this.H0);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
            c1673830tYA2.removeObserver(this.P0);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
            c1673830tYA.removeObserver(this.Z);
        }
        this.S.LIZIZ();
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
        AdLynxContainerModel adLynxContainerModelLJFF = AdLynxCardManager.LJFF(adLynxContainerModel);
        if (adLynxContainerModelLJFF == null) {
            return null;
        }
        return Integer.valueOf(Math.max(adLynxContainerModelLJFF.getShowButtonSeconds(), 5));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final C1566270qkg LJLIIIL() {
        AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
        Aweme aweme = this.a.getAweme();
        Fragment fragment = this.a.getFragment();
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("trigger_method", "turn"));
        adLynxCardManager.getClass();
        return AdLynxCardManager.LJIIZILJ(aweme, fragment, 15, "timer_card", mapMutableMapOf, false, null, 0, null);
    }

    public final void LJLJL() {
        Fragment fragment;
        ViewModelProvider viewModelProviderLIZ;
        C1572520qul c1572520qul;
        QArchLiveData<Boolean> qArchLiveData;
        if (!this.f9162Y && (fragment = this.a.getFragment()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class)) != null && (qArchLiveData = c1572520qul.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1572520qul c1572520qul = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572520qul = (C1572520qul) viewModelProviderLIZ.get(C1572520qul.class);
            }
            this.U = c1572520qul;
            C1572910qvO c1572910qvOLJLIL = LJLIL();
            if (c1572910qvOLJLIL != null) {
                c1572910qvOLJLIL.u.observe(fragment, this.H0);
            }
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.p) != null) {
                c1673830tYA2.observe(fragment, this.P0, false);
            }
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.l) != null) {
                c1673830tYA.observe(fragment, this.Z, false);
            }
        }
        this.S.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        boolean z;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        QArchLiveData<Object> qArchLiveData;
        EventBusWrapper.register(this);
        if (LJLJI()) {
            C1572910qvO c1572910qvOLJLIL = LJLIL();
            if (c1572910qvOLJLIL != null && (qArchLiveData = c1572910qvOLJLIL.c) != null) {
                qArchLiveData.setValue(3);
            }
            LJLJJI("adtrace_try_show", null);
        }
        if (CommonAdDataBaseUtils.LJJJ(this.a.getAweme()) && ((awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.a.getAweme())) == null || !awemeSplashInfoLJIILLIIL.isStartShow())) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.W;
        if (!z && !z2) {
            LJLILLLLZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        Integer value;
        QArchLiveData<Integer> qArchLiveData3;
        Integer value2;
        super.LJJJJLI();
        if (LJLJI()) {
            C1572910qvO c1572910qvOLJLIL = LJLIL();
            if (c1572910qvOLJLIL != null && (qArchLiveData2 = c1572910qvOLJLIL.l) != null && (value = qArchLiveData2.getValue()) != null && value.intValue() == 1) {
                C1572910qvO c1572910qvOLJLIL2 = LJLIL();
                if (c1572910qvOLJLIL2 == null || (qArchLiveData3 = c1572910qvOLJLIL2.k) == null || (value2 = qArchLiveData3.getValue()) == null || value2.intValue() != 0) {
                    LJLJJLL("app_tech_problem");
                }
            } else {
                LJLJJLL("load_timeout");
            }
            C1572910qvO c1572910qvOLJLIL3 = LJLIL();
            if (c1572910qvOLJLIL3 != null && (qArchLiveData = c1572910qvOLJLIL3.j) != null) {
                qArchLiveData.setValue(null);
            }
        }
        this.W = false;
        this.f9161X = false;
        this.f9162Y = false;
        this.V = false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final LokiLayoutParams LJJZZI() {
        return new LokiLayoutParams("default", Integer.valueOf(UIUtils.px2dip(this.a.getContext(), ScreenUtils.INSTANCE.getScreenWidth(this.a.getContext()) - UIUtils.dip2Px(this.a.getContext(), 107.0f))), null, Boolean.FALSE, null, null, "left_container", null, null, null, null, null, 12, null, null, -12, 0, 0, "", null, null);
    }

    public final void LJLILLLLZI() {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        AdLynxContainerModel adLynxContainerModelLJII;
        int showButtonSeconds;
        AwemeRawAd awemeRawAdLIZIZ2;
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        if (LJLJI()) {
            C1572910qvO c1572910qvOLJLIL = LJLIL();
            if (c1572910qvOLJLIL != null && (qArchLiveData = c1572910qvOLJLIL.i) != null) {
                qArchLiveData.setValue(null);
                return;
            }
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || LJLJI()) {
            return;
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            adLynxContainerModel = awemeRawAdLIZIZ2.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (AdLynxCardManager.LJII(adLynxContainerModel) == null || (adLynxContainerModelLJII = AdLynxCardManager.LJII(awemeRawAdLIZIZ.getAdLynxContainerModel())) == null || (showButtonSeconds = adLynxContainerModelLJII.getShowButtonSeconds()) <= 0) {
            return;
        }
        this.a.LJIIIIZZ(0, null).postDelayed(this.L0, showButtonSeconds * 1000);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        this.f9162Y = command.LIZ;
    }

    @Override // X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvOLJLIL;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1572910qvO c1572910qvOLJLIL2 = LJLIL();
        if (c1572910qvOLJLIL2 != null && (c1673830tYA = c1572910qvOLJLIL2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvOLJLIL = LJLIL()) != null && (c1673830tYA2 = c1572910qvOLJLIL.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        QArchLiveData<Boolean> qArchLiveData;
        C1572910qvO c1572910qvOLJLIL;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        if (LJLJI() && (c1572910qvOLJLIL = LJLIL()) != null && (qArchLiveData2 = c1572910qvOLJLIL.h) != null) {
            qArchLiveData2.setValue(new Pair<>("foldContent", null));
        }
        C1572520qul c1572520qul = this.U;
        if (c1572520qul != null && (qArchLiveData = c1572520qul.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        this.f9161X = true;
    }

    public final void LJLJJLL(String str) {
        if (this.V) {
            return;
        }
        this.V = true;
        LJLJJL("timer_card", "othershow_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", str)));
        LJLJJI("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final void LJJLIIIJL(C1573140qvl jsbEvent) {
        C1569150qpK c1569150qpK;
        Context context;
        Intrinsics.checkNotNullParameter(jsbEvent, "jsbEvent");
        jsbEvent.getClass();
        if (Intrinsics.areEqual(jsbEvent.LIZIZ, "AD_CNY_PENDANT_LOKI")) {
            Object obj = jsbEvent.LIZ;
            if ((obj instanceof C1569150qpK) && (c1569150qpK = (C1569150qpK) obj) != null) {
                if (c1569150qpK.LJFF() == 2) {
                    LJLJL();
                    return;
                }
                View rootView = this.a.getRootView();
                if (rootView != null && (context = rootView.getContext()) != null) {
                    CNYUtils.LIZ(context, this.a.getAweme(), false);
                }
                String strLJII = c1569150qpK.LJII();
                if (strLJII == null) {
                    strLJII = "null";
                }
                Aweme aweme = this.a.getAweme();
                if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
                    return;
                }
                LJLJJL(strLJII, "click", null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0qw4] */
    public AdCNYPendantMigratorController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.S = new ComponentShowManager(provider, this, CommonFeedComponentEnum.LokiComponent);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 316));
        this.Z = new AObjectS168S0100000_31(this, 47);
        this.H0 = new AObjectS157S0100000_19(this, 43);
        this.L0 = new Runnable() { // from class: X.0qw4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJLJL();
            }
        };
        this.P0 = new AObjectS168S0100000_31(this, 46);
    }

    public final void LJLJJI(String str, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            String strValueOf = String.valueOf(awemeRawAdLIZIZ.getGroupId());
            IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            String strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(aid);
            AdLynxCardManager.LIZ.getClass();
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", str, creativeIdStr, logExtra, strValueOf, strLIZIZ, AdLynxCardManager.LJIIIIZZ(15)));
            c1570200qr1LIZ.LJI = "feed";
            c1570200qr1LIZ.LJIILIIL.LIZ(map);
            c1570200qr1LIZ.LIZIZ();
        }
    }

    public final void LJLJJL(String str, String str2, Map<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str2, creativeIdStr, logExtra, string, null);
            c19818112ZcLIZ.LIZLLL(str, "refer");
            c19818112ZcLIZ.LIZJ("turn", "trigger_method");
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
