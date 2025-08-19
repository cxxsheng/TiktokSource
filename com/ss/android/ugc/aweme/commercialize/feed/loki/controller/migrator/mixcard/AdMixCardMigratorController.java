package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard;

import X.C1415505Ze;
import X.C146D;
import X.C1554350qRS;
import X.C1566270qkg;
import X.C1566690qlM;
import X.C1567500qmf;
import X.C1567550qmk;
import X.C1569150qpK;
import X.C1569170qpM;
import X.C1569510qpu;
import X.C1570200qr1;
import X.C1572560qup;
import X.C1572910qvO;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1572950qvS;
import X.C1573140qvl;
import X.C1573300qw1;
import X.C1573400qwB;
import X.C1573440qwF;
import X.C1573630qwY;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C191Y;
import X.C191Z;
import X.C192F;
import X.C193I;
import X.C195J;
import X.C196Y;
import X.C21400218iD;
import X.C21401518iQ;
import X.C21426618mT;
import X.C21615119bm;
import X.C702802hz;
import X.C951690alQ;
import X.C967003jV;
import X.InterfaceC1564960qiZ;
import X.InterfaceC1673490tXc;
import X.InterfaceC21422818lr;
import X.InterfaceC21510018zv;
import X.InterfaceC951730alU;
import Y.AObjectS168S0100000_31;
import Y.AObjectS86S0200000_31;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.lynx.SearchLynxButtonClickComponent;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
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
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdMixCardMigratorController extends BaseMixCardMigratorController {
    public boolean H0;
    public final AObjectS168S0100000_31 L0;
    public final AObjectS168S0100000_31 P0;
    public final ComponentShowManager S;
    public final Lazy T;
    public final Lazy U;
    public C1572560qup V;
    public final C702802hz V0;
    public FeedItemFragmentVM W;

    /* renamed from: X, reason: collision with root package name */
    public C195J f9165X;

    /* renamed from: Y, reason: collision with root package name */
    public C1569150qpK f9166Y;
    public int Z;
    public final AObjectS86S0200000_31 b1;
    public final Lazy g1;

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final String LJJLJ() {
        return "AD_MIX_CARD_LOKI";
    }

    @Override // X.AbstractC1673700tXx
    public final String LJJJLZIJ() {
        return AdFeedComponentEnum.MixCard.toString();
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
        this.S.LIZIZ();
    }

    public final C1572910qvO LJLIL() {
        return (C1572910qvO) this.T.getValue();
    }

    public final boolean LJLILLLLZI() {
        return C193I.LJIIJJI(this.a.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final C1566270qkg LJLIIIL() {
        AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
        Aweme aweme = this.a.getAweme();
        Fragment fragment = this.a.getFragment();
        boolean zLJLILLLLZI = LJLILLLLZI();
        int iLJII = this.a.LJII();
        AdMixCardMigratorController$transformModel$1 adMixCardMigratorController$transformModel$1 = new AdMixCardMigratorController$transformModel$1(this);
        adLynxCardManager.getClass();
        return AdLynxCardManager.LJIIZILJ(aweme, fragment, 13, "support_area", null, zLJLILLLLZI, null, iLJII, adMixCardMigratorController$transformModel$1);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final LokiLayoutParams LJJZZI() {
        return new LokiLayoutParams("default", Integer.valueOf(UIUtils.px2dip(this.a.getContext(), ScreenUtils.INSTANCE.getScreenWidth(this.a.getContext()) - UIUtils.dip2Px(this.a.getContext(), 107.0f))), null, Boolean.FALSE, null, null, null, "left_container", null, null, null, null, 12, null, null, -5, 0, 0, "", null, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final Integer LJJZZIII() {
        List<AdLynxContainerModel> adLynxContainerModel;
        C191Y c191y;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZ = C1567550qmk.LIZ(adLynxContainerModel);
        if (adLynxContainerModelLIZ == null) {
            return null;
        }
        int iMax = Math.max(adLynxContainerModelLIZ.getShowButtonSeconds(), 3);
        if (adLynxContainerModelLIZ.getLynxType() == 13 && (c191y = (C191Y) this.U.getValue()) != null && c191y.Yk1() && c191y.e.LJI > 0) {
            iMax -= c191y.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mix card client new show button second = ");
            sb.append(iMax);
            StringBuilderCache.release(sb);
        }
        return Integer.valueOf(iMax);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        String creativeIdStr;
        String logExtra;
        String string;
        String str;
        C1572910qvO c1572910qvOLJLIL;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        super.LJJIJLIJ();
        C21426618mT.LIZ("面板样式", "判断需要显示面板");
        Aweme awemeLJJLIL = LJJLIL();
        String str2 = "";
        if (awemeLJJLIL == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL)) == null || (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Aweme awemeLJJLIL2 = LJJLIL();
        if (awemeLJJLIL2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL2)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        Aweme awemeLJJLIL3 = LJJLIL();
        if (awemeLJJLIL3 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL3)) == null || (groupId = awemeRawAdLIZIZ.getGroupId()) == null || (string = groupId.toString()) == null) {
            string = "";
        }
        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
        if (iFeedAdTraceLogServiceLJ != null) {
            Aweme awemeLJJLIL4 = LJJLIL();
            if (awemeLJJLIL4 == null || (aid = awemeLJJLIL4.getAid()) == null) {
                aid = "";
            }
            String strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(aid);
            if (strLIZIZ != null) {
                str2 = strLIZIZ;
            }
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_bind", creativeIdStr, logExtra, string, str2, "card_mix"));
        if (LJLILLLLZI()) {
            str = "search_feed";
        } else {
            str = "feed";
        }
        c1570200qr1LIZ.LJI = str;
        c1570200qr1LIZ.LIZLLL = 40001;
        c1570200qr1LIZ.LIZIZ();
        Aweme awemeLJJLIL5 = LJJLIL();
        if (awemeLJJLIL5 != null && (c1572910qvOLJLIL = LJLIL()) != null) {
            c1572910qvOLJLIL.a = RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdReward(awemeLJJLIL5);
        }
        this.S.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1572910qvO c1572910qvOLJLIL;
        C1572560qup c1572560qup;
        FeedItemFragmentVM feedItemFragmentVM;
        C1673830tYA<Object> c1673830tYA;
        C1673830tYA<C192F> c1673830tYA2;
        EventBusWrapper.register(this);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            EventBusWrapper.register(this);
            C195J c195j = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572560qup = (C1572560qup) viewModelProviderLIZ.get(C1572560qup.class);
            } else {
                c1572560qup = null;
            }
            this.V = c1572560qup;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ2.get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.W = feedItemFragmentVM;
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                c195j = (C195J) viewModelProviderLIZ3.get(C195J.class);
            }
            this.f9165X = c195j;
            if (c195j != null && (c1673830tYA2 = c195j.a) != null) {
                c1673830tYA2.observe(fragment, this.L0, false);
            }
            C195J c195j2 = this.f9165X;
            if (c195j2 != null && (c1673830tYA = c195j2.e) != null) {
                c1673830tYA.observe(fragment, this.P0, false);
            }
            C1572910qvO c1572910qvOLJLIL2 = LJLIL();
            if (c1572910qvOLJLIL2 != null) {
                c1572910qvOLJLIL2.z.observe(fragment, this.V0);
                c1572910qvOLJLIL2.n.observe(fragment, this.b1);
            }
        }
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL != null && (c1572910qvOLJLIL = LJLIL()) != null) {
            c1572910qvOLJLIL.a = RewardedAdFeedServiceDefault.LIZ().shouldShowFeedAdReward(awemeLJJLIL);
        }
        C1572910qvO c1572910qvOLJLIL3 = LJLIL();
        if (c1572910qvOLJLIL3 != null) {
            c1572910qvOLJLIL3.w = LJLILLLLZI();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        View viewRealView;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL2;
        IComponentView iComponentViewLJIIJ2;
        C1673830tYA<C192F> c1673830tYA;
        C1673830tYA<Object> c1673830tYA2;
        super.LJJJJLI();
        EventBusWrapper.unregister(this);
        C195J c195j = this.f9165X;
        if (c195j != null && (c1673830tYA2 = c195j.e) != null) {
            c1673830tYA2.removeObserver(this.P0);
        }
        C195J c195j2 = this.f9165X;
        if (c195j2 != null && (c1673830tYA = c195j2.a) != null) {
            c1673830tYA.removeObserver(this.L0);
        }
        View viewRealView2 = null;
        this.W = null;
        C1572910qvO c1572910qvOLJLIL = LJLIL();
        if (c1572910qvOLJLIL != null) {
            c1572910qvOLJLIL.z.removeObserver(this.V0);
            c1572910qvOLJLIL.n.removeObserver(this.b1);
        }
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (interfaceC21510018zvLIZLLL2 = c191zLIZIZ.LIZLLL("AD_MIX_CARD_LOKI")) != null && (iComponentViewLJIIJ2 = interfaceC21510018zvLIZLLL2.LJIIJ()) != null) {
            viewRealView = iComponentViewLJIIJ2.realView();
        } else {
            viewRealView = null;
        }
        C1415505Ze.LIZ(viewRealView);
        this.Z = 0;
        C191Z c191zLIZIZ2 = this.x.LIZIZ();
        if (c191zLIZIZ2 != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ2.LIZLLL("AD_MIX_CARD_LOKI")) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != null) {
            viewRealView2 = iComponentViewLJIIJ.realView();
        }
        C1415505Ze.LIZ(viewRealView2);
        C1573440qwF c1573440qwF = (C1573440qwF) this.g1.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        LJLI("onPauseEvent", null);
        this.H0 = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        LJLI("interactiveLpReback", null);
        this.H0 = true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        C1573440qwF c1573440qwF = (C1573440qwF) this.g1.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final void LJJLIIIJLLLLLLLZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme awemeLJJLIL = LJJLIL();
        if (awemeLJJLIL == null) {
            return;
        }
        SplashAdServices.LJI().LIZJ(this.a.getContext(), awemeLJJLIL, params);
    }

    @Override // X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<C1572950qvS> c1673830tYA;
        C1572950qvS value;
        C1572910qvO c1572910qvOLJLIL;
        C1673830tYA<C1572950qvS> c1673830tYA2;
        C1573440qwF c1573440qwF = (C1573440qwF) this.g1.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        C1572910qvO c1572910qvOLJLIL2 = LJLIL();
        if (c1572910qvOLJLIL2 != null && (c1673830tYA = c1572910qvOLJLIL2.o) != null && (value = c1673830tYA.getValue()) != null && (c1572910qvOLJLIL = LJLIL()) != null && (c1673830tYA2 = c1572910qvOLJLIL.o) != null) {
            c1673830tYA2.setValue(new C1572950qvS(2, value.LIZJ, value.LIZIZ));
        }
    }

    @Subscribe
    public final void onAggregatedEvent(C1573400qwB c1573400qwB) {
        C1572910qvO c1572910qvOLJLIL;
        QArchLiveData<Boolean> qArchLiveData;
        if (C1569510qpu.LIZJ(AwemeRawAdExtensions.LIZIZ(LJJLIL())) && (this.a.getContext() instanceof IMainActivity) && c1573400qwB != null && (c1572910qvOLJLIL = LJLIL()) != null && (qArchLiveData = c1572910qvOLJLIL.C) != null) {
            qArchLiveData.setValue(Boolean.valueOf(c1573400qwB.LIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    @Override // X.AbstractC1673700tXx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(X.InterfaceC21510018zv r6) {
        /*
            r5 = this;
            java.lang.String r0 = "lokiComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.LJLILLLLZI()
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r1 = r5.d
            if (r1 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJLIL()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r0.getAid()
        L19:
            X.0tZk r0 = r1.Zk1(r0)
            if (r0 == 0) goto L50
            long r0 = r0.LIZJ
            int r4 = (int) r0
        L22:
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r6.LJIIIZ()
            java.util.Map r3 = r0.getHostData()
            if (r3 == 0) goto L4d
            java.lang.String r2 = "valid_show_seconds"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L4d
            java.lang.Object r1 = r3.get(r2)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Number"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r0 = r4 / 1000
            int r1 = r1 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r3.put(r2, r0)
        L4d:
            return
        L4e:
            r0 = 0
            goto L19
        L50:
            r4 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdMixCardMigratorController.LJJLIIIJJI(X.18zv):void");
    }

    @Subscribe
    public final void onComplianceUserSelect(C1573630qwY params) {
        Aweme awemeLJJLIL;
        Context context;
        C1569150qpK c1569150qpK;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.H0 || (awemeLJJLIL = LJJLIL()) == null || (context = this.a.getContext()) == null || (c1569150qpK = this.f9166Y) == null) {
            return;
        }
        int i = params.LIZ;
        this.Z = i;
        if (i == 1 && params.LIZIZ == 45 && params.LIZJ == 1) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            String strLIZ = c1569150qpK.LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            iFeedRawAdLogServiceLJLLI.LJJIJIL(context, awemeLJJLIL, "click_call", "compliance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", strLIZ)));
            String strLIZ2 = c1569150qpK.LIZ();
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            iFeedRawAdLogServiceLJLLI.LJJLIIIJLJLI(context, awemeLJJLIL, "compliance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", str)));
            C196Y.LIZIZ.LJIILIIL(awemeLJJLIL, "button", null);
        }
    }

    public final void LJLJI(boolean z) {
        View viewRealView;
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        new C967003jV();
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ.LIZLLL("AD_MIX_CARD_LOKI")) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != null) {
            viewRealView = iComponentViewLJIIJ.realView();
        } else {
            viewRealView = null;
        }
        Context context = this.a.getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewRealView != null) {
            List<Animator> list = C1415505Ze.LIZ;
            ArrayList arrayList = (ArrayList) list;
            arrayList.clear();
            if (z) {
                viewRealView.setEnabled(true);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewRealView, "alpha", viewRealView.getAlpha(), 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewRealView, "translationX", viewRealView.getTranslationX(), 0.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                arrayList.add(objectAnimatorOfFloat);
                Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                arrayList.add(objectAnimatorOfFloat2);
            } else {
                viewRealView.setEnabled(false);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewRealView, "alpha", viewRealView.getAlpha(), 0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewRealView, new int[2]);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewRealView, "translationX", viewRealView.getTranslationX(), -(r0[0] + viewRealView.getWidth()));
                objectAnimatorOfFloat3.setDuration(200L);
                objectAnimatorOfFloat4.setDuration(200L);
                objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                arrayList.add(objectAnimatorOfFloat3);
                Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                arrayList.add(objectAnimatorOfFloat4);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(list);
            animatorSet.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController
    public final void LJJLIIIJL(C1573140qvl jsbEvent) {
        C1569150qpK c1569150qpK;
        Aweme awemeLJJLIL;
        QLiveData<VideoItemParams> qLiveData;
        String type;
        String type2;
        String type3;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Map<String, CardStruct> cardInfos;
        QArchLiveData<Object> qArchLiveData;
        Intrinsics.checkNotNullParameter(jsbEvent, "jsbEvent");
        jsbEvent.getClass();
        if (Intrinsics.areEqual(jsbEvent.LIZIZ, "AD_MIX_CARD_LOKI")) {
            Object obj = jsbEvent.LIZ;
            VideoItemParams value = null;
            View rootView = null;
            String type4 = null;
            value = null;
            if ((obj instanceof C1569150qpK) && (c1569150qpK = (C1569150qpK) obj) != null && (awemeLJJLIL = LJJLIL()) != null) {
                Context context = this.a.getContext();
                this.f9166Y = c1569150qpK;
                if (Intrinsics.areEqual(c1569150qpK.LIZIZ(), "action") && C1567500qmf.LIZ(AwemeRawAdExtensions.LIZIZ(LJJLIL())) != null) {
                    C1572560qup c1572560qup = this.V;
                    if (c1572560qup != null && (qArchLiveData = c1572560qup.a) != null) {
                        qArchLiveData.setValue(null);
                    }
                    AdLynxCardManager.LIZ.getClass();
                    AdLynxCardManager.LJIIIZ(c1569150qpK, awemeLJJLIL, context);
                    return;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LJJLIL());
                if (awemeRawAdLIZIZ3 != null && (cardInfos = awemeRawAdLIZIZ3.getCardInfos()) != null && cardInfos.get(GeckoXAdapter.DEFAULT_BUCKET_ID) != null && Intrinsics.areEqual(awemeRawAdLIZIZ3.getType(), "dial") && this.Z != 1) {
                    IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                    Aweme awemeLJJLIL2 = LJJLIL();
                    String strLJII = c1569150qpK.LJII();
                    C146D c146d = this.a;
                    if (c146d != null) {
                        rootView = c146d.getRootView();
                    }
                    String strLJJIJL = iAdOpenUtilsServiceLIZ.LJJIJL(rootView, awemeLJJLIL2, strLJII);
                    AdLynxCardManager adLynxCardManager = AdLynxCardManager.LIZ;
                    C21615119bm c21615119bmLIZLLL = this.a.LIZLLL();
                    InterfaceC1564960qiZ interfaceC1564960qiZLJ = this.a.LJ();
                    adLynxCardManager.getClass();
                    AdLynxCardManager.LJIIJJI(c1569150qpK, awemeLJJLIL, context, strLJJIJL, c21615119bmLIZLLL, interfaceC1564960qiZLJ, null);
                    return;
                }
                if (LJLILLLLZI()) {
                    Aweme awemeLJJLIL3 = LJJLIL();
                    if (awemeLJJLIL3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL3)) != null) {
                        type = awemeRawAdLIZIZ2.getType();
                    } else {
                        type = null;
                    }
                    String str = "counsel";
                    if (!Intrinsics.areEqual(type, "dial")) {
                        if (awemeLJJLIL3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIL3)) != null) {
                            type3 = awemeRawAdLIZIZ.getType();
                        } else {
                            type3 = null;
                        }
                        if (!Intrinsics.areEqual(type3, "counsel")) {
                            SearchLynxButtonClickComponent searchLynxButtonClickComponent = new SearchLynxButtonClickComponent(this.a);
                            C1569170qpM c1569170qpM = new C1569170qpM();
                            c1569170qpM.LJIIL(c1569150qpK.LJIIIIZZ());
                            c1569170qpM.LJIIJJI(c1569150qpK.LJII());
                            c1569170qpM.LJII(c1569150qpK.LIZ());
                            c1569170qpM.LJIIIZ(c1569150qpK.LJ());
                            c1569170qpM.LJIIJ(c1569150qpK.LJI());
                            c1569170qpM.LJIIIIZZ(c1569150qpK.LIZLLL());
                            searchLynxButtonClickComponent.LJJJZ(new C1566690qlM(c1569170qpM, 0));
                            return;
                        }
                    }
                    String strLJII2 = c1569150qpK.LJII();
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(LJJLIL());
                    if (awemeRawAdLIZIZ4 != null) {
                        type2 = awemeRawAdLIZIZ4.getType();
                    } else {
                        type2 = null;
                    }
                    if (!Intrinsics.areEqual(type2, "counsel") || Intrinsics.areEqual(strLJII2, "blank")) {
                        str = strLJII2;
                    }
                    AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LJJLIL());
                    if (awemeRawAdLIZIZ5 != null) {
                        type4 = awemeRawAdLIZIZ5.getType();
                    }
                    if (Intrinsics.areEqual(type4, "dial")) {
                        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                        Aweme awemeLJJLIL4 = LJJLIL();
                        String strLIZ = c1569150qpK.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        iFeedRawAdLogServiceLJLLI.LJJLIIIJLJLI(context, awemeLJJLIL4, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", strLIZ)));
                    }
                    C21400218iD.LIZJ();
                    CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(awemeLJJLIL, str, "draw_ad"), context).execute();
                    return;
                }
                super.LJJLIIIJL(jsbEvent);
                Aweme awemeLJJLIL5 = LJJLIL();
                String eventType = this.a.getEventType();
                FeedItemFragmentVM feedItemFragmentVM = this.W;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
                    value = qLiveData.getValue();
                }
                C1678560tfn.LIZ("mp_click", awemeLJJLIL5, eventType, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMixCardMigratorController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.S = new ComponentShowManager(provider, this, CommonFeedComponentEnum.LokiComponent);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 319));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 318));
        this.H0 = true;
        this.L0 = new AObjectS168S0100000_31(this, 51);
        this.P0 = new AObjectS168S0100000_31(this, 50);
        this.V0 = C702802hz.a;
        this.b1 = new AObjectS86S0200000_31(this, provider, 2);
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 320));
    }
}
