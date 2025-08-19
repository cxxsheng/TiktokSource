package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.AbstractC21647719h2;
import X.C01N6;
import X.C01ZB;
import X.C047S;
import X.C0CZN;
import X.C0N3M;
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
import X.C0NE6;
import X.C0NE9;
import X.C0NEA;
import X.C0NEB;
import X.C0NEC;
import X.C0NED;
import X.C0NEH;
import X.C0NEJ;
import X.C0NEU;
import X.C0NF3;
import X.C0NF7;
import X.C0NF8;
import X.C0NFS;
import X.C0NFT;
import X.C0NFX;
import X.C0NG0;
import X.C0NG6;
import X.C0NG8;
import X.C0NGB;
import X.C0NGF;
import X.C0NGH;
import X.C0NGJ;
import X.C0NHZ;
import X.C0NIQ;
import X.C0NVX;
import X.C0O4A;
import X.C0OCF;
import X.C1008700cFN;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1182030gkw;
import X.C1281390jLC;
import X.C19772012Hj;
import X.C1979507iQ;
import X.C199200ix;
import X.C199300iy;
import X.C1BUW;
import X.C2002107m4;
import X.C206600k9;
import X.C2236081CXb;
import X.C2250271Cve;
import X.C2260831DUg;
import X.C2372081Hmd;
import X.C3060010l;
import X.C409220FuP;
import X.C555301zI;
import X.C565630M0g;
import X.C584250Mp2;
import X.C584710Mpm;
import X.C587220Mtp;
import X.C587480MuF;
import X.C588560Mvz;
import X.C589050Mwm;
import X.C589380MxJ;
import X.C589710Mxq;
import X.C592080N3z;
import X.C592320N4x;
import X.C592460N5l;
import X.C593480N9j;
import X.C593520N9n;
import X.C593530N9o;
import X.C593540N9p;
import X.C593550N9q;
import X.C593580N9t;
import X.C594420NCz;
import X.C594460NDd;
import X.C594470NDe;
import X.C594480NDf;
import X.C594540NDl;
import X.C594550NDm;
import X.C594560NDn;
import X.C594570NDo;
import X.C594650NDw;
import X.C594920NEx;
import X.C595080NFn;
import X.C595190NFy;
import X.C595550NHi;
import X.C595640NHr;
import X.C595650NHs;
import X.C600002Fn;
import X.C616680O0p;
import X.C8364038l;
import X.C930390aD4;
import X.CountDownTimerC594660NDx;
import X.InterfaceC415770GBw;
import X.InterfaceC564930Lyy;
import X.InterfaceC582750Mmc;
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
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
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
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.shopping.api.event.ProductDetailHalfPageCloseEvent;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.EntranceLynxEnvHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.optimize.MallClassOpt;
import com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch;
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
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouColdStartLauncherService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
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
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ShoppingMallBottomEntranceFragment extends SuperMallFragment implements LazyFragmentPagerAdapter.Laziable, IECNativeHomeHost, InterfaceC582910Mms, IVideoFloatManager.AutoFloatEnable, InterfaceC582750Mmc, InterfaceC594940NEz {
    public CountDownTimerC594660NDx H0;
    public Fragment M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public Long f9083O;
    public FrameLayout P;
    public boolean P1;
    public boolean Q;
    public long R;
    public Map<String, String> S;
    public MallLiveWindowComponent T;
    public InterfaceC588280MvX T1;
    public boolean V;
    public boolean V0;

    /* renamed from: Y, reason: collision with root package name */
    public long f9085Y;
    public IECNativeDataEngine Z;
    public MallPopupPageStraightOutHandler g1;
    public Disposable v1;
    public boolean x1;
    public String y1;
    public final C19772012Hj U = new C19772012Hj();
    public final ShoppingMallLowerPriceHandler W = new ShoppingMallLowerPriceHandler();

    /* renamed from: X, reason: collision with root package name */
    public final ASListenerS7S0100000_14 f9084X = new ASListenerS7S0100000_14(this, 24);
    public final MallSloganLoadingComponent L0 = new MallSloganLoadingComponent();
    public long P0 = -1;
    public final MallClassOpt b1 = new MallClassOpt();
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(170));
    public final C594570NDo u1 = new C594570NDo();
    public String C1 = "";
    public final AConsumerS101S0100000_14 H1 = new AConsumerS101S0100000_14(this, 111);
    public final Lazy L1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(528));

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
    public final void L1() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Lm() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void RE() {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Vs() {
    }

    public boolean aD() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void dC(String str, String str2, boolean z) {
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
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/mall/ShoppingMallBottomEntranceFragment";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ShoppingMallBottomEntranceFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void j3(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void notifySearchCardHeight(int i) {
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean oO() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public void onNAStraightOutRenderEnd() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O
    public final void vV(long j) {
    }

    public boolean wW() {
        return false;
    }

    @Override // X.InterfaceC582910Mms
    public final boolean xe() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean JB() {
        return C0NEH.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final Fragment KV() {
        return this.M;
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
        return this.M;
    }

    public RecyclerView.OnScrollListener rW() {
        return this.f9084X;
    }

    @Override // X.InterfaceC582750Mmc
    public final boolean wH() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public boolean GV() {
        return lS();
    }

    @Override // X.InterfaceC582750Mmc
    public final C589710Mxq fh() {
        return ECMallAIPrefetch.LIZLLL();
    }

    public String nW() {
        return C594480NDf.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void xh() {
        C2250271Cve.LIZIZ.LJJIII();
    }

    private final C0NEB pW() {
        return (C0NEB) this.L1.getValue();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final String DS() {
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if (mallLiveWindowComponent == null || !mallLiveWindowComponent.LIZLLL) {
            return null;
        }
        return mallLiveWindowComponent.LJIIIIZZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> G9() {
        TransConfig transConfigLJFF = C616680O0p.LJFF();
        if (transConfigLJFF != null) {
            return transConfigLJFF.getTransMap();
        }
        return null;
    }

    public void GW() {
        C0NIQ.LIZ.getClass();
        C0NIQ.LJII();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Jw() {
        FrameTabReporter.LJI(37, "failed", "", "", null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final View LLLLII() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getTabView("homepage_mall");
        }
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final View LLLLIIL() {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.M;
        if (!(activityResultCaller instanceof IECNativeHomeContainer) || (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) == null) {
            return null;
        }
        return iECNativeHomeContainer.LLLLIIL();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void Uh() {
        C0NE6.d4.getClass();
        C0NE6 c0ne6LIZ = C0NGJ.LIZ();
        if (c0ne6LIZ != null) {
            c0ne6LIZ.NR0();
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final C0OCF ks() {
        return new C0OCF(getContext());
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showNormal() {
        this.L0.LJFF();
        String str = this.d;
        if (str != null) {
            C1BUW.LIZIZ.LIZLLL(str);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void v5() {
        FrameTabReporter.LJI(37, "success", "", "", null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public void firstScreenInteractive() {
        C1281390jLC c1281390jLC = new C1281390jLC(this.r, this.v, null);
        C594540NDl.LIZ.getClass();
        C594540NDl.LIZ(c1281390jLC);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final InterfaceC564930Lyy j6() {
        Context context;
        View view = getView();
        if (view != null && (context = view.getContext()) != null) {
            return new C0NG0(context);
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void mn() {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.uk(new LinkedHashMap(), true, false, false, false, null);
        }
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
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 53), view);
        }
        this.L0.LJII();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final boolean sr() {
        C0NEU c0neu;
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (c0neu = (C0NEU) activityResultCaller) != null) {
            return c0neu.us();
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean w2() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (!this.x1 && (topActivity instanceof IMainActivity) && lS()) {
            return true;
        }
        return false;
    }

    public final void BW() {
        C0NEB c0nebPW;
        if (((Boolean) MallOptUtil.LJ.getValue()).booleanValue() && (c0nebPW = pW()) != null) {
            ECAppInfoService.INSTANCE.getApplicationContext();
            c0nebPW.LJII(new C595550NHi());
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    public final HashMap<String, String> CV() {
        long jLongValue;
        Long l = this.f9083O;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("res_version", String.valueOf(jLongValue)), TuplesKt.to("is_native_mall", ProfileManager.VERSION));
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
        int iLIZIZ = C594480NDf.LIZIZ(getActivity());
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.bottomMargin = C047S.LIZ(Integer.valueOf(iLIZIZ));
        }
        return frameLayout;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean gD() {
        C0NIQ.LIZ.getClass();
        String strLJFF = C0NIQ.LJFF(C0NIQ.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getThemeDarkOrLight: theme=");
        sb.append(strLJFF);
        ALog.i("ShoppingMallBottomEntranceFragment", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(strLJFF, "dark");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final boolean isDarkMode() {
        boolean zGD;
        IECNativeHomeContainer iECNativeHomeContainer;
        if (C593520N9n.LIZ()) {
            ActivityResultCaller activityResultCaller = this.M;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                zGD = iECNativeHomeContainer.kc();
            } else {
                zGD = C0NF8.LIZ("xtab_homepage");
            }
        } else {
            zGD = gD();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDarkMode: theme=");
        sb.append(zGD);
        ALog.i("ShoppingMallBottomEntranceFragment", StringBuilderCache.release(sb));
        return zGD;
    }

    public Bundle oW() {
        Activity activity;
        Intent intent;
        if (C0NEH.LIZJ && !this.V) {
            return new Bundle();
        }
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getExtras();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onDestroyView()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIJ();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStart();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onStart()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        if (lS()) {
            ActivityResultCaller activityResultCaller = this.M;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                iECNativeHomeContainer.Au();
            }
            this.W.setInMall(true);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onStop();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onStop()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.F8();
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIILIIL();
        }
        this.W.setInMall(false);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void ue() {
        FrameTabReporter.LJI(37, "start", "", "", null);
        C409220FuP.LIZ.getClass();
        if (Intrinsics.areEqual(C409220FuP.LIZ().LIZ(), Boolean.TRUE)) {
            C0NF7.LIZ("1111868");
        }
    }

    public static void EW() {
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

    private final void hW() {
        String str;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.g1;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LIZ();
        }
        Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandlerLIZ = C0NGB.LIZ(this);
        this.g1 = mallPopupPageStraightOutHandlerLIZ;
        if (mallPopupPageStraightOutHandlerLIZ != null) {
            Object obj = this.l.get("enter_from");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            mallPopupPageStraightOutHandlerLIZ.LIZLLL = str;
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler2 = this.g1;
        if (mallPopupPageStraightOutHandler2 != null) {
            mallPopupPageStraightOutHandler2.LJ = "xtab_homepage";
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler3 = this.g1;
        if (mallPopupPageStraightOutHandler3 != null) {
            mallPopupPageStraightOutHandler3.LJIIIIZZ = "bottom";
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler4 = this.g1;
        if (mallPopupPageStraightOutHandler4 != null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            mallPopupPageStraightOutHandler4.LJFF = strValueOf;
        }
    }

    private final void lW() {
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
            if (this.P0 > -1 && System.currentTimeMillis() - this.P0 > jLongValue && (c0nebPW = pW()) != null) {
                c0nebPW.LJII(new C0NEA());
            }
        }
        ((InterfaceC415770GBw) this.p1.getValue()).start();
        C2372081Hmd.LIZIZ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost, X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        FragmentActivity activity;
        Aweme awemeAl1;
        String aid;
        Long lValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isVisible", Boolean.valueOf(this.P1));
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
        linkedHashMap.put("recommendInfo", RV().LIZ(this.r, this.v, false));
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (activity = parentFragment.getActivity()) != null && (awemeAl1 = C2002107m4.al1(activity)) != null) {
            if (awemeAl1.isLive()) {
                IRoom liveRoom = awemeAl1.getLiveRoom();
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                } else {
                    lValueOf = null;
                }
                aid = String.valueOf(lValueOf);
            } else {
                aid = awemeAl1.getAid();
            }
            linkedHashMap.put("groupId", aid);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC594940NEz
    public final boolean lS() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        String str = C565630M0g.LIZ(activity).j;
        boolean zAreEqual = Intrinsics.areEqual(str, "MALL");
        if (!zAreEqual) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInMall = false, state = ");
            sb.append(getLifecycle().getCurrentState());
            sb.append(", isVisible = ");
            sb.append(isVisible());
            sb.append(", currentBottomTabName = ");
            sb.append(str);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
        }
        return zAreEqual;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onDestroy()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.onDestroy();
        }
        this.F = null;
        super.onDestroy();
        Disposable disposable = this.v1;
        if (disposable != null) {
            disposable.dispose();
        }
        ECMallAIPrefetch.LJIIIIZZ = null;
        ECMallAIPrefetch.LJIILJJIL = null;
        ((ConcurrentHashMap) ECMallAIPrefetch.LJIIL.getValue()).clear();
        EventBusWrapper.unregister(this);
        CountDownTimerC594660NDx countDownTimerC594660NDx = this.H0;
        if (countDownTimerC594660NDx != null) {
            countDownTimerC594660NDx.cancel();
        }
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_UNKNOWN;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if (mallLiveWindowComponent != null) {
            mallLiveWindowComponent.onDestroy();
        }
        aN(new AnonymousClass2(this));
        this.L0.LJ();
        DataEngineMap.LIZ.getClass();
        DataEngineMap.LIZIZ("bottom_xtab");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view;
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onResume();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onResume()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        if (lS()) {
            lW();
            ActivityResultCaller activityResultCaller = this.M;
            if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
                iECNativeHomeContainer.parentResume();
            }
            zW(true);
            C0NVX c0nvx = C0NVX.LIZ;
            MALLSCENE mallscene = MALLSCENE.MALLSCENE_NATIVE;
            c0nvx.getClass();
            C0NVX.LIZLLL(mallscene);
            C0NVX.LIZJ(this.C1);
            MallLiveWindowComponent mallLiveWindowComponent = this.T;
            if (mallLiveWindowComponent != null) {
                mallLiveWindowComponent.LJIIJ();
            }
            if (C01ZB.LIZJ && (view = getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0N8y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity activityFindActivity;
                        Context context = this.a.getContext();
                        if (context != null && (activityFindActivity = ECHybridExtensionsKt.findActivity(context)) != null) {
                            ViewUtils.LJIIL(activityFindActivity);
                            C853490XTk.LIZIZ(activityFindActivity, activityFindActivity.getWindow(), !C1027220cjF.LIZIZ().getTabMallTheme());
                        }
                    }
                });
            }
            this.W.setInMall(true);
        }
        ECWidgetServiceImpl.LJFF().LIZJ(3, null, null);
    }

    public int sW() throws JSONException {
        Context topActivity;
        float f;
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
            if (C01ZB.LIZJ) {
                f = 6.0f;
            } else {
                f = 4.0f;
            }
            return UIUtils.getStatusBarHeight(topActivity) + ((int) UIUtils.dip2Px(requireContext(), f));
        }
        return 0;
    }

    public ShoppingMallBottomEntranceFragment() {
        uW();
        Object obj = this.l.get("enter_from");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            iECNativeHomeServiceLJIILJJIL.LJIIIZ();
            C593580N9t.LIZ.LIZ("a1.b250658.c0.d0");
        }
        this.P1 = true;
        BtmSDKWrapper.INSTANCE.registerPageClass(new BtmPageClass(ShoppingMallBottomEntranceFragment.class, "", "a1.b250658", true, true, true));
    }

    private final void uW() {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.sho38", "inqittem1", "org/json/JSONException", ProfileManager.VERSION);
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

    public final void FW() {
        IECNativeHomeContainer iECNativeHomeContainer;
        IECNativeDataEngine iECNativeDataEngine = this.Z;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIJI();
        }
        IECNativeDataEngine iECNativeDataEngine2 = this.Z;
        if (iECNativeDataEngine2 != null) {
            iECNativeDataEngine2.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(246));
        }
        if (C01ZB.LIZJ) {
            EntranceLynxEnvHelper.LIZ.LIZ();
        } else {
            EntranceLynxEnvHelper.LIZ.getClass();
            EntranceLynxEnvHelper.LIZIZ();
        }
        if (C01ZB.LIZ) {
            EntranceLynxEnvHelper.LIZ.getClass();
            EntranceLynxEnvHelper.LIZJ();
        }
        IECNativeDataEngine iECNativeDataEngine3 = this.Z;
        if (iECNativeDataEngine3 != null) {
            iECNativeDataEngine3.LJIIZILJ(AFLambdaS368S0000000_14.get$arr$(247));
        }
        if (this.M == null) {
            this.M = jW(null, this.S, null);
        }
        ActivityResultCaller activityResultCaller = this.M;
        if (activityResultCaller == null) {
            return;
        }
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.LJLZ(rW());
        }
        final Fragment fragment = this.M;
        if (fragment != null) {
            EW();
            if (HomepageMallRouteAnimExperiment.isOpen()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0NDp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.isAdded()) {
                            return;
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                });
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ZV() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment.ZV():void");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> getQueryMap() {
        String str;
        Long lValueOf;
        Map<String, Object> map = this.l;
        String str2 = "";
        if (getActivity() != null) {
            Aweme awemeAl1 = C2002107m4.al1(getActivity());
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
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.g1;
            if (mallPopupPageStraightOutHandler == null) {
                Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
                map.putAll(C0NGB.LIZJ());
            } else {
                mallPopupPageStraightOutHandler.LJIIL(map);
            }
        }
        String str3 = this.r;
        if (str3 != null) {
            str2 = str3;
        }
        map.put("last_scene", str2);
        if (wW()) {
            map.putAll(C0CZN.LIZ);
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_mall_multi_tab", str);
        Map mapLIZ = RV().LIZ(this.r, this.v, true);
        if (!C01ZB.LIZ && mapLIZ != null && (!mapLIZ.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(mapLIZ);
            return linkedHashMap;
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IECNativeHomeContainer iECNativeHomeContainer;
        super.onPause();
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onPause()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        this.u1.getClass();
        ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "MallCrashListener start remove listener ");
        this.b1.LIZIZ();
        String str = this.y1;
        if (str != null) {
            MallDeliveryUtil.LIZ(str);
        }
        C2372081Hmd.LIZJ();
        this.P0 = System.currentTimeMillis();
        ActivityResultCaller activityResultCaller = this.M;
        String string = null;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.parentPause();
        }
        zW(false);
        C0NVX c0nvx = C0NVX.LIZ;
        MALLSCENE mallscene = MALLSCENE.MALLSCENE_UNKNOWN;
        c0nvx.getClass();
        C0NVX.LIZLLL(mallscene);
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if (!(mallLiveWindowComponent instanceof C0NE9)) {
            mallLiveWindowComponent = null;
        }
        if (mallLiveWindowComponent != null && !mallLiveWindowComponent.LJIIIZ) {
            mallLiveWindowComponent.LJIILIIL(true);
        }
        MixedMallPreloadUtil.LIZ.getClass();
        View view = getView();
        Bundle bundleOW = oW();
        if (bundleOW != null) {
            string = bundleOW.getString("schema");
        }
        C594920NEx.LIZ(view, string, true, false);
        this.W.setInMall(false);
    }

    public final void AW() throws JSONException {
        String string;
        boolean z;
        String cacheByApiKey;
        boolean zIsFirstColdLaunch;
        Object obj = this.l.get("xtab_toast_info");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        boolean z2 = false;
        if (Intrinsics.areEqual(this.l.get("enter_from"), ECMallAIPrefetch.LJIILJJIL) && ((string == null || string.length() == 0) && this.f9090m.length() <= 0)) {
            z = false;
        } else {
            z = true;
        }
        if (C01ZB.LIZJ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = new JSONObject();
            ILegouColdStartLauncherService iLegouColdStartLauncherService = (ILegouColdStartLauncherService) ServiceManager.get().getService(ILegouColdStartLauncherService.class);
            if (iLegouColdStartLauncherService != null) {
                zIsFirstColdLaunch = iLegouColdStartLauncherService.isFirstColdLaunch();
            } else {
                zIsFirstColdLaunch = false;
            }
            if (zIsFirstColdLaunch) {
                jSONObject.put("funshopping_cold_start", "2");
                jSONObject.put("is_first_cold_start", ProfileManager.VERSION);
            } else {
                jSONObject.put("funshopping_cold_start", ProfileManager.VERSION);
            }
            linkedHashMap.put("traffic_extra", jSONObject);
            IECNativeDataEngine iECNativeDataEngine = this.Z;
            if (iECNativeDataEngine != null) {
                iECNativeDataEngine.LIZ(linkedHashMap);
            }
        }
        IECNativeDataEngine iECNativeDataEngine2 = this.Z;
        if (iECNativeDataEngine2 == null || (cacheByApiKey = iECNativeDataEngine2.getCacheByApiKey("homepage")) == null || cacheByApiKey.length() == 0) {
            z2 = true;
        }
        if (z2) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "ShoppingMallBottomEntranceFragment.prefetch");
            IECNativeDataEngine iECNativeDataEngine3 = this.Z;
            if (iECNativeDataEngine3 != null) {
                iECNativeDataEngine3.onNetStart(System.currentTimeMillis());
            }
            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
            String str = this.f9090m;
            Map<String, Object> map = this.l;
            mixedMallPreloadUtil.getClass();
            if (!MixedMallPreloadUtil.LIZ(str, map)) {
                IECNativeDataEngine iECNativeDataEngine4 = this.Z;
                if (iECNativeDataEngine4 != null) {
                    iECNativeDataEngine4.LJIIL();
                }
                IECNativeDataEngine iECNativeDataEngine5 = this.Z;
                if (iECNativeDataEngine5 != null) {
                    iECNativeDataEngine5.LJIILL(true, null);
                }
            }
        } else {
            Integer numLIZ = ECMallAIPrefetch.LIZ(z);
            if (numLIZ != null && numLIZ.intValue() == 1) {
                C589710Mxq c589710MxqFh = fh();
                if (c589710MxqFh != null) {
                    IECNativeDataEngine iECNativeDataEngine6 = this.Z;
                    if (iECNativeDataEngine6 != null) {
                        iECNativeDataEngine6.onNetStart(c589710MxqFh.LIZIZ);
                    }
                    IECNativeDataEngine iECNativeDataEngine7 = this.Z;
                    if (iECNativeDataEngine7 != null) {
                        iECNativeDataEngine7.onNetEnd(c589710MxqFh.LIZJ);
                    }
                }
                this.Q = true;
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C584250Mp2.LIZIZ, "pitaya prefetch data valid");
                IECNativeDataEngine iECNativeDataEngine8 = this.Z;
                if (iECNativeDataEngine8 != null) {
                    iECNativeDataEngine8.LJIIIZ();
                }
            } else {
                Lazy lazy3 = ECMallLogUtil.LIZ;
                C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pitaya prefetch data invalid, release fetcher, preloadState:");
                sb.append(numLIZ);
                ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb));
                ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "ShoppingMallBottomEntranceFragment.prefetch");
                MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                String str2 = this.f9090m;
                Map<String, Object> map2 = this.l;
                mixedMallPreloadUtil2.getClass();
                if (!MixedMallPreloadUtil.LIZ(str2, map2)) {
                    IECNativeDataEngine iECNativeDataEngine9 = this.Z;
                    if (iECNativeDataEngine9 != null) {
                        iECNativeDataEngine9.LIZJ();
                    }
                    IECNativeDataEngine iECNativeDataEngine10 = this.Z;
                    if (iECNativeDataEngine10 != null) {
                        iECNativeDataEngine10.onNetStart(System.currentTimeMillis());
                    }
                    IECNativeDataEngine iECNativeDataEngine11 = this.Z;
                    if (iECNativeDataEngine11 != null) {
                        iECNativeDataEngine11.LJIILL(true, null);
                    }
                }
            }
        }
        ECMallAIPrefetch.LJII();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLJJIJIL(Object obj) {
        this.U.LIZIZ(this, obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O2(Object obj) {
        this.U.LIZ(obj);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final Map<String, Object> p0(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment$onCreate$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, ShoppingMallBottomEntranceFragment.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            C594460NDd c594460NDd = ((SuperMallFragment) this.receiver).o;
            if (c594460NDd != null) {
                c594460NDd.LJII = z;
                if (z && c594460NDd.LJIIIIZZ) {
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

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment$onDestroy$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, ShoppingMallBottomEntranceFragment.class, "themeChangeListener", "themeChangeListener(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            C594460NDd c594460NDd = ((SuperMallFragment) this.receiver).o;
            if (c594460NDd != null) {
                c594460NDd.LJII = z;
                if (z && c594460NDd.LJIIIIZZ) {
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
    public final void CB(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0NIQ.LIZ.getClass();
        C0NIQ.LJIIIIZZ(config);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void MC(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NIQ.LIZ.getClass();
        C0NIQ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void OK(Bundle bundle) {
        this.V = C1027390cjW.LIZ(bundle.getString("schema", ""));
    }

    @Override // X.InterfaceC594940NEz
    public final void Yd(String dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if (mallLiveWindowComponent != null) {
            mallLiveWindowComponent.LJIILL(dialogKey);
        }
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
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.EC(z);
        }
    }

    private final String gW(String str) {
        if (!wW()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.q);
            sb.append('.');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    private final void zW(boolean z) {
        if (z) {
            CountDownTimerC594660NDx countDownTimerC594660NDx = this.H0;
            if (countDownTimerC594660NDx != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC594660NDx);
                countDownTimerC594660NDx.start();
                return;
            }
            return;
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx2 = this.H0;
        if (countDownTimerC594660NDx2 != null) {
            countDownTimerC594660NDx2.cancel();
        }
        ((InterfaceC415770GBw) this.p1.getValue()).pause();
    }

    public final void kW(String str) {
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        this.y1 = str;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ()) != null) {
            mallDeliveryMonitorLJ.LJFF(str, "mall_enter_time");
            mallDeliveryMonitorLJ.LJFF(str, "force_refresh_start_time");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LIZ(this.M, newConfig);
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIIZ(this.n.LIZ);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void showError(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        View view = getView();
        if (view != null) {
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 53), view);
        }
        this.L0.LJI();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LLLZI(String id) {
        C0NEC c0nec;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!wW()) {
            MallBackViewComponent mallBackViewComponent = this.F;
            if (mallBackViewComponent != null) {
                mallBackViewComponent.LJJI.LIZ(id);
                return;
            }
            return;
        }
        EzMallMultiTab.INSTANCE.getClass();
        LifecycleOwner lifecycleOwner = EzMallMultiTab.LIZ;
        if (lifecycleOwner == null || (c0nec = (C0NEC) ECMultiTabService.LIZ().get(C0NEC.class, lifecycleOwner)) == null) {
            return;
        }
        c0nec.LLLZI(id);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void O3(boolean z) {
        ImmersionBar immersionBarWith;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            c594460NDd.LJII = z;
            if (z && c594460NDd.LJIIIIZZ) {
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

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = this.M;
        if (activityResultCaller instanceof IECNativeHomeContainer) {
            iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller;
        } else {
            iECNativeHomeContainer = null;
        }
        if (iECNativeHomeContainer != null) {
            iECNativeHomeContainer.uk(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_source", "bottom_tab")), true, false, false, true, new ALambdaS898S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchRenderFinishEvent(C1182030gkw event) {
        InterfaceC593620N9x interfaceC593620N9x;
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityResultCaller activityResultCaller = this.M;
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

    @Override // X.InterfaceC594940NEz
    public final void t9(Map<String, Object> data) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(data, "data");
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.z6(data);
        }
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if (mallLiveWindowComponent != null) {
            mallLiveWindowComponent.LJIIIZ(data);
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.g1;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LJIIIIZZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mW(String paramString) {
        Intrinsics.checkNotNullParameter(paramString, "paramString");
        Map<String, Object> map = this.l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), "enter_from")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        uW();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            this.l.put(entry2.getKey(), entry2.getValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(paramString);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            Map<String, Object> map2 = this.l;
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter == null) {
                queryParameter = "";
            }
            map2.put(str, queryParameter);
        }
    }

    @Subscribe
    public final void onBottomTabChanged(C1008700cFN event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZ, "MALL") && TextUtils.equals(event.LIZIZ, "MALL")) {
            this.W.setInMall(true);
            this.P1 = true;
            InterfaceC588280MvX interfaceC588280MvX = this.T1;
            if (interfaceC588280MvX != null) {
                interfaceC588280MvX.LIZLLL(true);
            }
            RV().LIZLLL = false;
            this.y = C0O4A.LIZLLL;
            this.f9091t = System.currentTimeMillis();
            this.r = C594480NDf.LIZJ(event.LIZ);
            this.f9091t = System.currentTimeMillis();
            this.v = "click_button_icon";
            String str2 = this.r;
            if (str2 != null && C1027390cjW.LIZ(str2) && (str = this.v) != null && C1027390cjW.LIZ(str)) {
                EventBusWrapper.post(new C1979507iQ(this.r, this.v));
            }
            lW();
            zW(true);
            yW(true, true);
            C1027220cjF.LIZIZ().tryCloseInnerPage("");
            MallLiveWindowComponent mallLiveWindowComponent = this.T;
            if ((mallLiveWindowComponent instanceof C0NE9) && mallLiveWindowComponent != null) {
                mallLiveWindowComponent.LJII(true);
            }
            SuperMallFragment.dW(this);
        }
        if (TextUtils.equals(event.LIZ, "MALL") && !TextUtils.equals(event.LIZIZ, "MALL")) {
            this.W.setInMall(false);
            this.u1.getClass();
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "MallCrashListener start remove listener ");
            this.b1.LIZIZ();
            String str3 = this.y1;
            if (str3 != null) {
                MallDeliveryUtil.LIZ(str3);
            }
            C2372081Hmd.LIZJ();
            this.P1 = false;
            InterfaceC588280MvX interfaceC588280MvX2 = this.T1;
            if (interfaceC588280MvX2 != null) {
                interfaceC588280MvX2.LIZLLL(false);
            }
            GW();
            this.u = System.currentTimeMillis();
            this.P0 = System.currentTimeMillis();
            this.y = C0O4A.LIZLLL;
            String strLIZJ = C594480NDf.LIZJ(event.LIZIZ);
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            this.z = strLIZJ;
            ZV();
            zW(false);
            yW(false, false);
            MallBackViewComponent mallBackViewComponent = this.F;
            if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
                mallBackViewComponent.LJIIIIZZ(false);
            }
            MallLiveWindowComponent mallLiveWindowComponent2 = this.T;
            if ((mallLiveWindowComponent2 instanceof C0NE9) && mallLiveWindowComponent2 != null) {
                mallLiveWindowComponent2.LJII(false);
            }
            EventBusWrapper.post(new ProductDetailHalfPageCloseEvent("bottom_mall"));
            fW();
            this.l.put("delivery_unique_id", "");
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via((Fragment) this);
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("delivery_unique_id", "");
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v91, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        String strCurrentShowTab;
        IECNativeDataEngine iECNativeDataEngine;
        Long lValueOf;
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
        String string;
        Unit unit;
        super.onCreate(bundle);
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onCreate()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(this, "a1.b250658", true, true, true, null));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f9085Y = jCurrentTimeMillis;
        Lazy lazy2 = ShoppingMallOptExperiment.LIZ;
        Keva.getRepo("ab_repo_cold_boot").storeLong("key_last_enter_shopping_time", jCurrentTimeMillis);
        Bundle bundleOW = oW();
        if (bundleOW != null && (string = bundleOW.getString("schema", "")) != null && string.length() > 0) {
            try {
                String queryParameter = Uri.parse(string).getQueryParameter("delivery_session_id");
                if (queryParameter != null) {
                    Bundle bundleOW2 = oW();
                    if (bundleOW2 != null) {
                        bundleOW2.getString("enter_from");
                    }
                    kW(queryParameter);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.sho38", "nopreenbsc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            MixedMallPreloadUtil.LIZ.getClass();
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL != null) {
                iECNativeHomeServiceLJIILJJIL.LJIIL(string);
            }
        }
        this.b1.LIZ();
        this.u1.LIZ();
        C0NEB c0nebPW9 = pW();
        if (c0nebPW9 != null) {
            c0nebPW9.LIZJ(this);
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        HybridHostService hybridHostService = new HybridHostService();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        eCHybrid.getClass();
        ECHybrid.LJ(hybridHostService, iOExecutor);
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIIL("bottom_xtab", true);
        if (ECSdk.INSTANCE.isInitialized()) {
            IECNativeDataEngine iECNativeDataEngine2 = this.Z;
            if (iECNativeDataEngine2 != null) {
                iECNativeDataEngine2.LIZLLL(1);
            }
        } else {
            IECNativeDataEngine iECNativeDataEngine3 = this.Z;
            if (iECNativeDataEngine3 != null) {
                iECNativeDataEngine3.LIZLLL(2);
            }
        }
        int iLIZ = C199200ix.LIZ();
        int iLIZ2 = C199300iy.LIZ();
        this.W.setShouldOpenPush(iLIZ);
        if (iLIZ2 == 0) {
            this.W.setPlanParams("default");
        } else {
            this.W.setPlanParams("downgrade");
        }
        if (iLIZ != 0) {
            this.W.setInMall(true);
            IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
            if (iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin != null) {
                iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerInnerPushHandler(this.W);
            }
        }
        C0NEB c0nebPW10 = pW();
        if (c0nebPW10 != null) {
            c0nebPW10.LJII(new C0NED());
        }
        C0NEB c0nebPW11 = pW();
        if (c0nebPW11 != null) {
            c0nebPW11.LJII(new C0NG8());
        }
        C0NEB c0nebPW12 = pW();
        if (c0nebPW12 != null) {
            c0nebPW12.LJII(new C0NEA());
        }
        C0NEB c0nebPW13 = pW();
        if (c0nebPW13 != null) {
            c0nebPW13.LJII(new C594560NDn(this, (InterfaceC415770GBw) this.p1.getValue()));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            BW();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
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
        this.R = SystemClock.elapsedRealtime();
        EventBusWrapper.register(this);
        System.currentTimeMillis();
        this.f9091t = System.currentTimeMillis();
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL2 != null) {
            iECNativeHomeServiceLJIILJJIL2.LIZ("bottom_mall");
        }
        if (!wW()) {
            if (ABManager.getInstance().getBooleanValue(true, "mall_bottom_tab_opentime", 31744, false)) {
                lValueOf = Long.valueOf(this.f9085Y);
            } else {
                lValueOf = null;
            }
            vW(null, false);
            tW(lValueOf, true);
        } else {
            Bundle bundleOW3 = oW();
            if ((bundleOW3 == null || !bundleOW3.getBoolean("is_landing_tab")) && (iECNativeDataEngine = this.Z) != null) {
                iECNativeDataEngine.onOpenTime(this.f9085Y);
            }
        }
        this.l.put("initPageTime", Long.valueOf(System.currentTimeMillis()));
        MC(new AnonymousClass4(this));
        if (C0NG6.LIZ()) {
            this.o = new C594460NDd(this.n.LIZ);
        }
        CountDownTimerC594660NDx countDownTimerC594660NDx = new CountDownTimerC594660NDx(C0NE2.LIZ());
        countDownTimerC594660NDx.LIZ = new C0NEJ() { // from class: X.0NDi
            @Override // X.C0NEJ
            public final void LIZ() {
            }

            @Override // X.C0NEJ
            public final void onFinish() throws JSONException {
                ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment = this.LIZ;
                shoppingMallBottomEntranceFragment.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", "xtab_homepage");
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("duration", C0NE2.LIZ());
                jSONObject.put("page_name", "xtab_homepage");
                jSONObject.put("enter_from", shoppingMallBottomEntranceFragment.r);
                jSONObject.put("previous_page", shoppingMallBottomEntranceFragment.y);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_mall_stay_duration", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment", "com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment", "reportMallStayDurationEvent", "()V", "0");
            }
        };
        this.H0 = countDownTimerC594660NDx;
        if (!wW()) {
            this.F = new MallBackViewComponent(this, "bottom");
            this.T = new MallLiveWindowComponent(this, "bottom");
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
            mallBackViewComponent.onCreate();
        }
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if ((mallLiveWindowComponent instanceof C0NE9) && mallLiveWindowComponent != null) {
            mallLiveWindowComponent.onCreate();
        }
        LegouExperimentServiceDefault.LJIJJ();
        C2372081Hmd.LIZIZ();
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("tab_position", "bottom");
        bcmParams.put("enter_from", this.l.get("enter_from"));
        bcmParams.put("previous_page", this.l.get("previous_page"));
        bcmParams.put("delivery_unique_id", this.l.get("delivery_unique_id"));
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void s7(Map<String, ? extends Object> map, Set<String> set) {
        C0N3M.LIZJ(new ALambdaS288S0300000_14((Set) set, (Set<String>) map, (Map<String, ? extends Object>) this, (ShoppingMallBottomEntranceFragment) 39));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void LLLLLLLLLL(String type, boolean z) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(type, "type");
        C0NEH.LIZ = z;
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.LLLLLLLLLL(type, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    public final void notifyMallBlockPopups(boolean z, String scene) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.notifyMallBlockPopups(z, scene);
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

    private final void yW(boolean z, boolean z2) {
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC588280MvX interfaceC588280MvX;
        if (z) {
            System.currentTimeMillis();
            ((InterfaceC415770GBw) this.p1.getValue()).start();
            Map mapLIZ = RV().LIZ(this.r, this.v, false);
            if (mapLIZ != null && (interfaceC588280MvX = this.T1) != null) {
                interfaceC588280MvX.LIZJ(mapLIZ);
            }
        } else {
            RV().LIZLLL = false;
            System.currentTimeMillis();
            ((InterfaceC415770GBw) this.p1.getValue()).pause();
        }
        ActivityResultCaller activityResultCaller = this.M;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.bottomTabChange(z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void CW(long j, String str) throws JSONException {
        IECNativeHomeContainer iECNativeHomeContainer;
        InterfaceC588280MvX interfaceC588280MvX;
        IECNativeHomeContainer iECNativeHomeContainer2;
        this.Q = false;
        boolean z = MallDrainageUtil.LIZ;
        ActivityResultCaller activityResultCaller = this.M;
        String strWT = null;
        if (activityResultCaller instanceof IECNativeHomeContainer) {
            iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller;
        } else {
            iECNativeHomeContainer = null;
        }
        if (str != null && ((ArrayList) MallDrainageUtil.LJFF.getValue()).contains(str) && iECNativeHomeContainer != null) {
            strWT = iECNativeHomeContainer.wT();
        }
        Fragment fragmentJW = jW(Long.valueOf(j), this.S, strWT);
        this.M = fragmentJW;
        if ((fragmentJW instanceof IECNativeHomeContainer) && (iECNativeHomeContainer2 = (IECNativeHomeContainer) fragmentJW) != null) {
            iECNativeHomeContainer2.LJLZ(rW());
        }
        InterfaceC588280MvX interfaceC588280MvX2 = this.T1;
        if (interfaceC588280MvX2 != null) {
            interfaceC588280MvX2.LIZLLL(this.P1);
        }
        Map mapLIZ = RV().LIZ(this.r, this.v, false);
        if (mapLIZ != null && (interfaceC588280MvX = this.T1) != null) {
            interfaceC588280MvX.LIZJ(mapLIZ);
        }
        final Fragment fragment = this.M;
        if (fragment != null) {
            EW();
            if (HomepageMallRouteAnimExperiment.isOpen()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0NDr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.a.isAdded()) {
                            return;
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                });
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.emv, fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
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
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("previous_page", str3);
        bcmParams.put("enter_from", str7);
        bcmParams.put("delivery_unique_id", str9);
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
    }

    public final void tW(Long l, boolean z) throws JSONException {
        DataEngineWrapper dataEngine;
        NativeMallGeckoHelper nativeMallGeckoHelperLJFF;
        Long lLJI;
        MixedMallPreloadUtil.LIZ.getClass();
        synchronized (MixedMallPreloadUtil.LJIILJJIL) {
            MixedMallPreloadUtil.LJIILLIIL("homepage_bottom_tab");
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL != null) {
                dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine("bottom_xtab");
            } else {
                dataEngine = null;
            }
            this.Z = dataEngine;
            if (dataEngine != null) {
                C592460N5l.LIZ.getClass();
                dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), getQueryMap());
            }
        }
        final IECNativeDataEngine iECNativeDataEngine = this.Z;
        if (iECNativeDataEngine != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                if (l != null) {
                    iECNativeDataEngine.onOpenTime(l.longValue());
                } else {
                    iECNativeDataEngine.onOpenTime(jCurrentTimeMillis);
                }
            }
            iECNativeDataEngine.onBundleStart(jCurrentTimeMillis);
            if (MixedMallPreloadUtil.LJII && iECNativeDataEngine.isReady()) {
                this.N = true;
                this.f9083O = MixedMallPreloadUtil.LJIIJJI;
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                if (iECNativeHomeServiceLJIILJJIL2 != null && (nativeMallGeckoHelperLJFF = iECNativeHomeServiceLJIILJJIL2.LJFF()) != null && (lLJI = nativeMallGeckoHelperLJFF.LJI()) != null) {
                    this.f9083O = Long.valueOf(lLJI.longValue());
                }
                iECNativeDataEngine.LJII(System.currentTimeMillis(), MixedMallPreloadUtil.LJIIJ);
                if (C01ZB.LIZJ) {
                    if (!MixedMallPreloadUtil.LIZ(this.f9090m, this.l)) {
                        AW();
                        return;
                    }
                    return;
                }
                AW();
                return;
            }
            iECNativeDataEngine.LJIILLIIL(MixedMallPreloadUtil.LJ(), new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment$initNaMallDataEngine$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, Long l2, ECHybridConfigDTO eCHybridConfigDTO) throws JSONException {
                    InterfaceC593620N9x interfaceC593620N9x;
                    boolean zBooleanValue = bool.booleanValue();
                    String str2 = str;
                    Long l3 = l2;
                    ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment = this.this$0;
                    shoppingMallBottomEntranceFragment.N = zBooleanValue;
                    shoppingMallBottomEntranceFragment.f9083O = l3;
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C0NFS c0nfs = C0NFS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("check version in shopping mall , is valid: ");
                    sb.append(zBooleanValue);
                    sb.append(", from: ");
                    sb.append(str2);
                    sb.append(", version: ");
                    sb.append(l3);
                    ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        iECNativeDataEngine.LJII(System.currentTimeMillis(), str2);
                        if (C01ZB.LIZJ) {
                            MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
                            ShoppingMallBottomEntranceFragment shoppingMallBottomEntranceFragment2 = this.this$0;
                            String str3 = shoppingMallBottomEntranceFragment2.f9090m;
                            Map<String, Object> map = shoppingMallBottomEntranceFragment2.l;
                            mixedMallPreloadUtil.getClass();
                            if (!MixedMallPreloadUtil.LIZ(str3, map)) {
                                this.this$0.AW();
                            }
                        } else {
                            this.this$0.AW();
                        }
                        ActivityResultCaller activityResultCaller = this.this$0.M;
                        if ((activityResultCaller instanceof InterfaceC593620N9x) && (interfaceC593620N9x = (InterfaceC593620N9x) activityResultCaller) != null) {
                            interfaceC593620N9x.W7(l3, str2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        boolean z = MallDrainageUtil.LIZ;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        MallDrainageUtil.LIZIZ(this, viewLifecycleOwner);
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onViewCreated()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.emv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.P = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iLIZIZ = C594480NDf.LIZIZ(getActivity());
        FrameLayout frameLayout = this.P;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            FrameLayout frameLayout2 = this.P;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                frameLayout2 = null;
            }
            Context context = frameLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.bottomMargin = DimensUtilKt.dp2Px(context, iLIZIZ);
        }
        C593540N9p.LIZ.getClass();
        if (!C593540N9p.LIZ()) {
            this.L0.LIZJ(new ACListenerS50S0100000_13(this, 53), view);
            C593530N9o.LIZ.getClass();
            if (!C593530N9o.LIZ() || AccountProxyService.userService().isLogin()) {
                this.L0.LJII();
            }
        }
        this.v1 = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.H1);
        Bundle bundleOW = oW();
        if (bundleOW != null) {
            String string = bundleOW.getString("schema", "");
            if (C1027390cjW.LIZ(string)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.checkNotNull(string);
                linkedHashMap.put("schema", string);
                linkedHashMap.put("begin_time", String.valueOf(System.currentTimeMillis()));
                linkedHashMap.put("is_loaded", "false");
                this.S = linkedHashMap;
            }
        }
        MallBackViewComponent mallBackViewComponent = this.F;
        if ((mallBackViewComponent instanceof C0NE9) && mallBackViewComponent != null) {
            mallBackViewComponent.LJIILL();
        }
        MallLiveWindowComponent mallLiveWindowComponent = this.T;
        if ((mallLiveWindowComponent instanceof C0NE9) && mallLiveWindowComponent != null) {
            mallLiveWindowComponent.LJIIL();
        }
        hW();
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler2 = this.g1;
        if (mallPopupPageStraightOutHandler2 != null && mallPopupPageStraightOutHandler2.LIZJ()) {
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler3 = this.g1;
            if (mallPopupPageStraightOutHandler3 != null) {
                mallPopupPageStraightOutHandler3.LJI = new ALambdaS845S0100000_14(this, 852);
            }
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler4 = this.g1;
            if (mallPopupPageStraightOutHandler4 != null) {
                mallPopupPageStraightOutHandler4.LJIIJJI();
            }
        } else {
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler5 = this.g1;
            if (mallPopupPageStraightOutHandler5 != null && mallPopupPageStraightOutHandler5.LIZIZ() && (mallPopupPageStraightOutHandler = this.g1) != null) {
                mallPopupPageStraightOutHandler.LJIIJJI();
            }
            FW();
        }
        C1027220cjF.LIZIZ().tryCloseInnerPage("");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SuperMallFragment.dW(this);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.G = true;
        IECNativeDataEngine iECNativeDataEngine = this.Z;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJ(System.currentTimeMillis());
        }
    }

    public final void vW(Bundle bundle, boolean z) {
        Bundle bundleOW;
        String queryParameter;
        String query;
        String queryParameter2;
        String query2;
        String string;
        String string2;
        if (bundle == null) {
            bundleOW = oW();
        } else {
            bundleOW = bundle;
        }
        Uri uriLJ = null;
        boolean z2 = false;
        if (bundleOW != null && (((string = bundleOW.getString("uri_string")) != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "//mall/xtab", false, 2, (Object) null)) || ((string2 = bundleOW.getString("schema")) != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "//mall/xtab", false, 2, (Object) null)))) {
            z2 = true;
        }
        if (bundle == null) {
            bundle = oW();
        }
        String str = "";
        if (bundle != null) {
            String string3 = bundle.getString("routerParams", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            eW(string3);
            if (!z) {
                mW(this.f9090m);
            } else {
                String str2 = this.f9090m;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema://mall/xtab?");
                sb.append(str2);
                Uri uri = Uri.parse(StringBuilderCache.release(sb));
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str3 : queryParameterNames) {
                    String queryParameter3 = uri.getQueryParameter(str3);
                    if (queryParameter3 == null) {
                        queryParameter3 = "";
                    }
                    linkedHashMap.put(str3, queryParameter3);
                }
                s7(linkedHashMap, null);
            }
            String string4 = bundle.getString("enter_from");
            if (string4 != null) {
                this.l.put("enter_from", gW(string4));
                if (wW()) {
                    string4 = bundle.getString("mob_enter_from", this.r);
                }
                this.r = string4;
            }
            String string5 = bundle.getString("enter_method");
            if (string5 != null) {
                this.l.put("enter_method", string5);
            }
            this.l.put("t_mall_frame_time", Long.valueOf(bundle.getLong("t_mall_frame_time")));
            this.l.put("multi_tab_open_time", Long.valueOf(bundle.getLong("multi_tab_open_time")));
            this.l.put("t_tab_click_time", Long.valueOf(bundle.getLong("t_tab_click_time")));
            this.l.put("is_guide_to_mall_by_schema", Boolean.valueOf(z2));
        }
        if (!wW()) {
            MallBubbleManager mallBubbleManager = MallBubbleManager.LIZ;
            long j = this.s;
            mallBubbleManager.getClass();
            if (MallBubbleManager.LJI(j)) {
                if (!z2) {
                    Uri uriLIZIZ = MallBubbleManager.LIZIZ();
                    if (uriLIZIZ != null && (query2 = uriLIZIZ.getQuery()) != null) {
                        str = query2;
                    }
                    this.f9090m = str;
                    mW(str);
                    if (uriLIZIZ != null && (queryParameter2 = uriLIZIZ.getQueryParameter("enter_from")) != null) {
                        this.l.put("enter_from", gW(queryParameter2));
                        this.r = queryParameter2;
                    }
                    this.D = uriLIZIZ;
                } else {
                    MallBubbleManager.LIZJ = null;
                }
            } else if (MallTabMessageHandler.LJ || MallTabMessageHandler.LJIIIIZZ()) {
                if (!z2) {
                    if (MallTabMessageHandler.LJ) {
                        uriLJ = MallTabMessageHandler.LIZLLL();
                    } else {
                        if (MallTabMessageHandler.LJIIIIZZ()) {
                            uriLJ = MallTabMessageHandler.LJ();
                        }
                        this.f9090m = str;
                        mW(str);
                        if (uriLJ != null && (queryParameter = uriLJ.getQueryParameter("enter_from")) != null) {
                            this.l.put("enter_from", gW(queryParameter));
                            this.r = queryParameter;
                        }
                        this.E = uriLJ;
                    }
                    if (uriLJ != null && (query = uriLJ.getQuery()) != null) {
                        str = query;
                    }
                    this.f9090m = str;
                    mW(str);
                    if (uriLJ != null) {
                        this.l.put("enter_from", gW(queryParameter));
                        this.r = queryParameter;
                    }
                    this.E = uriLJ;
                } else {
                    MallTabMessageHandler.LIZIZ();
                }
            }
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFT c0nft = C0NFT.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initRouterParam, params: ");
        sb2.append(this.f9090m);
        ECMallLogUtil.LIZLLL(c0nft, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment, X.InterfaceC2210001BUt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AQ(android.os.Bundle r18, boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment.AQ(android.os.Bundle, boolean):void");
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void p3(String id, Boolean bool, JSONObject jSONObject) {
        C0NEC c0nec;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!wW()) {
            MallBackViewComponent mallBackViewComponent = this.F;
            if (mallBackViewComponent != null) {
                mallBackViewComponent.LJJ.LIZ(id, bool, jSONObject);
                return;
            }
            return;
        }
        EzMallMultiTab.INSTANCE.getClass();
        LifecycleOwner lifecycleOwner = EzMallMultiTab.LIZ;
        if (lifecycleOwner == null || (c0nec = (C0NEC) ECMultiTabService.LIZ().get(C0NEC.class, lifecycleOwner)) == null) {
            return;
        }
        c0nec.p3(id, bool, jSONObject);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IECNativeDataEngine iECNativeDataEngine = this.Z;
        if (iECNativeDataEngine != null) {
            iECNativeDataEngine.LJIIJ(System.currentTimeMillis());
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NF3 c0nf3 = C0NF3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingMallBottomEntranceFragment#onCreateView()@");
        sb.append(hashCode());
        ECMallLogUtil.LIZLLL(c0nf3, StringBuilderCache.release(sb));
        View viewLJIIIZ = C2236081CXb.LIZIZ.LJIIIZ(R.layout.__res_0x7f0d073b, getContext(), "homepage_mall");
        if (viewLJIIIZ == null) {
            viewLJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d073b, viewGroup, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIZ, R.id.emv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.P = frameLayout;
        C594460NDd c594460NDd = this.o;
        if (c594460NDd != null) {
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                frameLayout = null;
            }
            c594460NDd.LIZIZ(viewLJIIIZ, frameLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIZ, R.id._4q0_res_0x7f0ac754), isDarkMode());
        }
        return viewLJIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v33, types: [T, java.lang.String] */
    private final Fragment jW(Long l, Map map, String str) throws JSONException {
        ECMallFragment fragment;
        String str2;
        long jLongValue;
        boolean z;
        boolean zBooleanValue;
        String str3;
        MallDeliveryMonitor mallDeliveryMonitorLJ;
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        ECMallFragment eCMallFragment = null;
        if (iECNativeHomeServiceLJIILJJIL != null) {
            fragment = iECNativeHomeServiceLJIILJJIL.getFragment();
        } else {
            fragment = null;
        }
        C592460N5l.LIZ.getClass();
        C592320N4x c592320N4xLIZ = C592460N5l.LIZ();
        Map linkedHashMap = new LinkedHashMap();
        String str4 = "";
        if (SuperMallFragment.HV(this)) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C595190NFy c595190NFy = C595190NFy.LIZ;
            String str5 = this.r;
            c595190NFy.getClass();
            String strLIZ = C595190NFy.LIZ(str5);
            String str6 = this.r;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap = MapsKt__MapsKt.toMutableMap(iCommerceServiceLIZIZ.getGrassParams(strLIZ, str6));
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
        if (!linkedHashMap.containsKey("xtab_toast_info") && C1027390cjW.LIZ(str2)) {
            Intrinsics.checkNotNull(str2);
            linkedHashMap.put("xtab_toast_info", str2);
        }
        if (TextUtils.equals(this.r, "product_flow_page_inflow_card")) {
            String str7 = C1027220cjF.LIZIZ().getVideoGuideMallForInflowFeed().get("video_guide_mall");
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("video_guide_mall", str7);
        }
        MixedMallPreloadUtil.LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = FormatExtensionKtKt.toJSONString(C0NHZ.LIZ());
        }
        String str8 = (String) callScope.getCallResult().value;
        if (map != null && !map.isEmpty() && (str3 = this.y1) != null) {
            map.put("delivery_session_id", str3);
            IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
            if (iECNativeHomeServiceLJIILJJIL2 != null && (mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL2.LJ()) != null) {
                String str9 = this.y1;
                if (str9 != null) {
                    str4 = str9;
                }
                mallDeliveryMonitorLJ.LJIIIIZZ(new C595080NFn("parse_params", str4));
            }
        }
        String strLIZ2 = c592320N4xLIZ.LIZ();
        Integer numLJ = c592320N4xLIZ.LJ();
        Boolean boolLJIIZILJ = c592320N4xLIZ.LJIIZILJ();
        Boolean boolLIZLLL = c592320N4xLIZ.LIZLLL();
        boolean z2 = this.N;
        Long l2 = this.f9083O;
        boolean zLIZIZ = MixedMallPreloadUtil.LIZIZ();
        int iSW = sW();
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
        String strNW = nW();
        int iLJIIIIZZ = C592460N5l.LIZ().LJIIIIZZ();
        boolean z3 = this.V0;
        int intValue = ABManager.getInstance().getIntValue(true, "ec_mall_bottom_tab_render_opt", 31744, 1);
        Boolean boolLJIIIZ = C592460N5l.LIZ().LJIIIZ();
        if (boolLJIIIZ != null) {
            zBooleanValue = boolLJIIIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int iLIZIZ = C594480NDf.LIZIZ(getActivity());
        boolean zLJFF = C592460N5l.LIZ().LJFF();
        C0ND2.LIZ.getClass();
        boolean zLIZ5 = C0ND2.LIZ();
        C0NDC.LIZ.getClass();
        int intValue2 = ABManager.getInstance().getIntValue(true, "na_mall_pagecard_delay_init", 31744, 0);
        C0NDD.LIZ.getClass();
        int intValue3 = ABManager.getInstance().getIntValue(true, "na_mall_preload_strategy", 31744, 0);
        C0ND1.LIZ.getClass();
        IECNativeHomeArgument iECNativeHomeArgument = new IECNativeHomeArgument(strLIZ2, numLJ, boolLJIIZILJ, boolLIZLLL, Boolean.valueOf(z2), false, l2, Boolean.valueOf(zLIZIZ), false, iSW, iLIZ, Boolean.valueOf(aD()), z, zLIZ2, zLIZ, "bottom_xtab", jLongValue, strLJIILJJIL, str8, numLJIILLIIL, iLIZ2, zLIZJ, Boolean.valueOf(zLIZ3), Long.valueOf(jLIZ), Boolean.valueOf(zLIZ4), numLJIIJJI, strNW, z3, iLJIIIIZZ, intValue, zBooleanValue, Integer.valueOf(iLIZIZ), zLJFF, zLIZ5, linkedHashMap, intValue2, intValue3, C0ND1.LIZ(), map, null, true, true, false, false, str, l);
        C0NVX c0nvx = C0NVX.LIZ;
        String id = iECNativeHomeArgument.getSceneID();
        c0nvx.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        C0NVX.LIZIZ = id;
        this.C1 = iECNativeHomeArgument.getSceneID();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.T1 = C592080N3z.LIZ(contextRequireContext, iECNativeHomeArgument.getSceneID());
        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("IECNativeHomeArgument", iECNativeHomeArgument);
            bundle.putLong("fmp_start_time", this.R);
            fragment.setArguments(bundle);
        }
        boolean z4 = fragment instanceof IECNativeHomeContainer;
        if (z4) {
            eCMallFragment = fragment;
        }
        if (eCMallFragment != null) {
            eCMallFragment.parentControlVisible(true);
        }
        boolean z5 = fragment instanceof InterfaceC593620N9x;
        if (z5) {
            if (fragment != null) {
                fragment.RS(this);
            }
            if (z5 && fragment != null) {
                fragment.Wa(this);
            }
        }
        if (C01ZB.LIZJ && z5 && fragment != null) {
            fragment.sA();
        }
        C587480MuF c587480MuF = C587480MuF.LIZ;
        Map<String, Object> map2 = this.l;
        c587480MuF.getClass();
        Intrinsics.checkNotNullParameter(map2, "map");
        C587480MuF.LIZIZ = map2;
        if (this.V0 && w2() && z4 && fragment != null) {
            fragment.EC(true);
        }
        return fragment;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2) {
        C584710Mpm.LIZ(str, obj, map, map2);
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECNativeHomeHost
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track(trackLabel, list, l, str, jSONObject);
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
