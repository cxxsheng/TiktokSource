package com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop;

import X.AbstractC1023460cdB;
import X.AbstractC1217050hfQ;
import X.AbstractC884590YgI;
import X.C0Y11;
import X.C0YI0;
import X.C0YI7;
import X.C0YNF;
import X.C0YSH;
import X.C0Z14;
import X.C0Z77;
import X.C0Z7B;
import X.C0Z7U;
import X.C0ZET;
import X.C0ZF3;
import X.C0ZHR;
import X.C0ZIF;
import X.C0ZII;
import X.C0ZIM;
import X.C0ZIW;
import X.C0ZIX;
import X.C0ZK9;
import X.C0ZKC;
import X.C1176270gbe;
import X.C1181600gkF;
import X.C1184560gp1;
import X.C1187770guC;
import X.C1193370h3E;
import X.C1IUN;
import X.C2284008qR;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C877210YMq;
import X.C877770YOu;
import X.C878750YSo;
import X.C894700Ywb;
import X.C895310Yxa;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C900590ZEo;
import X.C900620ZEr;
import X.C901440ZHv;
import X.C901560ZIh;
import X.C938603ev;
import X.InterfaceC1175480gaN;
import X.InterfaceC1182630glu;
import X.InterfaceC1193390h3G;
import X.InterfaceC1212070hXO;
import X.InterfaceC884600YgJ;
import X.InterfaceC890040Yp5;
import X.InterfaceC901590ZIk;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.absettings.EcomShopPageOptimizeExperiment;
import com.ss.android.ugc.aweme.discover.absettings.ShopOptimizeConfig;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfigKt;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientClientConfig;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientInitConfig;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.CachalotExtendsKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS69S0001000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class ShopCachalotViewModule extends CachalotViewModule implements InterfaceC1212070hXO, InterfaceC890040Yp5, C0Y11 {
    public static final /* synthetic */ int u = 0;
    public C0ZIF j;
    public ICommodityTabScrollListener k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public View f9541m;
    public String n;
    public int o;
    public DynamicDocument p;
    public C0ZK9 q;
    public final C0ZIM r;
    public C0Z7U s;

    /* renamed from: t, reason: collision with root package name */
    public SearchBackgroundConfig f9542t;

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final String LJIL() {
        return "ecommerce_shop";
    }

    @Override // X.InterfaceC1212070hXO
    public final int ap() {
        return 0;
    }

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.InterfaceC1212070hXO
    public final boolean k() {
        return false;
    }

    @Override // X.InterfaceC1212070hXO
    public final boolean ng() {
        return true;
    }

    @Override // X.InterfaceC1212070hXO
    public final boolean sK() {
        return this.l;
    }

    public ShopCachalotViewModule() {
        this(null, null);
    }

    @Override // X.InterfaceC1212070hXO
    public final String getCurrentTab() {
        return LJJIIJZLJL();
    }

    @Override // X.InterfaceC890040Yp5
    public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
        AbstractC884590YgI abstractC884590YgI;
        InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJLJIJJ = LJIJJ();
        if (!(interfaceC884600YgJLJIJJ instanceof C0YI0) || (abstractC884590YgI = (AbstractC884590YgI) interfaceC884600YgJLJIJJ) == null) {
            return null;
        }
        return abstractC884590YgI.e;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final void LJJ() {
        super.LJJ();
        C0ZF3 c0zf3 = this.h;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZIZ(InterfaceC890040Yp5.class, new ALambdaS852S0100000_21(this, 728));
            }
        }
    }

    public final boolean LJJIIZ() {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            return ecommerceServiceLIZIZ.LJJIIZ(LJIILLIIL().LIZ);
        }
        return false;
    }

    public final void LJJIJ() {
        ICommodityTabScrollListener iCommodityTabScrollListener;
        if (C0ZIW.LIZ(LJIILLIIL().LIZ) && (iCommodityTabScrollListener = this.k) != null) {
            ICommodityTabScrollListener.DefaultImpls.resetTabLayout$default(iCommodityTabScrollListener, null, 1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final C0ZF3 LJJI() {
        if (((ShopOptimizeConfig) EcomShopPageOptimizeExperiment.LIZIZ.getValue()).getEnableOptimize()) {
            C0ZET c0zet = C900620ZEr.LIZ;
            CachalotContext cachalotContextLIZJ = c0zet.LIZJ(LJIILLIIL().LIZ, "ecommerce_shop");
            cachalotContextLIZJ.LJIIJ = new C0Z77() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule$onCreateCachalotEngine$cachalotContext$1$1
                @Override // X.C0Z77
                public final C0Z7B VS() {
                    return null;
                }

                @Override // X.C0Z77
                public final void WG(DmtStatusView dmtStatusView) {
                }

                @Override // X.C0Z77
                public final int tQ() {
                    return 0;
                }

                @Override // X.C0Z77
                public final int vL() {
                    return 1;
                }

                @Override // X.C0Z77
                public final CachalotAsyncConfig<FeedStructModel> Xg() {
                    return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(8), new C894700Ywb(), new C2295541EmT("ecom_shop"), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
                }

                @Override // X.C0Z77
                public final int eu(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    return -1;
                }
            };
            return CachalotExtendsKt.LIZ(c0zet, cachalotContextLIZJ);
        }
        return super.LJJI();
    }

    public final String LJJIIJZLJL() {
        String tabType;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
        String tabType2;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ2;
        C0ZHR c0zhrLIZ = C901440ZHv.LIZ(LJIILLIIL());
        if (c0zhrLIZ != null && (buildSearchTabConfigLJIIIZ2 = c0zhrLIZ.LJIIIZ()) != null) {
            tabType = buildSearchTabConfigLJIIIZ2.getTabType();
        } else {
            tabType = null;
        }
        if (!TextUtils.isEmpty(tabType)) {
            C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(LJIILLIIL());
            if (c0zhrLIZ2 == null || (buildSearchTabConfigLJIIIZ = c0zhrLIZ2.LJIIIZ()) == null || (tabType2 = buildSearchTabConfigLJIIIZ.getTabType()) == null) {
                return "";
            }
            return tabType2;
        }
        return "shop";
    }

    public final void LJJIII() {
        TabFeedManager tabFeedManagerLJJJI;
        int iZ80;
        TabFeedModel tabFeedModelW40;
        InterfaceC901590ZIk interfaceC901590ZIkLJJJLIIL;
        FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ.LJJJI(fragmentActivity);
        } else {
            tabFeedManagerLJJJI = null;
        }
        if (tabFeedManagerLJJJI != null) {
            iZ80 = tabFeedManagerLJJJI.z80(LJJIIJZLJL());
        } else {
            iZ80 = 0;
        }
        TabInfo tabInfo = new TabInfo(iZ80, true, false, false);
        if (tabFeedManagerLJJJI != null) {
            tabFeedModelW40 = tabFeedManagerLJJJI.w40(LJJIIJZLJL());
        } else {
            tabFeedModelW40 = null;
        }
        tabInfo.LJ = tabFeedModelW40;
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 != null && (interfaceC901590ZIkLJJJLIIL = iSearchBusinessServiceLIZIZ2.LJJJLIIL(fragmentActivity, LJJIIJZLJL())) != null) {
            interfaceC901590ZIkLJJJLIIL.lw(new AmbientBindParams(fragmentActivity, tabInfo, this.f9542t, new AmbientClientConfig(false, null, 253), (SearchImmersiveConfig) null, false, 112));
        }
    }

    public final void LJJIIZI() {
        ScrollBackgroundManager scrollBackgroundManagerLJJII;
        ScrollHeadBgHelper scrollHeadBgHelper;
        ScrollBackgroundManager scrollBackgroundManagerLJJII2;
        AmbientBackgroundHelper ambientBackgroundHelper;
        if (this.a != null && C0ZIX.LIZ(LJIILLIIL().LIZ)) {
            FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
            if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
                if (C1IUN.LIZJ.LLZILL().isSearchAmbientRefactorEnable()) {
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ != null && (scrollBackgroundManagerLJJII2 = iSearchBusinessServiceLIZIZ.LJJII(fragmentActivity)) != null && (ambientBackgroundHelper = scrollBackgroundManagerLJJII2.f) != null) {
                        ambientBackgroundHelper.el1();
                        return;
                    }
                    return;
                }
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ2 == null || (scrollBackgroundManagerLJJII = iSearchBusinessServiceLIZIZ2.LJJII(fragmentActivity)) == null || (scrollHeadBgHelper = scrollBackgroundManagerLJJII.e) == null) {
                    return;
                }
                scrollHeadBgHelper.el1();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.InterfaceC901380ZHp
    public final View getFeedView() throws Throwable {
        C0ZIF c0zif;
        String enterFrom;
        String strLJIIJJI;
        BuildContainerConfig buildContainerConfigLIZJ;
        BuildContainerConfig buildContainerConfigLIZJ2;
        FragmentActivity fragmentActivity;
        TabFeedManager tabFeedManagerLJJJI;
        Integer numValueOf;
        ViewGroup viewGroup;
        FrameLayout frameLayout = new FrameLayout(LJIILLIIL().LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        ViewParent parent = super.getFeedView().getParent();
        FragmentActivity fragmentActivity2 = null;
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, super.getFeedView());
        }
        frameLayout.addView(super.getFeedView());
        int iIntValue = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LJIILLIIL().LIZ), R.layout.__res_0x7f0d31c4, frameLayout, false);
        frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C0ZF3 c0zf3 = LJIILLIIL().LJIILJJIL;
        if (c0zf3 != null && (c0zif = this.j) != null) {
            Context context = LJIILLIIL().LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && (tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ.LJJJI(fragmentActivity)) != null && (numValueOf = Integer.valueOf(tabFeedManagerLJJJI.z80(LJJIIJZLJL()))) != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            C0ZKC c0zkc = new C0ZKC();
            c0zkc.LIZIZ = new ALambdaS69S0001000_21(iIntValue, 1);
            c0zkc.LIZ = new ALambdaS69S0001000_21(iIntValue, 2);
            C0ZHR c0zhrLIZ = C901440ZHv.LIZ(LJIILLIIL());
            if (c0zhrLIZ != null && (buildContainerConfigLIZJ2 = c0zhrLIZ.LIZJ()) != null) {
                enterFrom = buildContainerConfigLIZJ2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (!TextUtils.isEmpty(enterFrom)) {
                C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(LJIILLIIL());
                if (c0zhrLIZ2 == null || (buildContainerConfigLIZJ = c0zhrLIZ2.LIZJ()) == null || (strLJIIJJI = buildContainerConfigLIZJ.getEnterFrom()) == null) {
                    strLJIIJJI = "";
                }
            } else {
                strLJIIJJI = C0YNF.LJIIJJI(LJIILLIIL().LIZ);
            }
            c0zkc.LIZJ = strLJIIJJI;
            c0zkc.LIZLLL = "ecommerce_shop";
            final C1193370h3E c1193370h3E = new C1193370h3E(new InterfaceC1193390h3G() { // from class: X.0ZIU
                @Override // X.InterfaceC1193390h3G
                public final void scrollToTop() {
                    List<FeedStructModel> flatList;
                    FeedStructModel feedStructModel;
                    this.LIZ.LJJIJ();
                    FeedModel feedModel = c0zf3.s;
                    if (feedModel != null && (flatList = feedModel.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) flatList)) != null) {
                        c0zf3.h(feedStructModel);
                    }
                }
            }, c0zkc, c0zf3.b, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0zif, 96);
            TimonTransmit.android_view_View_post(c0zf3.b, new Runnable() { // from class: X.0ZIL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1196770h8i<C0ZJ2> c1196770h8i = this.a.LJIILLIIL().LJII;
                    if (c1196770h8i != null) {
                        c1196770h8i.LIZ(this.a.LJIILLIIL().LIZIZ, new AObjectS77S0200000_21(this.a, c1193370h3E, 31));
                    }
                }
            });
        }
        ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
        if (iLegouGoldBoosterBizService != null) {
            FragmentActivity fragmentActivity3 = LJIILLIIL().LIZJ;
            if (fragmentActivity3 instanceof FragmentActivity) {
                fragmentActivity2 = fragmentActivity3;
            }
            iLegouGoldBoosterBizService.onPendentShow(fragmentActivity2, new ALambdaS477S0200000_4(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 17));
        }
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHQ, X.InterfaceC901380ZHp
    public final /* bridge */ /* synthetic */ void LJJIZ(C898510Z6o c898510Z6o) {
        LJJIZ(c898510Z6o);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
    public final void LJJII(C0ZF3 c0zf3) {
        super.LJJII(c0zf3);
        if (c0zf3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0zf3.b, R.id.w33);
            this.f9541m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0zf3.b, R.id.z2u);
            c0zf3.LJJIIZI().setPadding(0, 0, 0, 0);
            c0zf3.LJJIIZI().setClipToPadding(false);
            C0ZII.LIZ(c0zf3, false);
            if (C1176270gbe.LJIJJ) {
                LJIILLIIL().getClass();
                int iLIZIZ = C1184560gp1.LIZIZ(LJIILLIIL().LIZ, R.color.__res_0x7f061a70, 16, false);
                LJIILLIIL().getClass();
                int iLIZIZ2 = C1184560gp1.LIZIZ(LJIILLIIL().LIZ, R.color.__res_0x7f061a6e, 16, false);
                View view = this.f9541m;
                if (view != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iLIZIZ, iLIZIZ, iLIZIZ2});
                    gradientDrawable.setShape(0);
                    gradientDrawable.setGradientType(0);
                    view.setBackground(gradientDrawable);
                    view.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) C938603ev.LIZ(100);
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
            if (LJJIIZ()) {
                c0zf3.LJJIIZ().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIILLIIL().LIZ, R.color.__res_0x7f0617d4);
            } else {
                c0zf3.LJJIIZ().b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIILLIIL().LIZ, R.color.__res_0x7f060198);
            }
            final C0ZIF c0zif = new C0ZIF(c0zf3);
            c0zf3.J(new C900590ZEo() { // from class: X.0ZIE
                @Override // X.C900590ZEo, X.C0ZFA
                public final void onScrollStateChanged(int i) {
                    C1178130gee c1178130geeLJJJJLL;
                    FragmentActivity fragmentActivity = this.LJIILLIIL().LIZJ;
                    if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
                        EcommerceService.LIZ.getClass();
                        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                        if (ecommerceServiceLIZIZ != null && (c1178130geeLJJJJLL = ecommerceServiceLIZIZ.LJJJJLL()) != null) {
                            c1178130geeLJJJJLL.LJ(fragmentActivity, i, null);
                        }
                        ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
                        if (iLegouGoldBoosterBizService != null) {
                            ILegouGoldBoosterBizService.DefaultImpls.setScrollState$default(iLegouGoldBoosterBizService, fragmentActivity, i, false, 4, null);
                        }
                    }
                }

                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    ViewGroup.LayoutParams layoutParams2;
                    FeedModel feedModel;
                    List<FeedStructModel> flatList;
                    String asString;
                    JsonObject jsonObjectLIZ;
                    JsonElement jsonElement;
                    if (i2 != 0) {
                        c0zif.Va();
                    }
                    ShopCachalotViewModule shopCachalotViewModule = this;
                    C0ZIF c0zif2 = shopCachalotViewModule.j;
                    int iOh = 0;
                    if (c0zif2 != null) {
                        int i3 = shopCachalotViewModule.o;
                        if (i3 == -1) {
                            C0ZF3 c0zf32 = shopCachalotViewModule.h;
                            if (c0zf32 != null && (feedModel = c0zf32.s) != null && (flatList = feedModel.getFlatList()) != null) {
                                int size = flatList.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    RenderInfoItem renderInfoItem = flatList.get(i4).getRenderInfoItem();
                                    if (renderInfoItem == null || (jsonObjectLIZ = renderInfoItem.LIZ()) == null || (jsonElement = jsonObjectLIZ.get("type")) == null || (asString = jsonElement.getAsString()) == null) {
                                        asString = "";
                                    }
                                    if (Intrinsics.areEqual(asString, "1060")) {
                                        shopCachalotViewModule.o = i4;
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            i3 = shopCachalotViewModule.o;
                        }
                        iOh = c0zif2.oh(0, i3);
                    }
                    View view2 = this.f9541m;
                    if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                        layoutParams2.height = iOh + ((int) C938603ev.LIZ(80));
                    }
                }
            });
            c0zf3.Z(new Runnable() { // from class: X.0ZIl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0zif.Va();
                }
            });
            this.j = c0zif;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHQ
    /* renamed from: LJIJJLI */
    public final void LJJIZ(C898510Z6o data) {
        ScrollBackgroundManager scrollBackgroundManagerLJJII;
        TabFeedManager tabFeedManagerLJJJI;
        int iIntValue;
        Map<C901560ZIh, SearchBackgroundConfig> map;
        int resultBackgroundBlankOffset;
        SearchResultBackgroundConfig searchResultBackgroundConfig;
        Integer feedMarginTop;
        SearchResultBackgroundConfig searchResultBackgroundConfig2;
        Integer numValueOf;
        Unit unit;
        SearchResultParam searchResultParam;
        boolean z;
        String imprId;
        Intrinsics.checkNotNullParameter(data, "data");
        int iIntValue2 = 0;
        TabFeedModel tabFeedModelW40 = null;
        try {
            C0Z14 c0z14LIZ = C0YSH.LIZ(LJIILLIIL().LIZIZ);
            if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null) {
                CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                if (commodityResultParam != null && commodityResultParam.getFilterOptionId() != null) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = !Intrinsics.areEqual(searchResultParam.getEnterMethod(), "by_sort");
                if (z && z2) {
                    LogPbBean logPb = data.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    this.n = imprId;
                    C1187770guC.LIZIZ(LJIILLIIL().LIZIZ).Yk1();
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.sho1.sho134", "preProcessFilterData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        super.LJJIZ(data);
        if (((ShopOptimizeConfig) EcomShopPageOptimizeExperiment.LIZIZ.getValue()).getEnableOptimize()) {
            List<FeedStructModel> flatList = data.getFlatList();
            C0Z7U c0z7u = this.s;
            if (c0z7u != null) {
                c0z7u.LJJJIL(flatList, null);
            }
        }
        FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                scrollBackgroundManagerLJJII = iSearchBusinessServiceLIZIZ.LJJII(fragmentActivity);
            } else {
                scrollBackgroundManagerLJJII = null;
            }
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null) {
                tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ2.LJJJI(fragmentActivity);
            } else {
                tabFeedManagerLJJJI = null;
            }
            String strLJJIIJZLJL = LJJIIJZLJL();
            Context context = LJIILLIIL().LIZ;
            if ((context instanceof FragmentActivity) && context != null && tabFeedManagerLJJJI != null && (numValueOf = Integer.valueOf(tabFeedManagerLJJJI.z80(strLJJIIJZLJL))) != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            TabInfo tabInfo = new TabInfo(iIntValue, true, false, false);
            if (tabFeedManagerLJJJI != null) {
                tabFeedModelW40 = tabFeedManagerLJJJI.w40(strLJJIIJZLJL);
            }
            tabInfo.LJ = tabFeedModelW40;
            boolean zIsSearchAmbientRefactorEnable = C1IUN.LIZJ.LLZILL().isSearchAmbientRefactorEnable();
            this.o = -1;
            this.f9542t = C898070Z4w.LIZ(data);
            View view = LJIILLIIL().LJFF;
            if (view != null) {
                SearchBackgroundConfig searchBackgroundConfig = this.f9542t;
                if (searchBackgroundConfig != null && (searchResultBackgroundConfig2 = searchBackgroundConfig.getSearchResultBackgroundConfig()) != null) {
                    resultBackgroundBlankOffset = searchResultBackgroundConfig2.getResultBackgroundBlankOffset();
                } else {
                    resultBackgroundBlankOffset = 0;
                }
                SearchBackgroundConfig searchBackgroundConfig2 = this.f9542t;
                if (searchBackgroundConfig2 != null && (searchResultBackgroundConfig = searchBackgroundConfig2.getSearchResultBackgroundConfig()) != null && (feedMarginTop = searchResultBackgroundConfig.getFeedMarginTop()) != null) {
                    iIntValue2 = feedMarginTop.intValue();
                }
                if (resultBackgroundBlankOffset <= 0) {
                    if (iIntValue2 <= 0) {
                        iIntValue2 = 6;
                    }
                    UnitExtensionKt.setMargins(view, IMExtKt.getLeftMargin(view), (int) C938603ev.LIZ(iIntValue2), IMExtKt.getRightMargin(view), IMExtKt.getBottomMargin(view));
                }
            }
            SearchBackgroundConfig searchBackgroundConfig3 = this.f9542t;
            if (searchBackgroundConfig3 != null) {
                searchBackgroundConfig3.setECSearch(LJJIIZ());
            }
            SearchBackgroundConfig searchBackgroundConfig4 = this.f9542t;
            if (searchBackgroundConfig4 != null) {
                if (zIsSearchAmbientRefactorEnable) {
                    LJJIII();
                    return;
                } else {
                    if (scrollBackgroundManagerLJJII == null) {
                        return;
                    }
                    scrollBackgroundManagerLJJII.tR(fragmentActivity, null, searchBackgroundConfig4, tabInfo, false, true, null, true);
                    return;
                }
            }
            if (C0ZIX.LIZ(LJIILLIIL().LIZ)) {
                if (scrollBackgroundManagerLJJII != null && (map = scrollBackgroundManagerLJJII.j) != null) {
                    ((HashMap) map).put(new C901560ZIh("shop"), SearchBackgroundConfigKt.LIZ());
                }
                if (zIsSearchAmbientRefactorEnable) {
                    LJJIII();
                    return;
                } else {
                    if (scrollBackgroundManagerLJJII == null) {
                        return;
                    }
                    scrollBackgroundManagerLJJII.tR(fragmentActivity, null, null, tabInfo, false, true, null, true);
                    return;
                }
            }
            if (LJJIIZ()) {
                return;
            }
            if (zIsSearchAmbientRefactorEnable) {
                LJJIII();
            } else {
                if (scrollBackgroundManagerLJJII == null) {
                    return;
                }
                scrollBackgroundManagerLJJII.tR(fragmentActivity, null, null, tabInfo, false, true, null, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012f  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r19) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule.setUserVisibleHint(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZIM] */
    public ShopCachalotViewModule(InterfaceC884600YgJ<C898510Z6o> interfaceC884600YgJ, C0YI7 c0yi7) {
        super(interfaceC884600YgJ, c0yi7);
        this.o = -1;
        this.r = new InterfaceC1182630glu() { // from class: X.0ZIM
            @Override // X.InterfaceC1182630glu
            public final void LIZ(int i, boolean z) {
            }

            @Override // X.InterfaceC1182630glu
            public final int LIZIZ() {
                return 0;
            }

            @Override // X.InterfaceC1182630glu
            public final void LJ(C1182750gm6 param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // X.InterfaceC1182630glu
            public final void LJFF(boolean z) {
            }

            @Override // X.InterfaceC1182630glu
            public final View LJI() {
                return null;
            }

            @Override // X.InterfaceC1182630glu
            @Deprecated(message = "不要直接获取RV，容器化不支持了")
            public final RecyclerView getRecyclerView() {
                return null;
            }

            @Override // X.InterfaceC1182630glu
            public final Fragment getFragment() {
                return this.LIZ.LJIILLIIL().LIZIZ;
            }

            @Override // X.InterfaceC1182630glu
            public final View LIZLLL() {
                Fragment fragment = this.LIZ.LJIILLIIL().LIZIZ;
                if (fragment != null) {
                    return fragment.getView();
                }
                return null;
            }

            @Override // X.InterfaceC1182630glu
            public final Integer getFilterOffsetPanY(View feedView) {
                Intrinsics.checkNotNullParameter(feedView, "feedView");
                return null;
            }

            @Override // X.InterfaceC1182630glu
            public final void LIZJ(SearchResultParam searchResultParam) {
                SearchBaseFragment searchBaseFragment;
                Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
                Fragment fragment = this.LIZ.LJIILLIIL().LIZIZ;
                if ((fragment instanceof C901250ZHc) && (searchBaseFragment = (SearchBaseFragment) fragment) != null) {
                    searchBaseFragment.uu(searchResultParam, null);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        DynamicDocument dynamicDocumentLJJIIJZLJL;
        C1181600gkF c1181600gkFLJJIIJZLJL;
        Unit unit;
        InterfaceC901590ZIk interfaceC901590ZIkLJJJLIIL;
        ICommodityTabScrollListener iCommodityTabScrollListenerLJJJI;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        try {
            Fragment fragment = LJIILLIIL().LIZIZ;
            SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
            FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
            companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().observe(fragment.getViewLifecycleOwner(), new C2284008qR(new ALambdaS897S0100000_13(fragment, 129)));
            PageFinder pageFinderVia = PageFinder.via(fragment);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Result.m1866constructorimpl(Boolean.valueOf(BcmSDK.LIZ.registerPageParamsProvider(pageFinderVia, new InterfaceC1175480gaN() { // from class: X.0ZHg
                @Override // X.InterfaceC1175480gaN
                public final Map<String, BcmParams> xs(String pageBtm, Map<String, BcmParams> pageParams) {
                    Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
                    Intrinsics.checkNotNullParameter(pageParams, "pageParams");
                    BcmParams bcmParams = pageParams.get("page_show");
                    if (bcmParams == null) {
                        bcmParams = new BcmParams();
                    }
                    Object obj = this.a.LJIILLIIL().LJIILL.get(C318870CVe.class);
                    String str = null;
                    if (!(obj instanceof C318870CVe)) {
                        obj = null;
                    }
                    C318870CVe c318870CVe = (C318870CVe) obj;
                    if (c318870CVe != null) {
                        str = c318870CVe.LIZ;
                    }
                    bcmParams.put("search_id", str);
                    pageParams.put("page_show", bcmParams);
                    return pageParams;
                }
            })));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.sho1.sho134", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Context context = LJIILLIIL().LIZ;
        ICommodityAnniexService.LIZ.getClass();
        ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
        if (iCommodityAnniexServiceLIZ != null) {
            Fragment fragment2 = LJIILLIIL().LIZIZ;
            View viewLJJIJL = LJJIJL();
            Intrinsics.checkNotNull(viewLJJIJL, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            dynamicDocumentLJJIIJZLJL = iCommodityAnniexServiceLIZ.LJJIIJZLJL(context, "ecommerce_shop", fragment2, (RecyclerView) viewLJJIJL);
        } else {
            dynamicDocumentLJJIIJZLJL = null;
        }
        this.p = dynamicDocumentLJJIIJZLJL;
        C0ZF3 c0zf3 = LJIILLIIL().LJIILJJIL;
        if (c0zf3 != null) {
            CachalotContext cachalotContext = c0zf3.k;
            Intrinsics.checkNotNull(cachalotContext);
            if (cachalotContext != null) {
                cachalotContext.LIZIZ(DynamicDocument.class, new ALambdaS852S0100000_21(this, 729));
            }
        }
        if (LJIJI() != null) {
            C0YI7 c0yi7LJIJI = LJIJI();
            Intrinsics.checkNotNull(c0yi7LJIJI);
            a0 a0VarLJII = c0yi7LJIJI.LJII();
            Intrinsics.checkNotNull(a0VarLJII);
            C0YI7 c0yi7LJIJI2 = LJIJI();
            Intrinsics.checkNotNull(c0yi7LJIJI2);
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) view, c0yi7LJIJI2.LIZ(), this, a0VarLJII));
        }
        if (C0ZIW.LIZ(LJIILLIIL().LIZ)) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityTabScrollListenerLJJJI = iCommodityBusinessServiceLIZ.LJJJI(LJIILLIIL().LIZJ);
            } else {
                iCommodityTabScrollListenerLJJJI = null;
            }
            this.k = iCommodityTabScrollListenerLJJJI;
            if (iCommodityTabScrollListenerLJJJI != null) {
                NestedCoordinatorLayout nestedCoordinatorLayout = (NestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.if2);
                nestedCoordinatorLayout.setDisableChildHelper(true);
                C0ZF3 c0zf32 = this.h;
                if (c0zf32 != null) {
                    c0zf32.r(new CommodityNestedCoordinatorController() { // from class: X.0ZIm
                        @Override // com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController, X.AbstractC1217050hfQ
                        public final boolean LJII(View child, View target, int i, int i2) {
                            Intrinsics.checkNotNullParameter(child, "child");
                            Intrinsics.checkNotNullParameter(target, "target");
                            return true;
                        }
                    });
                }
                Intrinsics.checkNotNull(nestedCoordinatorLayout);
                AbstractC1217050hfQ nestedCoordinatorController = nestedCoordinatorLayout.getNestedCoordinatorController();
                Intrinsics.checkNotNull(nestedCoordinatorController, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController");
                ((CommodityNestedCoordinatorController) nestedCoordinatorController).LJI = this.k;
                AbstractC1217050hfQ nestedCoordinatorController2 = nestedCoordinatorLayout.getNestedCoordinatorController();
                Intrinsics.checkNotNull(nestedCoordinatorController2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController");
                ((CommodityNestedCoordinatorController) nestedCoordinatorController2).LJIIIIZZ = this;
                AbstractC1217050hfQ nestedCoordinatorController3 = nestedCoordinatorLayout.getNestedCoordinatorController();
                Intrinsics.checkNotNull(nestedCoordinatorController3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController");
                ((CommodityNestedCoordinatorController) nestedCoordinatorController3).LJIIJ = Boolean.TRUE;
            }
        }
        C1187770guC.LIZIZ(LJIILLIIL().LIZIZ).C = LJJIIZ();
        if (C1IUN.LIZJ.LLZILL().isSearchAmbientRefactorEnable()) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (interfaceC901590ZIkLJJJLIIL = iSearchBusinessServiceLIZIZ.LJJJLIIL(LJIILLIIL().LIZJ, LJJIIJZLJL())) != null) {
                interfaceC901590ZIkLJJJLIIL.Xi0(LJIILLIIL().LIZJ, new AmbientInitConfig(null, new ALambdaS852S0100000_21(this, 727), null, this.j));
            }
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            c1181600gkFLJJIIJZLJL = ecommerceServiceLIZIZ.LJJIIJZLJL(LJIILLIIL().LIZJ);
        } else {
            c1181600gkFLJJIIJZLJL = null;
        }
        this.q = c1181600gkFLJJIIJZLJL;
        if (c1181600gkFLJJIIJZLJL == null) {
            unit = null;
        } else {
            try {
                c1181600gkFLJJIIJZLJL.Zk1(ViewModelProviders.of(LJIILLIIL().LIZJ).get(SearchKeywordViewModel.class), this.r);
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.ui.fee1.sho1.sho134", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Result.m1866constructorimpl(unit);
        C0ZK9 c0zk9 = this.q;
        if (c0zk9 != null) {
            c0zk9.dv0(new ALambdaS852S0100000_21(this, 730));
        }
        if (((ShopOptimizeConfig) EcomShopPageOptimizeExperiment.LIZIZ.getValue()).getEnableOptimize()) {
            FragmentActivity fragmentActivity2 = LJIILLIIL().LIZJ;
            Fragment fragment3 = LJIILLIIL().LIZIZ;
            C0ZF3 c0zf33 = this.h;
            if (c0zf33 != null) {
                CachalotContext cachalotContext2 = c0zf33.k;
                Intrinsics.checkNotNull(cachalotContext2);
                if (cachalotContext2 != null) {
                    View viewLJJIJL2 = LJJIJL();
                    Intrinsics.checkNotNull(viewLJJIJL2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    C0Z7U c0z7u = new C0Z7U(fragmentActivity2, (RecyclerView) viewLJJIJL2, fragment3, cachalotContext2);
                    this.s = c0z7u;
                    c0z7u.LIZ();
                    C0Z7U c0z7u2 = this.s;
                    if (c0z7u2 != null) {
                        c0z7u2.LIZIZ(true, null);
                    }
                }
            }
        }
    }
}
