package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.AbstractC1718970uiy;
import X.AbstractC1721280umh;
import X.AbstractC1864240yVH;
import X.C1121790fBm;
import X.C15JX;
import X.C1720520ulT;
import X.C1721260umf;
import X.C1857940yL7;
import X.C1864650yVw;
import X.C1864680yVz;
import X.C1865020yWX;
import X.C1865030yWY;
import X.C1865630yXW;
import X.C1865640yXX;
import X.C1865870yXu;
import X.C20536815Hn;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import X.InterfaceC1857730yKm;
import X.InterfaceC1864180yVB;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.AbTestOpenPushPopupWindow;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.b2c.tab.ui.B2CTabSessionRootUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabFullPageIndicatorUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabSessionContentUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabSessionRootUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabSubPageUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabTitleBarUI;
import com.ss.android.ugc.aweme.im.business.session.multitab.ui.MultiTabViewPagerUI;
import com.ss.android.ugc.aweme.im.business.session.ui.SingleTabHeaderUI;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.session.config.TitleBarDefault;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RecUserManagerPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.UnreadSessionListLogicPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionbottom.SessionBottomLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionbottom.SessionBottomUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.content.FullPageSessionLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.SessionContentLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionHeaderLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerLogicV2;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerLogicV3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public final class DefaultMessageTabFlavorService implements IMessageTabFlavorService {
    public static volatile DefaultMessageTabFlavorService LIZ;

    public static DefaultMessageTabFlavorService LJIJJ() {
        if (LIZ == null) {
            synchronized (DefaultMessageTabFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultMessageTabFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final int LJIIIZ(int i) {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIIZILJ() {
    }

    public static IMessageTabFlavorService LJIJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMessageTabFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IMessageTabFlavorService) serviceFromMap;
        }
        return LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final List<AbstractC1864240yVH> LJIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1864240yVH[]{MessagesFragment3.PreloadHandler.LJ, TitleBarLogic.TitleBarPreloader.LJ, C1857940yL7.LJ, TopOnlineLogic.TopOnlinePreloader.LJ, SessionListLogicPreloader.LJ, UnreadSessionListLogicPreloader.LJ, SessionRootLogic.SessionRootLogicPreloader.LJ, RecUserManagerPreloader.LJ, new AbstractC1864240yVH() { // from class: X.0yL9
            @Override // X.AbstractC1864240yVH
            public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
                InterfaceC1752370vaq flowBiz = PlatformAbility.LIZIZ.getFlowBiz();
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                flowBiz.LJII(applicationContext);
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final List<InterfaceC1864180yVB> LJIILIIL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1864680yVz.LIZ);
        arrayList.add(new AbstractC1721280umh<C1865020yWX<B2CTabSessionRootUI>>() { // from class: X.0yVu
            public static final String LIZIZ = "TabSession-B2C";

            @Override // X.AbstractC1718970uiy
            public final String LIZJ() {
                return LIZIZ;
            }

            @Override // X.AbstractC1718970uiy
            public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inImEnterpriseMultiTabMode=");
                sb.append(EnterpriseModeManager.LIZJ());
                sb.append(" supportImEnterpriseMultiTabMode=");
                sb.append(EnterpriseModeManager.LJFF);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (!EnterpriseModeManager.LIZJ() && !EnterpriseModeManager.LJFF) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:48:0x037e  */
            /* JADX WARN: Type inference failed for: r14v0, types: [X.0yWf] */
            /* JADX WARN: Type inference failed for: r8v4, types: [X.0yWU] */
            @Override // X.AbstractC1721280umh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC1865070yWc LJ(X.InterfaceC1728110uxi r31) {
                /*
                    Method dump skipped, instructions count: 1215
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1864630yVu.LJ(X.0uxi):X.0yWc");
            }
        });
        arrayList.add(new AbstractC1721280umh<C1865030yWY<MultiTabSessionRootUI>>() { // from class: X.0yVv
            public static final String LIZIZ = "TabSession-MultiTab";

            @Override // X.AbstractC1718970uiy
            public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                return false;
            }

            @Override // X.AbstractC1718970uiy
            public final String LIZJ() {
                return LIZIZ;
            }

            /* JADX WARN: Type inference failed for: r12v1, types: [X.0yWa] */
            /* JADX WARN: Type inference failed for: r13v0, types: [X.0yWg] */
            @Override // X.AbstractC1721280umh
            public final AbstractC1865070yWc LJ(InterfaceC1728110uxi ripsContext) {
                C1721260umf c1721260umfLJJIII;
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 291);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
                final RipsNode ripsNode = new RipsNode(aLambdaS867S0100000_36, MultiTabSessionRootUI.class, TabSessionRootLogic.class, C1708080uRP.class, R.id.xv1);
                ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(ripsContext, 292);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
                final RipsNode ripsNode2 = new RipsNode(aLambdaS867S0100000_362, MultiTabTitleBarUI.class, TitleBarLogic.class, C1864890yWK.class, R.id._2au_res_0x7f0ab82b);
                TitleBarDefault.LIZ.getClass();
                final InterfaceC1721300umj interfaceC1721300umjLJ = TitleBarDefault.LJ(ripsContext);
                ALambdaS867S0100000_36 aLambdaS867S0100000_363 = new ALambdaS867S0100000_36(ripsContext, 293);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_363, 0);
                final C1864740yW5 c1864740yW5 = new C1864740yW5(new RipsNode(aLambdaS867S0100000_363, MultiTabFullPageIndicatorUI.class, MultiTabIndicatorLogic.class, C1708080uRP.class, R.id.bz8));
                final InterfaceC1721300umj interfaceC1721300umjLJFF = TitleBarDefault.LJFF(ripsContext);
                final ?? r13 = new AbstractC1865090yWe<T>(ripsNode2, interfaceC1721300umjLJ, c1864740yW5, interfaceC1721300umjLJFF) { // from class: X.0yWg
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ripsNode2, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new InterfaceC1721300umj[]{interfaceC1721300umjLJ, c1864740yW5, interfaceC1721300umjLJFF, null}));
                        Intrinsics.checkNotNullParameter(ripsNode2, "self");
                        Intrinsics.checkNotNullParameter(interfaceC1721300umjLJ, "left");
                        Intrinsics.checkNotNullParameter(c1864740yW5, "center");
                        Intrinsics.checkNotNullParameter(interfaceC1721300umjLJFF, "right");
                    }
                };
                ALambdaS867S0100000_36 aLambdaS867S0100000_364 = new ALambdaS867S0100000_36(ripsContext, 288);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_364, 0);
                final RipsNode ripsNode3 = new RipsNode(aLambdaS867S0100000_364, MultiTabSubPageUI.class, FullPageSessionLogic.class, C1708080uRP.class, R.id.xvi);
                ALambdaS867S0100000_36 aLambdaS867S0100000_365 = new ALambdaS867S0100000_36(ripsContext, 289);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_365, 0);
                RipsNode ripsNode4 = new RipsNode(aLambdaS867S0100000_365, MultiTabViewPagerUI.class, MultiTabPagerLogic.class, C1708080uRP.class, R.id.xvz);
                C1864710yW2[] c1864710yW2Arr = new C1864710yW2[2];
                ALambdaS867S0100000_36 aLambdaS867S0100000_366 = new ALambdaS867S0100000_36(ripsContext, 290);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_366, 0);
                c1864710yW2Arr[0] = new C1864710yW2(101, new C1864730yW4(new RipsNode(aLambdaS867S0100000_366, ServiceTabListUI.class, BaseSessionListLogic.class, SessionListState.class, -1)));
                boolean zBooleanValue = ((Boolean) ripsContext.LJI().get(Boolean.class, "can_show_old_push_guide")).booleanValue();
                ALambdaS867S0100000_36 aLambdaS867S0100000_367 = new ALambdaS867S0100000_36(ripsContext, 284);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_367, 0);
                RipsNode ripsNode5 = new RipsNode(aLambdaS867S0100000_367, MultiTabSessionContentUI.class, SessionContentLogic.class, C1708080uRP.class, -1);
                ALambdaS867S0100000_36 aLambdaS867S0100000_368 = new ALambdaS867S0100000_36(ripsContext, 285);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_368, 0);
                RipsNode ripsNode6 = new RipsNode(aLambdaS867S0100000_368, SingleTabHeaderUI.class, SessionHeaderLogic.class, C1708080uRP.class, R.id.xvt);
                C1721260umf c1721260umfLJI = C1864660yVx.LJI(ripsContext);
                C1721260umf c1721260umfLIZIZ = C1864660yVx.LIZIZ(ripsContext);
                C1721260umf c1721260umfLIZJ = C1864660yVx.LIZJ(ripsContext);
                C1721260umf c1721260umfLIZLLL = C1864660yVx.LIZLLL(ripsContext);
                InterfaceC1721300umj interfaceC1721300umjLJIIIIZZ = C1864660yVx.LJIIIIZZ(ripsContext);
                C1864660yVx.LJII(ripsContext);
                C1864980yWT c1864980yWT = new C1864980yWT(ripsNode6, new C1865130yWi(c1721260umfLJI, c1721260umfLIZIZ, c1721260umfLIZJ, c1721260umfLIZLLL, interfaceC1721300umjLJIIIIZZ, C1864660yVx.LJ(ripsContext), null, null, 6146));
                ALambdaS867S0100000_36 aLambdaS867S0100000_369 = new ALambdaS867S0100000_36(ripsContext, 286);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_369, 0);
                C1864730yW4 c1864730yW4 = new C1864730yW4(new RipsNode(aLambdaS867S0100000_369, ChatTabListUI.class, BaseSessionListLogic.class, SessionListState.class, R.id.xvz));
                C1721260umf c1721260umfLIZIZ2 = C1865160yWl.LIZIZ(ripsContext);
                if (zBooleanValue) {
                    c1721260umfLJJIII = PlatformAbility.LIZIZ.getAwemeNotice().LJJIII(ripsContext);
                } else {
                    c1721260umfLJJIII = null;
                }
                ALambdaS867S0100000_36 aLambdaS867S0100000_3610 = new ALambdaS867S0100000_36(ripsContext, 287);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_3610, 0);
                c1864710yW2Arr[1] = new C1864710yW2(100, new C1865010yWW(ripsNode5, c1864980yWT, c1864730yW4, new C1865170yWm(c1721260umfLIZIZ2, new C1721260umf(new RipsNode(aLambdaS867S0100000_3610, SessionBottomUI.class, SessionBottomLogic.class, C1863960yUp.class, R.id.xvg), (List<? extends InterfaceC1721300umj>) null), c1721260umfLJJIII, null, 8)));
                final C1864670yVy c1864670yVy = new C1864670yVy(ripsNode4, CollectionsKt__CollectionsKt.listOf((Object[]) c1864710yW2Arr));
                final ?? r12 = new AbstractC1865060yWb<T, C1864980yWT<?>>(ripsNode3, c1864670yVy) { // from class: X.0yWa
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ripsNode3, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new C1721260umf[]{null, c1864670yVy, null}));
                        Intrinsics.checkNotNullParameter(ripsNode3, "self");
                        Intrinsics.checkNotNullParameter(c1864670yVy, "viewPager");
                    }
                };
                final C1865150yWk c1865150yWk = new C1865150yWk(C1865160yWl.LIZ(ripsContext), null);
                return new AbstractC1865070yWc<T, C1865110yWg<?>, AbstractC1865060yWb<?, ?>>(ripsNode, r13, r12, c1865150yWk) { // from class: X.0yWY
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ripsNode, CollectionsKt__CollectionsKt.listOf((Object[]) new C1721260umf[]{r13, r12, c1865150yWk}));
                        Intrinsics.checkNotNullParameter(ripsNode, "self");
                        Intrinsics.checkNotNullParameter(r13, "titleBar");
                        Intrinsics.checkNotNullParameter(r12, "subPage");
                        Intrinsics.checkNotNullParameter(c1865150yWk, "options");
                    }
                };
            }
        });
        for (Object obj : PlatformAbility.LIZIZ.getBizSessionLegou().LJFF()) {
            if ((obj instanceof InterfaceC1864180yVB) && obj != null) {
                arrayList.add(obj);
            }
        }
        arrayList.add(C1864650yVw.LIZ);
        arrayList.add(new AbstractC1718970uiy() { // from class: X.0yW1
            public static final String LIZIZ = "TabSession-Default";

            @Override // X.AbstractC1718970uiy
            public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                return true;
            }

            @Override // X.AbstractC1718970uiy
            public final String LIZJ() {
                return LIZIZ;
            }

            @Override // X.AbstractC1718970uiy
            public final void LIZIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
                Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
                Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
                ripsJoin.bindInternal(new TabSessionRootUI(ripsContext), R.id.xv1, TabSessionRootUI.class, TabSessionRootLogic.class, C1708080uRP.class);
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJFF(View containerLl) {
        Intrinsics.checkNotNullParameter(containerLl, "containerLl");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIILLIIL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LIZ(InterfaceC1857730yKm state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ImFrescoHelper.LJIIL(null, state.getAvatar(), "", 0);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void preloadView(Context activity) {
        C1865870yXu preloader = C1865870yXu.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        if (!EnterpriseModeManager.LIZJ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getMoment().LJJIJIIJIL()) {
                C1865870yXu.LIZIZ(platformAbility.getMoment().LJIILJJIL(), activity, 1, "R.layout.familiar_msg_topbar_cf_layout");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LJIJ(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        UIUtils.setViewVisibility(view, 8);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final void LIZJ(View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getBizSessionLegou().LIZIZ() && platformAbility.getBizSessionLegou().supportDarkMode()) {
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZIZ(view2);
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ouk);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            C1720520ulT.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return;
        }
        platformAbility.getBizSessionLegou().LJIIL(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    public final C1721260umf LJIIJ(InterfaceC1728110uxi ripsContext, boolean z) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (!z) {
            C1865640yXX c1865640yXX = C1865630yXW.LIZ;
            if (!C1121790fBm.LIZ && C1865630yXW.LIZIZ.LIZ()) {
                ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(ripsContext, BuildConfig.VERSION_CODE);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS873S0100000_42, 0);
                return new C1721260umf(new RipsNode(aLambdaS873S0100000_42, RipsUI.class, TabPushBannerLogicV3.class, C15JX.class, R.id.u83), (List<? extends InterfaceC1721300umj>) null);
            }
            if (!AbTestOpenPushPopupWindow.LIZ()) {
                ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(ripsContext, 236);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
                return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, TabPushBannerUIV2.class, TabPushBannerLogicV2.class, C20536815Hn.class, R.id.u83), (List<? extends InterfaceC1721300umj>) null);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0308  */
    /* JADX WARN: Type inference failed for: r0v89, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMessageTabFlavorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1864340yVR> LIZLLL(android.content.Context r14, boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService.LIZLLL(android.content.Context, boolean):java.util.List");
    }
}
