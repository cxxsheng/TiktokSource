package com.ss.android.ugc.aweme.commerce.sdk.mall;

import O.O;
import X.AbstractC21647719h2;
import X.C01N6;
import X.C01ZB;
import X.C03WL;
import X.C047S;
import X.C0ND0;
import X.C0ND1;
import X.C0ND2;
import X.C0ND3;
import X.C0ND4;
import X.C0ND5;
import X.C0ND6;
import X.C0ND7;
import X.C0ND8;
import X.C0NDC;
import X.C0NDD;
import X.C0NE2;
import X.C0NE9;
import X.C0NEA;
import X.C0NEB;
import X.C0NED;
import X.C0NEG;
import X.C0NEH;
import X.C0NEJ;
import X.C0NEU;
import X.C0NEZ;
import X.C0NF3;
import X.C0NF7;
import X.C0NF8;
import X.C0NFS;
import X.C0NFX;
import X.C0NG6;
import X.C0NG8;
import X.C0NGB;
import X.C0NGF;
import X.C0NGH;
import X.C0NHZ;
import X.C0NIQ;
import X.C0NVX;
import X.C0O4A;
import X.C0OCF;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1182030gkw;
import X.C1281390jLC;
import X.C14HE;
import X.C19772012Hj;
import X.C1979507iQ;
import X.C199200ix;
import X.C199300iy;
import X.C1BJL;
import X.C1BUW;
import X.C2002107m4;
import X.C20222813xn;
import X.C20640815j1;
import X.C206600k9;
import X.C2236081CXb;
import X.C2250271Cve;
import X.C2260831DUg;
import X.C2372081Hmd;
import X.C3060010l;
import X.C409220FuP;
import X.C501750JfG;
import X.C555301zI;
import X.C5643021u;
import X.C565630M0g;
import X.C584710Mpm;
import X.C587220Mtp;
import X.C587480MuF;
import X.C587610MuS;
import X.C589050Mwm;
import X.C589380MxJ;
import X.C592080N3z;
import X.C592320N4x;
import X.C592460N5l;
import X.C593480N9j;
import X.C593520N9n;
import X.C593550N9q;
import X.C593580N9t;
import X.C594420NCz;
import X.C594460NDd;
import X.C594470NDe;
import X.C594540NDl;
import X.C594550NDm;
import X.C594560NDn;
import X.C594570NDo;
import X.C594650NDw;
import X.C594680NDz;
import X.C594920NEx;
import X.C595080NFn;
import X.C595190NFy;
import X.C595550NHi;
import X.C595640NHr;
import X.C595650NHs;
import X.C600002Fn;
import X.C616680O0p;
import X.C8364038l;
import X.C920003bv;
import X.C930390aD4;
import X.CountDownTimerC594660NDx;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC415770GBw;
import X.InterfaceC564930Lyy;
import X.InterfaceC582910Mms;
import X.InterfaceC588280MvX;
import X.InterfaceC593620N9x;
import X.InterfaceC594940NEz;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS101S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmPageClass;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.FragmentPageInstance;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.BooleanLockOpt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.optimize.MallClassOpt;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallDeliveryUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.view.MallSloganLoadingComponent;
import com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingMallLowerPriceHandler;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.TransConfig;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HomepageMallRouteAnimExperiment;
import com.ss.android.ugc.aweme.experiment.ShoppingMallOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.experiment.MainPageMobHelperImpl;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ShoppingMallEntranceFragment extends SuperMallFragment implements InterfaceC202384140t, LazyFragmentPagerAdapter.Laziable, IECNativeHomeHost, InterfaceC582910Mms, IVideoFloatManager.AutoFloatEnable, InterfaceC594940NEz {
    public boolean C1;
    public int H0;
    public InterfaceC202449143g M;
    public FeedSwipeRefreshLayout N;

    /* renamed from: O, reason: collision with root package name */
    public Fragment f9086O;
    public boolean P;
    public Long Q;
    public FrameLayout R;
    public long S;
    public Disposable T1;
    public IECNativeDataEngine V0;
    public boolean V1;
    public Map<String, String> W;

    /* renamed from: X, reason: collision with root package name */
    public String f9087X;
    public MallPopupPageStraightOutHandler Z;
    public CountDownTimerC594660NDx b1;
    public boolean p1;
    public InterfaceC588280MvX p2;
    public boolean u2;
    public boolean v2;
    public boolean y1;
    public final C594570NDo T = new C594570NDo();
    public String U = "";
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 858));

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f9088Y = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 856));
    public final MallSloganLoadingComponent L0 = new MallSloganLoadingComponent();
    public final ASListenerS7S0100000_14 P0 = new ASListenerS7S0100000_14(this, 25);
    public long g1 = -1;
    public final MallClassOpt u1 = new MallClassOpt();
    public final C19772012Hj v1 = new C19772012Hj();
    public final Lazy x1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(171));
    public final ShoppingMallLowerPriceHandler H1 = new ShoppingMallLowerPriceHandler();
    public String L1 = "";
    public final C594680NDz P1 = new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0NDz
        @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
        public final void onRefresh() {
            this.a.wW(true);
            MainPageMobHelperImpl.LIZIZ().LIZ(null, 37);
            this.a.sW(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_source", "bottom_tab")), true);
        }
    };
    public final AConsumerS101S0100000_14 b2 = new AConsumerS101S0100000_14(this, 112);
    public final Lazy g2 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(529));

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void CB(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment H4() {
        return this;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jo() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jv() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Lm() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void RE() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Uh() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Vs() {
    }

    @Override // X.InterfaceC594940NEz
    public final boolean eq() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment ft() {
        return this;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        return "xtab_homepage";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/ShoppingMallEntranceFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShoppingMallEntranceFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void gf() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final InterfaceC564930Lyy j6() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void notifySearchCardHeight(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean oO() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void onNAStraightOutRenderEnd() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O
    public final void vV(long j) {
    }

    @Override // X.InterfaceC582910Mms
    public final boolean xe() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean JB() {
        return C0NEH.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Fragment KV() {
        return this.f9086O;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final C587220Mtp LLIIIL() {
        return this.n;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Qg() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final boolean Rc() {
        return this.G;
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment hD() {
        return this.f9086O;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final boolean GV() {
        return lS();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void xh() {
        C2250271Cve.LIZIZ.LJJIII();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final String DS() {
        MallLiveWindowComponent mallLiveWindowComponentRW = rW();
        if (mallLiveWindowComponentRW.LIZLLL) {
            return mallLiveWindowComponentRW.LJIIIIZZ;
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> G9() {
        TransConfig transConfigLJFF = C616680O0p.LJFF();
        if (transConfigLJFF != null) {
            return transConfigLJFF.getTransMap();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jw() {
        FrameTabReporter.LJI(37, "failed", "", "", null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View LLLLII() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.getTabView("homepage_mall");
        }
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final View LLLLIIL() {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.f9086O;
        if (!(activityResultCaller instanceof IECNativeHomeContainer) || (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) == null) {
            return null;
        }
        return iECNativeHomeContainer.LLLLIIL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final C0OCF ks() {
        return new C0OCF(getContext());
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void mn() {
        wW(true);
        sW(new LinkedHashMap(), false);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIJ();
        }
    }

    public final C0NEB pW() {
        return (C0NEB) this.g2.getValue();
    }

    public final MallLiveWindowComponent rW() {
        return (MallLiveWindowComponent) this.f9088Y.getValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void v5() {
        FrameTabReporter.LJI(37, "success", "", "", null);
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(new BtmPageClass(ShoppingMallEntranceFragment.class, "", "a1.b1923", true, true, true));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void L1() {
        C1BJL mPFBottom2TabReplaceAbility = EzHomePage.getMPFBottom2TabReplaceAbility();
        if (mPFBottom2TabReplaceAbility != null) {
            mPFBottom2TabReplaceAbility.Li0(new C20640815j1("homepage_mall", "long_press_tab_by_mall_lynx_mask_guide", "homepage_familiar"));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void firstScreenInteractive() {
        C1281390jLC c1281390jLC = new C1281390jLC(this.r, this.v, null);
        C594540NDl.LIZ.getClass();
        C594540NDl.LIZ(c1281390jLC);
    }

    public final void hW() {
        this.l.put("delivery_unique_id", "");
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("delivery_unique_id", "");
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void pg() {
        C409220FuP.LIZ.getClass();
        if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
            C0NF7.LIZ("1111868");
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showLoading() {
        View view = getView();
        if (view != null) {
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 54), view);
        }
        this.L0.LJII();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showNormal() {
        this.L0.LJFF();
        wW(false);
        if (C1027390cjW.LIZ(this.d)) {
            C1BUW c1buw = C1BUW.LIZIZ;
            String str = this.d;
            Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
            c1buw.LIZLLL(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final boolean sr() {
        C0NEU c0neu;
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (c0neu = (C0NEU) activityResultCaller) != null) {
            return c0neu.us();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean w2() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (!this.V1 && (topActivity instanceof IMainActivity) && lS()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final HashMap<String, String> CV() {
        long jLongValue;
        Long l = this.Q;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("res_version", String.valueOf(jLongValue)), TuplesKt.to("is_native_mall", ProfileManager.VERSION));
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean gD() {
        C0NIQ.LIZ.getClass();
        String strLJFF = C0NIQ.LJFF(C0NIQ.LIZIZ());
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getThemeDarkOrLight: theme=");
        sb.append(strLJFF);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        return Intrinsics.areEqual(strLJFF, "dark");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean isDarkMode() {
        boolean zGD;
        IECNativeHomeContainer iECNativeHomeContainer;
        if (C593520N9n.LIZ()) {
            ActivityResultCaller activityResultCaller = this.f9086O;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                zGD = iECNativeHomeContainer.kc();
            } else {
                zGD = C0NF8.LIZ("xtab_homepage");
            }
        } else {
            zGD = gD();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDarkMode=");
        sb.append(zGD);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        return zGD;
    }

    public final Bundle oW() {
        Activity activity;
        Intent intent;
        if (C0NEH.LIZIZ && !this.y1) {
            return new Bundle();
        }
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getExtras();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStart();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onStart()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        if (lS()) {
            ActivityResultCaller activityResultCaller = this.f9086O;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                iECNativeHomeContainer.Au();
            }
            this.H1.setInMall(true);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStop();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onStop()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.F8();
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIILIIL();
        }
        this.H1.setInMall(false);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void ue() {
        FrameTabReporter.LJI(37, "start", "", "", null);
        C409220FuP.LIZ.getClass();
        if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
            C0NF7.LIZ("1111868");
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final FrameLayout E7() {
        View view;
        FrameLayout frameLayout;
        FrameLayout.LayoutParams layoutParams;
        if (this.o == null || (view = getView()) == null || (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qf5)) == null) {
            return null;
        }
        frameLayout.setVisibility(0);
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        int iLJIIIZ = C14HE.LJIIIZ(activity);
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.bottomMargin = C047S.LIZ(Integer.valueOf(iLJIIIZ));
        }
        return frameLayout;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        Aweme awemeAl1;
        String aid;
        FragmentActivity activity;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isVisible", Boolean.valueOf(this.u2));
        String str = this.r;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("lastScene", str);
        String str3 = this.v;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMap.put("enterMethod", str2);
        Fragment parentFragment = getParentFragment();
        Long lValueOf = null;
        if (parentFragment != null && (activity = parentFragment.getActivity()) != null) {
            awemeAl1 = C2002107m4.al1(activity);
        } else {
            awemeAl1 = null;
        }
        Map mapLIZ = RV().LIZ(this.r, this.v, false);
        if (mapLIZ != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ);
            Map<String, String> map = MallRecommendInfoHelper.LJFF;
            C03WL.LIZ(awemeAl1, mutableMap);
            linkedHashMap.put("recommendInfo", mutableMap);
        }
        if (awemeAl1 != null) {
            if (awemeAl1.isLive()) {
                IRoom liveRoom = awemeAl1.getLiveRoom();
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                }
                aid = String.valueOf(lValueOf);
            } else {
                aid = awemeAl1.getAid();
            }
            linkedHashMap.put("groupId", aid);
        }
        return linkedHashMap;
    }

    public final void jW() {
        String str;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.Z;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LIZ();
        }
        Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandlerLIZ = C0NGB.LIZ(this);
        this.Z = mallPopupPageStraightOutHandlerLIZ;
        if (mallPopupPageStraightOutHandlerLIZ != null) {
            Object obj = this.l.get("enter_from");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            mallPopupPageStraightOutHandlerLIZ.LIZLLL = str;
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler2 = this.Z;
        if (mallPopupPageStraightOutHandler2 != null) {
            mallPopupPageStraightOutHandler2.LJ = "xtab_homepage";
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler3 = this.Z;
        if (mallPopupPageStraightOutHandler3 != null) {
            mallPopupPageStraightOutHandler3.LJIIIIZZ = "top";
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler4 = this.Z;
        if (mallPopupPageStraightOutHandler4 != null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            mallPopupPageStraightOutHandler4.LJFF = strValueOf;
        }
        this.H0 = ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 853))).intValue();
        C5643021u.LIZIZ(new ALambdaS845S0100000_14(this, 854));
    }

    public final void mW() {
        long jLongValue;
        C0NEB c0nebPW;
        if (lS()) {
            ECPrefetchSetting.LIZ.getClass();
            Long lLJI = ECPrefetchSetting.LIZ().LJI();
            if (lLJI != null) {
                jLongValue = lLJI.longValue() * 1000;
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (this.g1 > -1 && System.currentTimeMillis() - this.g1 > jLongValue && (c0nebPW = pW()) != null) {
                c0nebPW.LJII(new C0NEA());
            }
        }
        ((InterfaceC415770GBw) this.x1.getValue()).start();
        C2372081Hmd.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onDestroy()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.onDestroy();
        }
        super.onDestroy();
        Disposable disposable = this.T1;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
        C0NEZ.LIZ.getClass();
        EventCenter.unregisterJsEventSubscriber("ec.event.getPitayaSingleFeature", C0NEZ.LIZIZ);
        CountDownTimerC594660NDx countDownTimerC594660NDx = this.b1;
        if (countDownTimerC594660NDx != null) {
            countDownTimerC594660NDx.cancel();
        }
        C0NVX.LIZ.getClass();
        C0NVX.LIZLLL(MALLSCENE.MALLSCENE_UNKNOWN);
        rW().onDestroy();
        ((C0NE9) this.V.getValue()).onDestroy();
        aN(new AnonymousClass2(this));
        this.L0.LJ();
        DataEngineMap.LIZ.getClass();
        DataEngineMap.LIZIZ("top_xtab");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onResume();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onResume()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        String string = null;
        if (lS()) {
            mW();
            ActivityResultCaller activityResultCaller = this.f9086O;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                iECNativeHomeContainer.parentResume();
            }
            vW(true);
            C0NVX c0nvx = C0NVX.LIZ;
            MALLSCENE mallscene = MALLSCENE.MALLSCENE_NATIVE;
            c0nvx.getClass();
            C0NVX.LIZLLL(mallscene);
            C0NVX.LIZJ(this.L1);
            rW().LJIIJ();
            this.H1.setInMall(true);
        }
        if (this.C1) {
            View view = getView();
            Bundle bundleOW = oW();
            if (bundleOW != null) {
                string = bundleOW.getString("schema");
            }
            C594920NEx.LIZ(view, string, false, true);
            this.C1 = false;
        }
        ECWidgetServiceImpl.LJFF().LIZJ(3, null, null);
    }

    public final void yW() {
        C0ND0.LIZ.getClass();
        C594420NCz c594420NCzLIZ = C0ND0.LIZ();
        Long lLIZIZ = c594420NCzLIZ.LIZIZ();
        if (lLIZIZ != null) {
            long jLongValue = lLIZIZ.longValue();
            if (jLongValue > 0) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" open gc restrain , time is ");
                sb.append(jLongValue);
                ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
                C2372081Hmd.LIZ(jLongValue, null);
            }
        }
        Long lLIZ = c594420NCzLIZ.LIZ();
        if (lLIZ != null) {
            long jLongValue2 = lLIZ.longValue();
            if (jLongValue2 > 0) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" open cpu turbo  , time is ");
                sb2.append(jLongValue2);
                ECMallLogUtil.LIZLLL(c589380MxJ2, StringBuilderCache.release(sb2));
                C2372081Hmd.LIZLLL(jLongValue2);
            }
        }
    }

    public final void zW() throws JSONException {
        IECNativeHomeContainer iECNativeHomeContainer;
        IECNativeDataEngine iECNativeDataEngine = this.V0;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIJI();
        }
        IECNativeDataEngine iECNativeDataEngine2 = this.V0;
        if (iECNativeDataEngine2 != null) {
            iECNativeDataEngine2.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(250));
        }
        EntranceLynxEnvHelper.LIZ.getClass();
        EntranceLynxEnvHelper.LIZIZ();
        if (C01ZB.LIZ) {
            EntranceLynxEnvHelper.LIZJ();
        }
        IECNativeDataEngine iECNativeDataEngine3 = this.V0;
        if (iECNativeDataEngine3 != null) {
            iECNativeDataEngine3.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(251));
        }
        if (this.f9086O == null) {
            Fragment fragmentKW = kW(null, this.W, null);
            if (fragmentKW == null) {
                return;
            } else {
                this.f9086O = fragmentKW;
            }
        }
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.LJLZ(this.P0);
        }
        final Fragment fragment = this.f9086O;
        if (fragment != null) {
            yW();
            if (HomepageMallRouteAnimExperiment.isOpen()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0NDq
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int b = R.id.qbb;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.isAdded()) {
                            return;
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(this.b, fragment);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                });
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.qbb, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0NDz] */
    public ShoppingMallEntranceFragment() {
        tW();
        Object obj = this.l.get("enter_from");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            iECNativeHomeServiceLJIILJJIL.LJIIIZ();
            C593580N9t.LIZ.LIZ("a1.b1923.c0.d0");
        }
        this.v2 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ZV() {
        /*
            r36 = this;
            r8 = r36
            super.ZV()
            long r0 = r8.u
            long r2 = r8.f9091t
            long r0 = r0 - r2
            java.util.Map<java.lang.String, java.lang.Object> r3 = r8.l
            java.lang.String r2 = "enter_with_toast"
            java.lang.Object r7 = r3.get(r2)
            boolean r2 = r7 instanceof java.lang.String
            r11 = 0
            if (r2 == 0) goto Lcf
            java.lang.String r7 = (java.lang.String) r7
        L19:
            java.lang.String r30 = "0"
            if (r7 != 0) goto L1f
            r7 = r30
        L1f:
            java.util.Map<java.lang.String, java.lang.Object> r3 = r8.l
            java.lang.String r2 = "is_toast_showing"
            java.lang.Object r3 = r3.get(r2)
            boolean r2 = r3 instanceof java.lang.String
            if (r2 == 0) goto L31
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L31
            r30 = r3
        L31:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.l
            java.lang.String r6 = "xtab_toast_info"
            boolean r2 = r2.containsKey(r6)
            if (r2 == 0) goto Lcc
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.l
            java.lang.Object r10 = r2.get(r6)
            boolean r2 = r10 instanceof java.lang.String
            if (r2 == 0) goto Lcc
            java.lang.String r10 = (java.lang.String) r10
        L47:
            java.util.HashMap r5 = r8.CV()
            java.util.Map<java.lang.String, java.lang.Object> r2 = r8.l
            java.lang.String r4 = "delivery_unique_id"
            java.lang.Object r3 = r2.get(r4)
            boolean r2 = r3 instanceof java.lang.String
            if (r2 == 0) goto L58
            r11 = r3
        L58:
            java.lang.String r9 = ""
            if (r11 != 0) goto L5d
            r11 = r9
        L5d:
            r5.put(r4, r11)
            java.lang.String r12 = r8.r
            java.lang.String r3 = r8.v
            java.lang.String r2 = "click_ecom_tab"
            boolean r2 = android.text.TextUtils.equals(r3, r2)
            if (r2 == 0) goto Lc9
            java.lang.String r4 = "click"
        L6e:
            java.lang.String r11 = r8.A
            java.lang.String r3 = r8.y
            if (r3 != 0) goto L75
            r3 = r9
        L75:
            java.lang.String r2 = r8.z
            X.0NFY r14 = new X.0NFY
            r15 = 0
            r34 = 0
            java.lang.String r9 = r8.w
            boolean r13 = X.C01ZB.LIZ
            if (r13 == 0) goto L84
            java.lang.String r10 = r8.x
        L84:
            r29 = 63231(0xf6ff, float:8.8606E-41)
            r16 = r15
            r17 = r15
            r18 = r15
            r19 = r15
            r20 = r15
            r22 = r15
            r23 = r15
            r25 = r15
            r26 = r15
            r27 = r15
            r28 = r15
            r21 = r9
            r24 = r10
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            java.lang.String r32 = r8.OV()
            r35 = 2048(0x800, float:2.87E-42)
            r22 = r12
            r23 = r0
            r25 = r4
            r26 = r11
            r27 = r3
            r28 = r2
            r29 = r7
            r31 = r14
            r33 = r5
            X.C0NFX.LIZIZ(r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r0 = X.C01ZB.LJ
            if (r0 == 0) goto Lc8
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.l
            r0.remove(r6)
        Lc8:
            return
        Lc9:
            java.lang.String r4 = r8.v
            goto L6e
        Lcc:
            r10 = r11
            goto L47
        Lcf:
            r7 = r11
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment.ZV():void");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> getQueryMap() {
        Aweme awemeAl1;
        Long lValueOf;
        Map mutableMap = null;
        if (getActivity() != null) {
            awemeAl1 = C2002107m4.al1(getActivity());
        } else {
            awemeAl1 = null;
        }
        Map<String, Object> map = this.l;
        String str = "";
        if (getActivity() != null) {
            if (awemeAl1 != null) {
                if (awemeAl1.isLive()) {
                    IRoom liveRoom = awemeAl1.getLiveRoom();
                    if (liveRoom != null) {
                        lValueOf = Long.valueOf(liveRoom.getId());
                    } else {
                        lValueOf = null;
                    }
                    map.put("group_id", String.valueOf(lValueOf));
                } else {
                    String aid = awemeAl1.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map.put("group_id", aid);
                }
            } else if (map.get("group_id") == null) {
                map.put("group_id", "");
            }
        }
        String str2 = this.r;
        if (str2 != null) {
            str = str2;
        }
        map.put("last_scene", str);
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.Z;
        if (mallPopupPageStraightOutHandler == null) {
            Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
            map.putAll(C0NGB.LIZJ());
        } else {
            mallPopupPageStraightOutHandler.LJIIL(map);
        }
        if (C01ZB.LIZIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", "saas__mall_aweme_hotsoon");
            map.put(Scene.SCENE_SERVICE, linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("name", "product_list");
            map.put("block", linkedHashMap2);
        }
        Map mapLIZ = RV().LIZ(this.r, this.v, true);
        if (mapLIZ != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) != null) {
            Map<String, String> map2 = MallRecommendInfoHelper.LJFF;
            C03WL.LIZ(awemeAl1, mutableMap);
        }
        if (!C01ZB.LIZ && mutableMap != null && (!mutableMap.isEmpty())) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.putAll(map);
            linkedHashMap3.putAll(mutableMap);
            return linkedHashMap3;
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC594940NEz
    public final boolean lS() {
        Integer numValueOf;
        IMFPageAbility iMFPageAbility;
        if (getActivity() == null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "isInMall = false, activity is null");
            return false;
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityRequireActivity);
        if (Intrinsics.areEqual(abstractC21647719h2LIZ.j, "HOME") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.XP0() == 37) {
            return true;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInMall = false, state = ");
        sb.append(getLifecycle().getCurrentState());
        sb.append(", isVisible = ");
        sb.append(isVisible());
        sb.append(", currentBottomTabName = ");
        sb.append(abstractC21647719h2LIZ.j);
        sb.append(", currentPageType = ");
        IMFPageAbility iMFPageAbility2 = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility2 != null) {
            numValueOf = Integer.valueOf(iMFPageAbility2.XP0());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onPause();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onPause()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        this.T.getClass();
        ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "MallCrashListener start remove listener ");
        this.u1.LIZIZ();
        String str = this.f9087X;
        if (str != null) {
            MallDeliveryUtil.LIZ(str);
        }
        C2372081Hmd.LIZJ();
        this.g1 = System.currentTimeMillis();
        ActivityResultCaller activityResultCaller = this.f9086O;
        String string = null;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.parentPause();
        }
        vW(false);
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_UNKNOWN;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        MallLiveWindowComponent mallLiveWindowComponentRW = rW();
        if (!(mallLiveWindowComponentRW instanceof C0NE9)) {
            mallLiveWindowComponentRW = null;
        }
        if (mallLiveWindowComponentRW != null && !mallLiveWindowComponentRW.LJIIIZ) {
            mallLiveWindowComponentRW.LJIILIIL(true);
        }
        MixedMallPreloadUtil.LIZ.getClass();
        View view = getView();
        Bundle bundleOW = oW();
        if (bundleOW != null) {
            string = bundleOW.getString("schema");
        }
        C594920NEx.LIZ(view, string, true, true);
        this.H1.setInMall(false);
    }

    public final void tW() {
        Map<String, Object> transMap;
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", C0NFX.LIZ()), TuplesKt.to("page_name", "xtab_homepage"));
        Intrinsics.checkNotNullParameter(mapMutableMapOf, "<set-?>");
        this.l = mapMutableMapOf;
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            this.l.put("ec_device_score", String.valueOf(fLIZ.floatValue()));
        }
        TransConfig transConfigLJFF = C616680O0p.LJFF();
        if (transConfigLJFF != null && (transMap = transConfigLJFF.getTransMap()) != null) {
            try {
                this.l.put(MiPushMessage.KEY_EXTRA, Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600002Fn.LIZLLL(transMap))));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.sho35", "inqittem1", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "MallIconUtils transMap json error.");
            }
        }
        this.l.put("skin_sp_name", "js_kv_methods_20191113");
        this.l.put("skin_sp_key", "ecom_skin_config_v1");
        EV();
        C593480N9j.LIZ(this.l);
        C593550N9q.LIZ(this.l);
        FV("xtab_homepage");
        MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
        Map<String, Object> map = this.l;
        mixedMallPreloadUtil.getClass();
        MixedMallPreloadUtil.LJIIIIZZ(map);
        TV();
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.M = interfaceC202449143g;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLJJIJIL(Object obj) {
        this.v1.LIZIZ(this, obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O2(Object obj) {
        this.v1.LIZ(obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> p0(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ShoppingMallEntranceFragment.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ShoppingMallEntranceFragment shoppingMallEntranceFragment = (ShoppingMallEntranceFragment) this.receiver;
            C594460NDd c594460NDd = shoppingMallEntranceFragment.o;
            if (c594460NDd != null) {
                boolean zIsDarkMode = shoppingMallEntranceFragment.isDarkMode();
                c594460NDd.LJII = zIsDarkMode;
                if (zIsDarkMode && c594460NDd.LJIIIIZZ) {
                    View view = c594460NDd.LJI;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = c594460NDd.LJI;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment$onDestroy$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ShoppingMallEntranceFragment.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ShoppingMallEntranceFragment shoppingMallEntranceFragment = (ShoppingMallEntranceFragment) this.receiver;
            C594460NDd c594460NDd = shoppingMallEntranceFragment.o;
            if (c594460NDd != null) {
                boolean zIsDarkMode = shoppingMallEntranceFragment.isDarkMode();
                c594460NDd.LJII = zIsDarkMode;
                if (zIsDarkMode && c594460NDd.LJIIIIZZ) {
                    View view = c594460NDd.LJI;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = c594460NDd.LJI;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLLZI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJI.LIZ(id);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void MC(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void OK(Bundle bundle) {
        this.y1 = C1027390cjW.LIZ(bundle.getString("schema", ""));
    }

    @Override // X.InterfaceC594940NEz
    public final void Yd(String dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        MallLiveWindowComponent mallLiveWindowComponentRW = rW();
        mallLiveWindowComponentRW.getClass();
        mallLiveWindowComponentRW.LJIILL(dialogKey);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Zv(int i) {
        View view;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null && (view = c594460NDd.LJ) != null) {
            view.setBackgroundColor(i);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void aN(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void ak(boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.EC(z);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void j3(int i) {
        View view = getView();
        if (view != null) {
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 54), view);
        }
        this.L0.LIZ(i);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LIZ(this.f9086O, newConfig);
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIIZ(this.n.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            this.f9091t = System.currentTimeMillis();
            this.y = C0O4A.LIZLLL;
        }
        vW(z);
        this.u2 = z;
        InterfaceC588280MvX interfaceC588280MvX = this.p2;
        if (interfaceC588280MvX != null) {
            interfaceC588280MvX.LIZLLL(z);
        }
    }

    public final void vW(boolean z) {
        if (z) {
            CountDownTimerC594660NDx countDownTimerC594660NDx = this.b1;
            if (countDownTimerC594660NDx != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC594660NDx);
                countDownTimerC594660NDx.start();
                return;
            }
            return;
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx2 = this.b1;
        if (countDownTimerC594660NDx2 != null) {
            countDownTimerC594660NDx2.cancel();
        }
        ((InterfaceC415770GBw) this.x1.getValue()).pause();
    }

    public final void wW(boolean z) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.N;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(z);
        }
        if (!z) {
            EventBusWrapper.post(new C20222813xn());
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O3(boolean z) {
        ImmersionBar immersionBarWith;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            boolean zIsDarkMode = isDarkMode();
            c594460NDd.LJII = zIsDarkMode;
            if (zIsDarkMode && c594460NDd.LJIIIIZZ) {
                View view = c594460NDd.LJI;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = c594460NDd.LJI;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (immersionBarWith = ImmersionBar.with(activity)) != null) {
            immersionBarWith.statusBarDarkFont(!z);
            immersionBarWith.init();
        }
    }

    public final void lW(String str) {
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        if (Intrinsics.areEqual(this.f9087X, str)) {
            return;
        }
        this.f9087X = str;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
            mallDeliveryMonitorLJ.LJFF(str, "mall_enter_time");
            mallDeliveryMonitorLJ.LJFF(str, "force_refresh_start_time");
        }
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.N;
        if (feedSwipeRefreshLayout != null && feedSwipeRefreshLayout.isRefreshing()) {
            return false;
        }
        wW(true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("refresh_source", "bottom_tab");
        }
        sW(linkedHashMap, true);
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchRenderFinishEvent(C1182030gkw event) {
        InterfaceC593620N9x interfaceC593620N9x;
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityResultCaller activityResultCaller = this.f9086O;
        String string = null;
        if ((activityResultCaller instanceof InterfaceC593620N9x) && (interfaceC593620N9x = (InterfaceC593620N9x) activityResultCaller) != null) {
            interfaceC593620N9x.LLZZZIL();
        }
        Bundle bundleOW = oW();
        if (bundleOW != null) {
            string = bundleOW.getString("schema");
        }
        if (C594920NEx.LIZIZ(string)) {
            showNormal();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showError(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        wW(false);
        View view = getView();
        if (view != null) {
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 54), view);
        }
        this.L0.LJI();
    }

    @Override // X.InterfaceC594940NEz
    public final void t9(Map<String, Object> data) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(data, "data");
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.z6(data);
        }
        rW().LJIIIZ(data);
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.Z;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LJIIIIZZ();
        }
    }

    public final void nW(String paramString) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(paramString, "paramString");
        try {
            Object obj = this.l.get("enter_from");
            tW();
            if (obj != null) {
                this.l.put("enter_from", obj);
            }
            Uri uri = Uri.parse(O.C("schema://mall/xtab?", paramString));
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                Map<String, Object> map = this.l;
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                map.put(str, queryParameter);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.sho35", "fil1par12q", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "fill params error");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTabChanged(X.C1008700cFN r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment.onTabChanged(X.0cFN):void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String strCurrentShowTab;
        boolean z;
        Uri uriLJ;
        String queryParameter;
        String query;
        Object objValueOf;
        DataEngineWrapper dataEngine;
        NativeMallGeckoHelper nativeMallGeckoHelperLJFF;
        Long lLJI;
        String string;
        String queryParameter2;
        String query2;
        String string2;
        String string3;
        C0NEB c0nebPW;
        C0NEB c0nebPW2;
        C0NEB c0nebPW3;
        C0NEB c0nebPW4;
        long jLongValue;
        Long lLIZIZ;
        C0NEB c0nebPW5;
        C0NEB c0nebPW6;
        C0NEB c0nebPW7;
        C0NEB c0nebPW8;
        C0NEB c0nebPW9;
        String string4;
        Unit unit;
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, "a1.b1923", true, true, true, null));
        Lazy lazy = ShoppingMallOptExperiment.LIZ;
        Keva.getRepo("ab_repo_cold_boot").storeLong("key_last_enter_shopping_time", System.currentTimeMillis());
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("tab_position", "top");
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
        super.onCreate(bundle);
        Bundle bundleOW = oW();
        if (bundleOW != null && (string4 = bundleOW.getString("schema", "")) != null && string4.length() > 0) {
            try {
                String queryParameter3 = Uri.parse(string4).getQueryParameter("delivery_session_id");
                if (queryParameter3 != null) {
                    lW(queryParameter3);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.sho35", "nopreenbsc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            MixedMallPreloadUtil.LIZ.getClass();
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL != null) {
                iECNativeHomeServiceLJIILJJIL.LJIIL(string4);
            }
        }
        this.u1.LIZ();
        this.T.LIZ();
        C0NEB c0nebPW10 = pW();
        if (c0nebPW10 != null) {
            c0nebPW10.LIZJ(this);
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        HybridHostService hybridHostService = new HybridHostService();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        eCHybrid.getClass();
        ECHybrid.LJ(hybridHostService, iOExecutor);
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIIL("top_xtab", true);
        if (ECSdk.INSTANCE.isInitialized()) {
            IECNativeDataEngine iECNativeDataEngine = this.V0;
            if (iECNativeDataEngine != null) {
                iECNativeDataEngine.LIZLLL(1);
            }
        } else {
            IECNativeDataEngine iECNativeDataEngine2 = this.V0;
            if (iECNativeDataEngine2 != null) {
                iECNativeDataEngine2.LIZLLL(2);
            }
        }
        MallBackViewComponent mallBackViewComponent = new MallBackViewComponent(this, "top");
        this.F = mallBackViewComponent;
        mallBackViewComponent.onCreate();
        MallLiveWindowComponent mallLiveWindowComponentRW = rW();
        if ((mallLiveWindowComponentRW instanceof C0NE9) && mallLiveWindowComponentRW != null) {
            mallLiveWindowComponentRW.onCreate();
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallEntranceFragment#onCreate()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        C0NEB c0nebPW11 = pW();
        if (c0nebPW11 != null) {
            c0nebPW11.LJII(new C0NED());
        }
        C0NEB c0nebPW12 = pW();
        if (c0nebPW12 != null) {
            c0nebPW12.LJII(new C0NG8());
        }
        C0NEB c0nebPW13 = pW();
        if (c0nebPW13 != null) {
            c0nebPW13.LJII(new C0NEA());
        }
        if (((Boolean) MallOptUtil.LJ.getValue()).booleanValue() && (c0nebPW9 = pW()) != null) {
            ECAppInfoService.INSTANCE.getApplicationContext();
            c0nebPW9.LJII(new C595550NHi());
        }
        C0NEB c0nebPW14 = pW();
        if (c0nebPW14 != null) {
            c0nebPW14.LJII(new C594560NDn(this, (InterfaceC415770GBw) this.x1.getValue()));
        }
        if (C594550NDm.LIZJ() && (c0nebPW8 = pW()) != null) {
            c0nebPW8.LJII(new C0NGF(ECAppInfoService.INSTANCE.getApplicationContext(), 0));
        }
        if (C594550NDm.LIZ() && (c0nebPW7 = pW()) != null) {
            c0nebPW7.LJII(new C0NGF(ECAppInfoService.INSTANCE.getApplicationContext(), 3));
        }
        if (C594550NDm.LIZIZ() && (c0nebPW6 = pW()) != null) {
            c0nebPW6.LJII(new C0NGF(ECAppInfoService.INSTANCE.getApplicationContext(), 4));
        }
        if (C3060010l.LIZ() && (c0nebPW5 = pW()) != null) {
            c0nebPW5.LJII(new C595650NHs(ECAppInfoService.INSTANCE.getApplicationContext()));
        }
        C594650NDw.LIZ.getClass();
        if (C594650NDw.LIZIZ() && (c0nebPW4 = pW()) != null) {
            Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
            C8364038l c8364038lLIZ = C594650NDw.LIZ();
            if (c8364038lLIZ != null && (lLIZIZ = c8364038lLIZ.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 5000;
            }
            c0nebPW4.LJII(new C595640NHr(applicationContext, jLongValue));
        }
        Map mapLIZ = C206600k9.LIZ();
        if (mapLIZ != null && Intrinsics.areEqual(mapLIZ.get("pre_render_on_launch"), Boolean.TRUE) && (c0nebPW3 = pW()) != null) {
            c0nebPW3.LJII(new C594470NDe(0));
        }
        Map mapLIZ2 = C206600k9.LIZ();
        if (mapLIZ2 != null && Intrinsics.areEqual(mapLIZ2.get("pre_render_on_idle_v1"), Boolean.TRUE) && (c0nebPW2 = pW()) != null) {
            c0nebPW2.LJII(new C594470NDe(3));
        }
        Map mapLIZ3 = C206600k9.LIZ();
        if (mapLIZ3 != null && Intrinsics.areEqual(mapLIZ3.get("pre_render_on_idle_v2"), Boolean.TRUE) && (c0nebPW = pW()) != null) {
            c0nebPW.LJII(new C594470NDe(4));
        }
        C0NGH.LIZ.getClass();
        C0NGH.LIZ();
        int iLIZ = C199200ix.LIZ();
        int iLIZ2 = C199300iy.LIZ();
        this.H1.setShouldOpenPush(iLIZ);
        if (iLIZ2 == 0) {
            this.H1.setPlanParams("default");
        } else {
            this.H1.setPlanParams("downgrade");
        }
        if (iLIZ != 0) {
            this.H1.setInMall(true);
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            if (iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin != null) {
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerInnerPushHandler(this.H1);
            }
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        this.r = strCurrentShowTab;
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_NATIVE;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        this.S = SystemClock.elapsedRealtime();
        EventBusWrapper.register(this);
        Bundle bundleOW2 = oW();
        if (bundleOW2 != null && (((string2 = bundleOW2.getString("uri_string")) != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "//mall/xtab", false, 2, (Object) null)) || ((string3 = bundleOW2.getString("schema")) != null && StringsKt__StringsKt.contains$default((CharSequence) string3, (CharSequence) "//mall/xtab", false, 2, (Object) null)))) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundleOW3 = oW();
        String str = "";
        if (bundleOW3 != null) {
            String string5 = bundleOW3.getString("routerParams", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            eW(string5);
            nW(this.f9090m);
            String string6 = bundleOW3.getString("enter_from");
            if (string6 != null) {
                Map<String, Object> map = this.l;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.q);
                sb2.append('.');
                sb2.append(string6);
                map.put("enter_from", StringBuilderCache.release(sb2));
                this.r = string6;
            }
            this.l.put("is_guide_to_mall_by_schema", Boolean.valueOf(z));
        }
        MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
        long j = this.s;
        mallBubbleManager.getClass();
        if (MallBubbleManager.LJI(j)) {
            if (!z) {
                Uri uriLIZIZ = MallBubbleManager.LIZIZ();
                if (uriLIZIZ != null && (query2 = uriLIZIZ.getQuery()) != null) {
                    str = query2;
                }
                this.f9090m = str;
                nW(str);
                if (uriLIZIZ != null && (queryParameter2 = uriLIZIZ.getQueryParameter("enter_from")) != null) {
                    Map<String, Object> map2 = this.l;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.q);
                    sb3.append('.');
                    sb3.append(queryParameter2);
                    map2.put("enter_from", StringBuilderCache.release(sb3));
                    this.r = queryParameter2;
                }
                this.D = uriLIZIZ;
                if (uriLIZIZ != null && (string = uriLIZIZ.toString()) != null && string.length() != 0) {
                    this.U = string;
                }
            } else {
                MallBubbleManager.LIZJ = null;
            }
        } else if (MallTabMessageHandler.LJ || MallTabMessageHandler.LJIIIIZZ()) {
            if (!z) {
                if (MallTabMessageHandler.LJ) {
                    uriLJ = MallTabMessageHandler.LIZLLL();
                } else if (MallTabMessageHandler.LJIIIIZZ()) {
                    uriLJ = MallTabMessageHandler.LJ();
                } else {
                    uriLJ = null;
                    this.f9090m = str;
                    nW(str);
                    if (uriLJ != null && (queryParameter = uriLJ.getQueryParameter("enter_from")) != null) {
                        Map<String, Object> map3 = this.l;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.q);
                        sb4.append('.');
                        sb4.append(queryParameter);
                        map3.put("enter_from", StringBuilderCache.release(sb4));
                        this.r = queryParameter;
                    }
                    this.E = uriLJ;
                }
                if (uriLJ != null) {
                    String string7 = uriLJ.toString();
                    if (string7 != null && string7.length() != 0) {
                        this.U = string7;
                    }
                    if (uriLJ != null && (query = uriLJ.getQuery()) != null) {
                        str = query;
                    }
                }
                this.f9090m = str;
                nW(str);
                if (uriLJ != null) {
                    Map<String, Object> map32 = this.l;
                    StringBuilder sb42 = StringBuilderCache.get();
                    sb42.append(this.q);
                    sb42.append('.');
                    sb42.append(queryParameter);
                    map32.put("enter_from", StringBuilderCache.release(sb42));
                    this.r = queryParameter;
                }
                this.E = uriLJ;
            } else {
                MallTabMessageHandler.LIZIZ();
            }
        }
        this.l.put("initPageTime", Long.valueOf(System.currentTimeMillis()));
        MC(new AnonymousClass3(this));
        if (C0NG6.LIZ()) {
            this.o = new C594460NDd(this.n.LIZ);
        }
        ((C0NE9) this.V.getValue()).onCreate();
        if (((Boolean) BooleanLockOpt.LJ.getValue()).booleanValue()) {
            objValueOf = MixedMallPreloadUtil.LJIILJJIL;
        } else {
            objValueOf = Boolean.valueOf(MixedMallPreloadUtil.LJIIL);
        }
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BooleanLockOpt: use lock in fragment is ");
        sb5.append(objValueOf);
        ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb5));
        synchronized (objValueOf) {
            MixedMallPreloadUtil.LJIILLIIL("homepage_top_tab");
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL2 != null) {
                dataEngine = iECNativeHomeServiceLJIILJJIL2.getDataEngine("top_xtab");
            } else {
                dataEngine = null;
            }
            this.V0 = dataEngine;
            if (dataEngine != null) {
                C592460N5l.LIZ.getClass();
                dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), getQueryMap());
            }
        }
        final IECNativeDataEngine iECNativeDataEngine3 = this.V0;
        if (iECNativeDataEngine3 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iECNativeDataEngine3.onOpenTime(jCurrentTimeMillis);
            iECNativeDataEngine3.onBundleStart(jCurrentTimeMillis);
            if (MixedMallPreloadUtil.LJII && iECNativeDataEngine3.isReady()) {
                this.P = true;
                this.Q = MixedMallPreloadUtil.LJIIJJI;
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL3 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                if (iECNativeHomeServiceLJIILJJIL3 != null && (nativeMallGeckoHelperLJFF = iECNativeHomeServiceLJIILJJIL3.LJFF()) != null && (lLJI = nativeMallGeckoHelperLJFF.LJI()) != null) {
                    this.Q = Long.valueOf(lLJI.longValue());
                }
                iECNativeDataEngine3.LJII(System.currentTimeMillis(), MixedMallPreloadUtil.LJIIJ);
                iECNativeDataEngine3.onNetStart(System.currentTimeMillis());
                if (!MixedMallPreloadUtil.LIZ(this.f9090m, this.l)) {
                    iECNativeDataEngine3.LJIIL();
                    iECNativeDataEngine3.LJIILL(true, null);
                }
            } else {
                iECNativeDataEngine3.LJIIJJI(new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment$initNaMallDataEngine$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th2, String str2, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                        InterfaceC593620N9x interfaceC593620N9x;
                        boolean zBooleanValue = bool.booleanValue();
                        String str3 = str2;
                        Long l2 = l;
                        ShoppingMallEntranceFragment shoppingMallEntranceFragment = this.this$0;
                        shoppingMallEntranceFragment.P = zBooleanValue;
                        shoppingMallEntranceFragment.Q = l2;
                        Lazy lazy3 = ECMallLogUtil.LIZ;
                        C0NFS c0nfs = C0NFS.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("check version in shopping mall , is valid: ");
                        sb6.append(zBooleanValue);
                        sb6.append(", from: ");
                        sb6.append(str3);
                        sb6.append(", version: ");
                        sb6.append(l2);
                        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb6));
                        if (zBooleanValue) {
                            iECNativeDataEngine3.LJII(System.currentTimeMillis(), str3);
                            iECNativeDataEngine3.onNetStart(System.currentTimeMillis());
                            iECNativeDataEngine3.LJIIL();
                            iECNativeDataEngine3.LJIILL(false, null);
                            ActivityResultCaller activityResultCaller = this.this$0.f9086O;
                            if ((activityResultCaller instanceof InterfaceC593620N9x) && (interfaceC593620N9x = (InterfaceC593620N9x) activityResultCaller) != null) {
                                interfaceC593620N9x.W7(l2, str3);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL4 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL4 != null) {
            iECNativeHomeServiceLJIILJJIL4.LIZ("top_mall");
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx = new CountDownTimerC594660NDx(C0NE2.LIZ());
        countDownTimerC594660NDx.LIZ = new C0NEJ() { // from class: X.0NDj
            @Override // X.C0NEJ
            public final void LIZ() {
            }

            @Override // X.C0NEJ
            public final void onFinish() throws JSONException {
                ShoppingMallEntranceFragment shoppingMallEntranceFragment = this.LIZ;
                shoppingMallEntranceFragment.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", "xtab_homepage");
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("duration", C0NE2.LIZ());
                jSONObject.put("page_name", "xtab_homepage");
                jSONObject.put("enter_from", shoppingMallEntranceFragment.r);
                jSONObject.put("previous_page", shoppingMallEntranceFragment.y);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_stay_duration", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment", "com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment", "reportMallStayDurationEvent", "()V", "0");
            }
        };
        this.b1 = countDownTimerC594660NDx;
        C2372081Hmd.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        C501750JfG.LIZ(new ALambdaS288S0300000_14((Set) set, (Set<String>) map, (Map<String, ? extends Object>) this, (ShoppingMallEntranceFragment) 40));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void LLLLLLLLLL(String type, boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(type, "type");
        C0NEH.LIZ = z;
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.LLLLLLLLLL(type, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void notifyMallBlockPopups(boolean z, String scene) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.notifyMallBlockPopups(z, scene);
        }
    }

    public final void sW(Map map, boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.uk(map, true, false, false, z, new ALambdaS898S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View J0(String str, String str2) {
        IHomeBottomTabAbility bottomTabAbility;
        if (Intrinsics.areEqual(str2, "top")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null) {
                return null;
            }
            return topTabAbility.getTabView(str);
        }
        if (!Intrinsics.areEqual(str2, "bottom") || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
            return null;
        }
        return bottomTabAbility.getTabView(str);
    }

    public final void uW(boolean z, boolean z2) {
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC588280MvX interfaceC588280MvX;
        if (z) {
            System.currentTimeMillis();
            ((InterfaceC415770GBw) this.x1.getValue()).start();
            Map mapLIZ = RV().LIZ(this.r, this.v, false);
            if (mapLIZ != null && (interfaceC588280MvX = this.p2) != null) {
                interfaceC588280MvX.LIZJ(mapLIZ);
            }
        } else {
            RV().LIZLLL = false;
            System.currentTimeMillis();
            ((InterfaceC415770GBw) this.x1.getValue()).pause();
            hW();
        }
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.bottomTabChange(z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final void WV(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = str;
        String str8 = str2;
        if (!C1027390cjW.LIZ(str7)) {
            str7 = this.r;
        }
        String str9 = "";
        if (!C1027390cjW.LIZ(str8)) {
            Object obj = this.l.get("enter_method");
            if (!(obj instanceof String) || (str8 = (String) obj) == null) {
                str8 = "";
            }
        }
        Object obj2 = this.l.get("enter_from");
        if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
            str3 = C0O4A.LIZLLL;
        }
        Object obj3 = this.l.get("enter_with_toast");
        if (obj3 instanceof String) {
            str4 = (String) obj3;
        } else {
            str4 = null;
        }
        String str10 = "0";
        if (str4 == null) {
            str4 = "0";
        }
        Object obj4 = this.l.get("is_toast_showing");
        if ((obj4 instanceof String) && (str6 = (String) obj4) != null) {
            str10 = str6;
        }
        Object obj5 = this.l.get("delivery_unique_id");
        if ((obj5 instanceof String) && (str5 = (String) obj5) != null) {
            str9 = str5;
        }
        this.r = str7;
        this.y = str3;
        this.v = str8;
        XV(str7, str8, str3, str4, str10, CV(), null);
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("previous_page", str3);
        bcmParams.put("enter_from", str7);
        bcmParams.put("delivery_unique_id", str9);
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x019a  */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AQ(android.os.Bundle r23, boolean r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment.AQ(android.os.Bundle, boolean):void");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void p3(String id, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJJ.LIZ(id, bool, jSONObject);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IECNativeDataEngine iECNativeDataEngine = this.V0;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIJ(System.currentTimeMillis());
        }
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d073f, getContext(), "homepage_mall");
        if (viewLJIIIZ == null) {
            viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073f, viewGroup, false);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIZ, R.id.ofv);
        this.N = feedSwipeRefreshLayout;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LIZIZ(viewLJIIIZ, feedSwipeRefreshLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIZ, R.id._4q0_res_0x7f0ac754), isDarkMode());
        }
        return viewLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void dC(String str, String str2, boolean z) {
        String str3;
        boolean z2;
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC588280MvX interfaceC588280MvX;
        Lazy lazy = ECMallLogUtil.LIZ;
        C587610MuS c587610MuS = C587610MuS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab change ");
        sb.append(z);
        sb.append(" from: ");
        sb.append(str);
        sb.append(", to ");
        sb.append(str2);
        ECMallLogUtil.LIZLLL(c587610MuS, StringBuilderCache.release(sb));
        MallBackViewComponent mallBackViewComponent = this.F;
        if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
            mallBackViewComponent.LJIILJJIL(z);
        }
        MallLiveWindowComponent mallLiveWindowComponentRW = rW();
        if ((mallLiveWindowComponentRW instanceof C0NE9) && mallLiveWindowComponentRW != null) {
            mallLiveWindowComponentRW.LJIIJJI(z);
        }
        if (!z) {
            this.T.getClass();
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "MallCrashListener start remove listener ");
            this.u1.LIZIZ();
            String str4 = this.f9087X;
            if (str4 != null) {
                MallDeliveryUtil.LIZ(str4);
            }
            C2372081Hmd.LIZJ();
            if (!C593520N9n.LIZ()) {
                C0NIQ.LIZ.getClass();
                C0NIQ.LJII();
            }
        }
        if (z) {
            System.currentTimeMillis();
            Map mapLIZ = RV().LIZ(this.r, this.v, false);
            if (mapLIZ != null && (interfaceC588280MvX = this.p2) != null) {
                interfaceC588280MvX.LIZJ(mapLIZ);
            }
        } else {
            RV().LIZLLL = false;
            System.currentTimeMillis();
        }
        ActivityResultCaller activityResultCaller = this.f9086O;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.topTabChange(z);
        }
        this.u2 = z;
        InterfaceC588280MvX interfaceC588280MvX2 = this.p2;
        if (interfaceC588280MvX2 != null) {
            interfaceC588280MvX2.LIZLLL(z);
        }
        if (z) {
            if (ABManager.getInstance().getIntValue(true, "mall_tab_opt_async_or_disperse", 31744, 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-mall_request_location", "pvwc");
            try {
                IV(z2);
                mW();
            } finally {
                if (zTransmitTokenInfo) {
                    BPEATransmit.restore();
                }
            }
        }
        if (this.u2) {
            String str5 = this.r;
            if (str5 != null && C1027390cjW.LIZ(str5) && (str3 = this.v) != null && C1027390cjW.LIZ(str3)) {
                EventBusWrapper.post(new C1979507iQ(this.r, this.v));
            }
            this.H1.setInMall(true);
        }
        if (!z) {
            this.u = System.currentTimeMillis();
            if (this.r != null) {
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                this.z = str2;
                ZV();
                this.r = null;
                hW();
            }
            this.g1 = System.currentTimeMillis();
            this.H1.setInMall(false);
            fW();
        }
    }

    public final Fragment kW(Long l, Map map, String str) throws JSONException {
        ECMallFragment fragment;
        String str2;
        Context topActivity;
        int statusBarHeight;
        long jLongValue;
        boolean z;
        boolean zBooleanValue;
        this.l.put("isTopTabPage", Boolean.TRUE);
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            fragment = iECNativeHomeServiceLJIILJJIL.getFragment();
        } else {
            fragment = null;
        }
        C592460N5l.LIZ.getClass();
        C592320N4x c592320N4xLIZ = C592460N5l.LIZ();
        Map linkedHashMap = new LinkedHashMap();
        String str3 = "";
        if (SuperMallFragment.HV(this)) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C595190NFy c595190NFy = C595190NFy.LIZ;
            String str4 = this.r;
            c595190NFy.getClass();
            String strLIZ = C595190NFy.LIZ(str4);
            String str5 = this.r;
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap = MapsKt__MapsKt.toMutableMap(iCommerceServiceLIZIZ.getGrassParams(strLIZ, str5));
        }
        if (!linkedHashMap.isEmpty()) {
            this.w = SuperMallFragment.VV((String) linkedHashMap.get("video_guide_mall"), this.v);
            this.x = (String) linkedHashMap.get("xtab_toast_info");
        }
        Object obj = getQueryMap().get("xtab_toast_info");
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        if (!linkedHashMap.containsKey("xtab_toast_info") && str2 != null && str2.length() != 0) {
            linkedHashMap.put("xtab_toast_info", str2);
        }
        if (TextUtils.equals(this.r, "product_flow_page_inflow_card")) {
            String str6 = C1027220cjF.LIZIZ().getVideoGuideMallForInflowFeed().get("video_guide_mall");
            if (str6 != null) {
                str3 = str6;
            }
            linkedHashMap.put("video_guide_mall", str3);
        }
        MixedMallPreloadUtil.LIZ.getClass();
        String strLIZ2 = c592320N4xLIZ.LIZ();
        Integer numLJ = c592320N4xLIZ.LJ();
        Boolean boolLJIIZILJ = c592320N4xLIZ.LJIIZILJ();
        Boolean boolLIZLLL = c592320N4xLIZ.LIZLLL();
        boolean z2 = this.P;
        Long l2 = this.Q;
        boolean zLIZIZ = MixedMallPreloadUtil.LIZIZ();
        if (getContext() != null) {
            topActivity = getContext();
        } else {
            C589050Mwm c589050Mwm = C589050Mwm.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("enter_from", this.r);
            jSONObject.put("previous_page", this.y);
            jSONObject.put("host_attach_error", 1);
            c589050Mwm.getClass();
            C589050Mwm.LIZ(jSONObject);
            topActivity = ActivityStack.getTopActivity();
        }
        if (topActivity != null) {
            statusBarHeight = UIUtils.getStatusBarHeight(topActivity) + DimensUtilKt.dp2Px(topActivity, 48.0f);
        } else {
            statusBarHeight = 0;
        }
        C0ND6.LIZ.getClass();
        int iLIZ = C0ND6.LIZ();
        C0ND7.LIZ.getClass();
        boolean zLIZ = C0ND7.LIZ();
        Long lLJIILIIL = C592460N5l.LIZ().LJIILIIL();
        if (lLJIILIIL != null) {
            jLongValue = lLJIILIIL.longValue();
        } else {
            jLongValue = 200;
        }
        String strLJIILJJIL = C592460N5l.LIZ().LJIILJJIL();
        C0ND8.LIZ.getClass();
        boolean zLIZ2 = C0ND8.LIZ();
        String jSONString = FormatExtensionKtKt.toJSONString(C0NHZ.LIZ());
        Integer numLJIILLIIL = c592320N4xLIZ.LJIILLIIL();
        if (!C01ZB.LIZ) {
            C2260831DUg.LIZ.getClass();
            C2260831DUg.LIZ();
            z = false;
        } else {
            z = true;
        }
        C0ND3.LIZ.getClass();
        int iLIZ2 = C0ND3.LIZ();
        boolean zLIZJ = c592320N4xLIZ.LIZJ();
        C0ND5.LIZ.getClass();
        boolean zLIZ3 = C0ND5.LIZ();
        long jLIZ = C01N6.LIZ();
        C0ND4.LIZ.getClass();
        boolean zLIZ4 = C0ND4.LIZ();
        Integer numLJIIJJI = c592320N4xLIZ.LJIIJJI();
        String string = MixedMallPreloadUtil.LJIILL;
        if (string != null) {
            MixedMallPreloadUtil.LJIILL = null;
        } else {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        int iLJIIIIZZ = C592460N5l.LIZ().LJIIIIZZ();
        boolean z3 = this.p1;
        C0NEG.LIZ.getClass();
        int intValue = ABManager.getInstance().getIntValue(true, "mall_straight_out_sync", 31744, 0);
        Boolean boolLJIIIZ = C592460N5l.LIZ().LJIIIZ();
        if (boolLJIIIZ != null) {
            zBooleanValue = boolLJIIIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        int iLJIIIZ = C14HE.LJIIIZ(activity);
        boolean zLJFF = C592460N5l.LIZ().LJFF();
        C0ND2.LIZ.getClass();
        boolean zLIZ5 = C0ND2.LIZ();
        C0NDC.LIZ.getClass();
        int intValue2 = ABManager.getInstance().getIntValue(true, "na_mall_pagecard_delay_init", 31744, 0);
        C0NDD.LIZ.getClass();
        int intValue3 = ABManager.getInstance().getIntValue(true, "na_mall_preload_strategy", 31744, 0);
        C0ND1.LIZ.getClass();
        IECNativeHomeArgument iECNativeHomeArgument = new IECNativeHomeArgument(strLIZ2, numLJ, boolLJIIZILJ, boolLIZLLL, Boolean.valueOf(z2), false, l2, Boolean.valueOf(zLIZIZ), true, statusBarHeight, iLIZ, null, z, zLIZ2, zLIZ, "top_xtab", jLongValue, strLJIILJJIL, jSONString, numLJIILLIIL, iLIZ2, zLIZJ, Boolean.valueOf(zLIZ3), Long.valueOf(jLIZ), Boolean.valueOf(zLIZ4), numLJIIJJI, string, z3, iLJIIIIZZ, intValue, zBooleanValue, Integer.valueOf(iLJIIIZ), zLJFF, zLIZ5, linkedHashMap, intValue2, intValue3, C0ND1.LIZ(), map, null, true, true, false, false, str, l);
        C0NVX c0nvx = C0NVX.LIZ;
        String id = iECNativeHomeArgument.getSceneID();
        c0nvx.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        C0NVX.LIZIZ = id;
        this.L1 = iECNativeHomeArgument.getSceneID();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.p2 = C592080N3z.LIZ(contextRequireContext, iECNativeHomeArgument.getSceneID());
        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("IECNativeHomeArgument", iECNativeHomeArgument);
            bundle.putLong("fmp_start_time", this.S);
            fragment.setArguments(bundle);
        }
        boolean z4 = fragment instanceof IECNativeHomeContainer;
        if (z4 && fragment != null) {
            fragment.parentControlVisible(true);
        }
        if ((fragment instanceof InterfaceC593620N9x) && fragment != null) {
            fragment.RS(this);
        }
        C587480MuF c587480MuF = C587480MuF.LIZ;
        Map<String, Object> map2 = this.l;
        c587480MuF.getClass();
        Intrinsics.checkNotNullParameter(map2, "map");
        C587480MuF.LIZIZ = map2;
        if (this.p1 && w2() && z4 && fragment != null) {
            fragment.EC(true);
        }
        return fragment;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2) {
        C584710Mpm.LIZ(str, obj, map, map2);
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track(trackLabel, list, l, str, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gW(Long l, String str, String str2, String str3, String str4, boolean z) throws JSONException {
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC588280MvX interfaceC588280MvX;
        IECNativeHomeContainer iECNativeHomeContainer2;
        String str5;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        String str6;
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZJ();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f9090m = str;
        nW(str);
        this.l.put("is_guide_to_mall_by_schema", Boolean.TRUE);
        if (C1027390cjW.LIZ(str2)) {
            Map<String, Object> map = this.l;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.q);
            sb.append('.');
            sb.append(str2);
            map.put("enter_from", StringBuilderCache.release(sb));
        } else {
            this.l.put("enter_from", C0NFX.LIZ());
        }
        if (C1027390cjW.LIZ(str4)) {
            WV(str2, str3);
        }
        String str7 = this.r;
        if (str7 != null && C1027390cjW.LIZ(str7) && (str6 = this.v) != null && C1027390cjW.LIZ(str6)) {
            EventBusWrapper.post(new C1979507iQ(this.r, this.v));
        }
        if (this.f9086O == null || getContext() == null) {
            return;
        }
        if (str4 != null && str4.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("schema", str4);
            linkedHashMap.put("begin_time", String.valueOf(System.currentTimeMillis()));
            if (z) {
                str5 = "true";
            } else {
                str5 = "false";
            }
            linkedHashMap.put("is_loaded", str5);
            String str8 = this.f9087X;
            if (str8 != null) {
                linkedHashMap.put("delivery_session_id", str8);
            }
            this.W = linkedHashMap;
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
                String str9 = this.f9087X;
                if (str9 == null) {
                    str9 = "";
                }
                mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("parse_params", str9));
            }
        }
        boolean z2 = MallDrainageUtil.LIZ;
        ActivityResultCaller activityResultCaller = this.f9086O;
        String strWT = null;
        if (activityResultCaller instanceof IECNativeHomeContainer) {
            iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller;
        } else {
            iECNativeHomeContainer = null;
        }
        if (str2 != null && ((ArrayList) MallDrainageUtil.LJFF.getValue()).contains(str2) && iECNativeHomeContainer != null) {
            strWT = iECNativeHomeContainer.wT();
        }
        Fragment fragmentKW = kW(l, this.W, strWT);
        this.f9086O = fragmentKW;
        if ((fragmentKW instanceof IECNativeHomeContainer) && (iECNativeHomeContainer2 = (IECNativeHomeContainer) fragmentKW) != null) {
            iECNativeHomeContainer2.LJLZ(this.P0);
        }
        InterfaceC588280MvX interfaceC588280MvX2 = this.p2;
        if (interfaceC588280MvX2 != null) {
            interfaceC588280MvX2.LIZLLL(this.v2);
        }
        Map mapLIZ = RV().LIZ(this.r, this.v, false);
        if (mapLIZ != null && (interfaceC588280MvX = this.p2) != null) {
            interfaceC588280MvX.LIZJ(mapLIZ);
        }
        final Fragment fragment = this.f9086O;
        if (fragment != null) {
            yW();
            if (HomepageMallRouteAnimExperiment.isOpen()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0NDs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.isAdded()) {
                            return;
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.qbb, fragment);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                });
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.qbb, fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.postAdEvent(tag, label, str, creativeId, str2, map, str3, str4);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void f2(boolean z, String bubbleComponentID, String bubbleIcon, String bubbleText, int i, int i2, int i3, Function0<Unit> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(bubbleComponentID, "bubbleComponentID");
        Intrinsics.checkNotNullParameter(bubbleIcon, "bubbleIcon");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        SuperMallFragment.BV(z, bubbleComponentID, bubbleIcon, bubbleText, i, i2, i3, onSuccess, onFail);
    }
}
