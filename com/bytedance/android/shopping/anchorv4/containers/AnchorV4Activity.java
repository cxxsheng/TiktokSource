package com.bytedance.android.shopping.anchorv4.containers;

import X.AbstractC333690Cvs;
import X.C0CXE;
import X.C0D56;
import X.C0D57;
import X.C0DSK;
import X.C0DVZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C15PE;
import X.C20563815Rx;
import X.C2399551Ipq;
import X.C303640BoV;
import X.C320820Cb7;
import X.C323210Cey;
import X.C323340CfB;
import X.C324640ChH;
import X.C325330CiO;
import X.C325670Ciw;
import X.C325890CjI;
import X.C325920CjL;
import X.C325960CjP;
import X.C326810Ckm;
import X.C326970Cl2;
import X.C327300ClZ;
import X.C328180Cmz;
import X.C328290CnA;
import X.C328450CnQ;
import X.C328960CoF;
import X.C329560CpD;
import X.C332540Cu1;
import X.C332600Cu7;
import X.C333020Cun;
import X.C333080Cut;
import X.C333640Cvn;
import X.C333680Cvr;
import X.C333840Cw7;
import X.C334320Cwt;
import X.C334330Cwu;
import X.C334970Cxw;
import X.C335180CyH;
import X.C336090Czk;
import X.C337140D3l;
import X.C337370D4i;
import X.C337620D5h;
import X.C338520D8t;
import X.C340310DFq;
import X.C346430DbK;
import X.C357840Dtj;
import X.InterfaceC322340CdZ;
import X.InterfaceC322940CeX;
import X.InterfaceC327280ClX;
import X.InterfaceC327380Clh;
import X.InterfaceC328280Cn9;
import X.InterfaceC328590Cne;
import X.InterfaceC329600CpH;
import X.InterfaceC330860CrJ;
import Y.AConsumerS95S0100000_7;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.frontier.WsConnectionManager;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamActivity;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamParams;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.components.DebugFunctionComponent;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.components.WireframeComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideLayout;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideView;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.monitor.PdpOpenMonitor;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$headViewAbility$1;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.api.PageDestroyTypeEvent;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.internal.LinkedTreeMap;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4Activity extends AbsActivity implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, IDisposableScope, InterfaceC327280ClX, C0CXE, InterfaceC328590Cne, C15PE, InterfaceC322340CdZ, InterfaceC322940CeX, InterfaceC330860CrJ {
    public static final C0D57 M = new C0D57();
    public Object A;
    public boolean B;
    public int C;
    public final Lazy D;
    public ImageView E;
    public ImageView F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f7041J;
    public final int K;
    public ImmersionBar L;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public final lifecycleAwareLazy b;
    public final ReflectViewModelFactory c;
    public final Lazy d;
    public final Lazy e;
    public final boolean f;
    public final Lazy g;
    public final Lazy h;
    public BottomButtonComponent i;
    public C325920CjL j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7042m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7043t;
    public final Lazy u;
    public boolean v;
    public boolean w;
    public boolean x;
    public String y;
    public IEcTurnaroundService z;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // X.InterfaceC322940CeX
    public final LifecycleOwner obtainLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x080b  */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 2061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.onCreate(android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // X.InterfaceC327280ClX
    public final RecyclerView getRecyclerView() {
        return a4().c;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    static {
        HeadVideoAutoPlayController.LIZ.LIZJ();
    }

    public final AnchorV4Param Z3() {
        return (AnchorV4Param) this.d.getValue();
    }

    public final ConfigPageAdapterComponent a4() {
        return (ConfigPageAdapterComponent) this.h.getValue();
    }

    public final TabBindAndScrollReactComponent c4() {
        return (TabBindAndScrollReactComponent) this.n.getValue();
    }

    public final C329560CpD d4() {
        return (C329560CpD) this.k.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final AnchorV4VM h4() {
        return (AnchorV4VM) this.b.getValue();
    }

    @Override // X.InterfaceC328590Cne
    public final void onRemotePackFetched() {
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(h4());
        if (c334970CxwLIZ != null) {
            c334970CxwLIZ.LIZLLL(null);
        }
    }

    @Override // X.InterfaceC322940CeX
    public final FragmentManager provideFragmentManager() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @Override // X.C15PE
    public final View provideTopRightViews() {
        return c4().provideTopRightViews();
    }

    @Override // android.app.Activity
    public final void finish() {
        V4NativeParams nativeParams;
        super.finish();
        AnchorV4Param anchorV4ParamZ3 = Z3();
        if (anchorV4ParamZ3 == null || (nativeParams = anchorV4ParamZ3.getNativeParams()) == null || nativeParams.getSceneTransitionData() == null) {
            overridePendingTransition(0, R.anim.__res_0x7f01012b);
        }
    }

    public final void o4() {
        if (!q4()) {
            super.onBackPressed();
        }
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZ(h4().c);
        k4();
        Y3();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        IPageStateListenerHelper iPageStateListenerHelper = h4().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStart();
        }
    }

    @Override // X.InterfaceC322340CdZ
    public final void openShow() {
        String productId;
        CommonMeta commonMetaBl1 = h4().bl1();
        if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null) {
            C334330Cwu c334330Cwu = AnchorV3DualStreamActivity.o;
            DualStreamParams dualStreamParams = new DualStreamParams(productId);
            c334330Cwu.getClass();
            C334330Cwu.LIZ(this, dualStreamParams);
        }
    }

    @Override // X.InterfaceC327280ClX
    public final void renderFinishFirstImageFrame() {
        if (!C337140D3l.LJI()) {
            ((WireframeComponent) this.o.getValue()).LJJIIZI();
            h4().pl1().LJIIJJI = false;
        }
    }

    public final boolean W3() {
        if (C20563815Rx.LIZIZ(this, getSupportFragmentManager())) {
            C328450CnQ.LIZ.getClass();
            if (BusinessSample.LJFF()) {
                h4().tm1().LIZJ();
                h4().ll1().LIZ();
                return true;
            }
            return true;
        }
        return false;
    }

    public final void n4() {
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMH4 = h4();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMH4);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "click"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        h4().pl1().LJII = true;
        k4();
        Y3();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.w) {
            if (W3()) {
                this.w = false;
            }
        } else if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getHandleBackToOtherAppIfNeed(this) && !h4().El1(new Function1<String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onBackPressed$intercepted$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                ECRouterService.INSTANCE.openSchema(this.this$0, it);
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onBackPressed$intercepted$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                ECRouterService.INSTANCE.openSchema(this.this$0, it);
                this.this$0.o4();
                return Unit.INSTANCE;
            }
        })) {
            o4();
        }
    }

    @Override // X.InterfaceC328590Cne
    public final void onFirstScreenResponseSuccessReturn() {
        if (!C336090Czk.LIZ()) {
            AnchorV3Starter.Companion companion = AnchorV3Starter.LJJJIL;
            CommonMeta commonMetaBl1 = h4().bl1();
            Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$checkLaw$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    if (!bool.booleanValue()) {
                        this.this$0.closeAnchorV4(true, false);
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VMH4 = this.this$0.h4();
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMH4);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("close_method", "risk_control"), TuplesKt.to("page_type", "full_screen"));
                            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail_preload", true, "", false, null);
                        }
                    } else {
                        this.this$0.l4("enter_product_detail");
                    }
                    return Unit.INSTANCE;
                }
            };
            companion.getClass();
            AnchorV3Starter.Companion.LIZ(this, commonMetaBl1, function1);
            return;
        }
        l4("enter_product_detail");
    }

    public final boolean q4() {
        V4NativeParams nativeParams;
        ECSceneTransitionData sceneTransitionData;
        AnchorV4Param anchorV4ParamZ3 = Z3();
        if (anchorV4ParamZ3 != null && (nativeParams = anchorV4ParamZ3.getNativeParams()) != null && (sceneTransitionData = nativeParams.getSceneTransitionData()) != null && sceneTransitionData.getTransitionSharedViewId() != null && sceneTransitionData.getTransitionName() == null && C303640BoV.LIZ(this.F, this.E, this.G, this.H, this.I, this.f7041J)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            this.L = immersionBarWith;
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    public final void X3() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZ = C332600Cu7.LIZ();
        if (this.f) {
            i = R.id.aui;
        } else {
            i = R.id.auh;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C335180CyH.LIZ.getClass();
                if (C335180CyH.LIZIZ()) {
                    if (!h4().M) {
                        iLIZ = 0;
                    }
                } else {
                    C333840Cw7.LIZ.getClass();
                    if (C333840Cw7.LIZ()) {
                        iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702c4);
                    }
                }
                marginLayoutParams.topMargin = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
            }
        }
    }

    public final void k4() {
        String strLIZIZ;
        String strOptString;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        CommonMeta commonMetaBl1 = h4().bl1();
        if (commonMetaBl1 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl1)) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            CommonMeta commonMetaBl12 = h4().bl1();
            Map<String, Object> mapLIZ = null;
            if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                strOptString = jSONObjectLJIJI.optString("log_extra");
            } else {
                strOptString = null;
            }
            CommonMeta commonMetaBl13 = h4().bl1();
            if (commonMetaBl13 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
            }
            adLogUtils.getClass();
            AdLogUtils.LIZJ(strLIZIZ, strOptString, mapLIZ, true);
        }
    }

    public final void Y3() {
        Object objCreateFailure;
        V4NativeParams nativeParams;
        ECSceneTransitionData sceneTransitionData;
        String fractionListenerId;
        V4NativeParams nativeParams2;
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function2<String, String, Unit>> it = ECAnchorV3Service.LJIIIIZZ.iterator();
        while (true) {
            String strLIZLLL = null;
            if (!it.hasNext()) {
                break;
            }
            Function2<String, String, Unit> next = it.next();
            AnchorV4Param anchorV4ParamZ3 = Z3();
            if (anchorV4ParamZ3 != null && (nativeParams2 = anchorV4ParamZ3.getNativeParams()) != null) {
                fractionListenerId = nativeParams2.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            AnchorV4VM anchorV4VMH4 = h4();
            anchorV4VMH4.getClass();
            InterfaceC328280Cn9 interfaceC328280Cn9 = (InterfaceC328280Cn9) new AnchorV4VM$headViewAbility$1(anchorV4VMH4).invoke();
            if (interfaceC328280Cn9 != null) {
                strLIZLLL = interfaceC328280Cn9.LIZLLL();
            }
            next.invoke(fractionListenerId, strLIZLLL);
        }
        if (q4()) {
            try {
                C303640BoV.LIZLLL(this, this.F, this.E, this.G, this.H, this.I, this.f7041J);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.anc14", "fin1ancv4", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                finish();
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        AnchorV4Param anchorV4ParamZ32 = Z3();
        if (anchorV4ParamZ32 != null && (nativeParams = anchorV4ParamZ32.getNativeParams()) != null && (sceneTransitionData = nativeParams.getSceneTransitionData()) != null && sceneTransitionData.getTransitionSharedViewId() != null && sceneTransitionData.getTransitionName() != null) {
            finishAfterTransition();
        } else {
            finish();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        IEShoppingHostService iEShoppingHostService;
        V4NativeParams nativeParams;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        super.onPause();
        PageFinder pageFinderVia = PageFinder.via(this);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMH4 = h4();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VMH4);
        AdNationalTaskInfo taskInfo = null;
        if (anchorV4TrackerImplLIZIZ2 != null) {
            anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("duration", Long.valueOf(h4().kl1())), TuplesKt.to("btm", "a1.b8094.c0.d0"));
            anchorV4TrackerImplLIZIZ2.LIZLLL(null, "a1.b8094.c0.d0", pageFinderVia);
            anchorV4TrackerImplLIZIZ2.LIZ("commodity_duration", true, "", true, pageFinderVia);
        }
        AnchorV4VM anchorV4VMH42 = h4();
        if (!anchorV4VMH42.pl1().LJII && !anchorV4VMH42.pl1().LJIIIIZZ && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(h4())) != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "others"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        BottomButtonComponent bottomButtonComponent = this.i;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = true;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(false);
            }
        }
        this.x = false;
        ((AbstractC333690Cvs) this.r.getValue()).onPause();
        h4().Zk1();
        h4().onPause();
        h4().Il1(h4().pl1().LJFF);
        h4().tm1().LIZIZ();
        AnchorV4Param anchorV4ParamZ3 = Z3();
        if (anchorV4ParamZ3 != null && (nativeParams = anchorV4ParamZ3.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        }
        C0D56.LIZ(taskInfo);
        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) this.D.getValue();
        if (iEShoppingHostService2 != null) {
            iEShoppingHostService2.onConvertPagePause(hashCode());
        }
        if (isFinishing() && (iEShoppingHostService = (IEShoppingHostService) this.D.getValue()) != null) {
            iEShoppingHostService.onLeaveConvertPage(hashCode());
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onStop$2] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        String fractionListenerId;
        V4NativeParams nativeParams;
        super.onStop();
        if (!d4().f1468m) {
            C340310DFq.LIZIZ.interruptResumePlayerOnResume(true, this);
        }
        Observable observableDelay = Observable.just(0).delay(1L, TimeUnit.SECONDS);
        final AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function1<Integer, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.onStop.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                ShoppingOpenAppBackLogWatcher.LIZ.getClass();
                return Boolean.valueOf(ShoppingOpenAppBackLogWatcher.LIZLLL);
            }
        };
        Disposable disposableSubscribe = observableDelay.takeWhile(new Predicate(anonymousClass1) { // from class: X.0CwC
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(anonymousClass1, "function");
                this.a = anonymousClass1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS95S0100000_7((AnonymousClass2) new Function1<Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.onStop.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VMH4 = AnchorV4Activity.this.h4();
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMH4);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZ("product_detail_exit_app", true, "", false, null);
                }
                return Unit.INSTANCE;
            }
        }, 23));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        if (ShoppingOpenAppBackLogWatcher.LIZLLL) {
            h4().K = System.currentTimeMillis();
        }
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJFF.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4ParamZ3 = Z3();
            if (anchorV4ParamZ3 != null && (nativeParams = anchorV4ParamZ3.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        IPageStateListenerHelper iPageStateListenerHelper = h4().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStop();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.anc14", "com_bytedance_android_shopping_anchorv4_containers_AnchorV4Activity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.con19.anc14", "com_bytedance_android_shopping_anchorv4_containers_AnchorV4Activity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public AnchorV4Activity() {
        int i = C332540Cu1.LIZIZ;
        if (i == 2 || i == 4) {
            C337370D4i.LIZ();
        }
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnchorV4VM.class);
        this.b = new lifecycleAwareLazy(this, new ALambdaS128S0400000_7(this, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(4), orCreateKotlinClass, 3));
        this.c = new ReflectViewModelFactory();
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<AnchorV4Param>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$anchorV4Param$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnchorV4Param invoke() {
                Object obj;
                Bundle extras;
                Intent intent = this.this$0.getIntent();
                if (intent != null && (extras = intent.getExtras()) != null) {
                    obj = extras.get("param_key");
                } else {
                    obj = null;
                }
                if (!(obj instanceof AnchorV4Param)) {
                    return null;
                }
                return (AnchorV4Param) obj;
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C320820Cb7>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$jsEventHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C320820Cb7 invoke() {
                return new C320820Cb7(this.this$0.h4());
            }
        });
        this.f = C334320Cwt.LIZLLL;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(292));
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<ConfigPageAdapterComponent>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$configPageAdapterComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConfigPageAdapterComponent invoke() {
                int i2;
                AnchorV4Activity anchorV4Activity = this.this$0;
                if (anchorV4Activity.f) {
                    i2 = R.id.aui;
                } else {
                    i2 = R.id.auh;
                }
                RecyclerView recyclerView = (RecyclerView) anchorV4Activity.findViewById(i2);
                AnchorV4Activity anchorV4Activity2 = this.this$0;
                AnchorV4VM anchorV4VMH4 = anchorV4Activity2.h4();
                AnchorV4Activity anchorV4Activity3 = this.this$0;
                return new ConfigPageAdapterComponent(recyclerView, anchorV4Activity2, anchorV4VMH4, anchorV4Activity3, anchorV4Activity3.getSupportFragmentManager(), this.this$0.findViewById(R.id.bk4), this.this$0.findViewById(R.id.aru), (FrameLayout) this.this$0.findViewById(R.id.asl));
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy(new Function0<C329560CpD>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$videoAndLiveWindowComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C329560CpD invoke() {
                AnchorV4VM anchorV4VMH4 = this.this$0.h4();
                AnchorV4Param anchorV4ParamZ3 = this.this$0.Z3();
                Lifecycle lifecycle = this.this$0.getLifecycle();
                FrameLayout frameLayout = (FrameLayout) this.this$0.findViewById(R.id.asx);
                final AnchorV4Activity anchorV4Activity = this.this$0;
                return new C329560CpD(frameLayout, anchorV4VMH4, anchorV4ParamZ3, lifecycle, new InterfaceC329600CpH() { // from class: X.0Cj7
                    @Override // X.InterfaceC329600CpH
                    public final View LIZ() {
                        return anchorV4Activity.findViewById(R.id.x8r);
                    }
                }, 1);
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 297));
        this.f7042m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 296));
        this.n = LazyKt__LazyJVMKt.lazy(new Function0<TabBindAndScrollReactComponent>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$tabBindAndScrollReactComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TabBindAndScrollReactComponent invoke() {
                int i2;
                AnchorV4VM anchorV4VMH4 = this.this$0.h4();
                AnchorV4Activity anchorV4Activity = this.this$0;
                if (anchorV4Activity.f) {
                    i2 = R.id.aui;
                } else {
                    i2 = R.id.auh;
                }
                RecyclerView recyclerView = (RecyclerView) anchorV4Activity.findViewById(i2);
                C323210Cey c323210Cey = (C323210Cey) this.this$0.findViewById(R.id.avm);
                C327300ClZ c327300ClZ = (C327300ClZ) this.this$0.findViewById(R.id.avr);
                C325960CjP c325960CjP = (C325960CjP) this.this$0.findViewById(R.id.avo);
                View viewFindViewById = this.this$0.findViewById(R.id.avn);
                View viewFindViewById2 = this.this$0.findViewById(R.id.bk4);
                LongContentLabelComponentView longContentLabelComponentView = (LongContentLabelComponentView) this.this$0.findViewById(R.id.x8r);
                ViewGroup viewGroup = (ViewGroup) this.this$0.findViewById(R.id.thx);
                AnchorV4PlaybackArea anchorV4PlaybackArea = (AnchorV4PlaybackArea) this.this$0.findViewById(R.id.thw);
                ViewGroup viewGroup2 = (ViewGroup) this.this$0.findViewById(R.id.thy);
                final AnchorV4Activity anchorV4Activity2 = this.this$0;
                return new TabBindAndScrollReactComponent(anchorV4VMH4, recyclerView, c323210Cey, c327300ClZ, c325960CjP, viewFindViewById, null, viewFindViewById2, longContentLabelComponentView, this.this$0.h4().l, (ViewGroup) this.this$0.findViewById(R.id.asl), this.this$0.getLifecycle(), null, null, null, this.this$0.a4().LJIIL().I, new C325670Ciw(viewGroup, anchorV4PlaybackArea, viewGroup2, new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$tabBindAndScrollReactComponent$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        return Boolean.valueOf(anchorV4Activity2.d4().LJJJJIZL());
                    }
                }), (C326970Cl2) this.this$0.l.getValue(), (C333020Cun) this.this$0.f7042m.getValue());
            }
        });
        this.o = LazyKt__LazyJVMKt.lazy(new Function0<WireframeComponent>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$wireFrameComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ WireframeComponent invoke() {
                int i2;
                ViewGroup viewGroup = (ViewGroup) this.this$0.findViewById(R.id.as3);
                AnchorV4VM anchorV4VMH4 = this.this$0.h4();
                AnchorV4Activity anchorV4Activity = this.this$0;
                if (anchorV4Activity.f) {
                    i2 = R.id.aui;
                } else {
                    i2 = R.id.auh;
                }
                return new WireframeComponent(viewGroup, anchorV4VMH4, (RecyclerView) anchorV4Activity.findViewById(i2), this.this$0);
            }
        });
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 298));
        this.q = LazyKt__LazyJVMKt.lazy(new Function0<C324640ChH>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$skuBindComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C324640ChH invoke() {
                int i2;
                AnchorV4Activity anchorV4Activity = this.this$0;
                if (anchorV4Activity.f) {
                    i2 = R.id.aui;
                } else {
                    i2 = R.id.auh;
                }
                return new C324640ChH((RecyclerView) anchorV4Activity.findViewById(i2), this.this$0.h4());
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy(new Function0<C333080Cut>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$screenCaptureComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C333080Cut invoke() {
                AnchorV4Activity anchorV4Activity = this.this$0;
                AnchorV4VM anchorV4VMH4 = anchorV4Activity.h4();
                PageFinder pageFinderVia = PageFinder.via(this.this$0);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                return new C333080Cut(anchorV4Activity, anchorV4VMH4, pageFinderVia);
            }
        });
        this.s = LazyKt__LazyJVMKt.lazy(new Function0<DebugFunctionComponent>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$debugComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ DebugFunctionComponent invoke() {
                return new DebugFunctionComponent((FrameLayout) this.this$0.findViewById(R.id.asl), this.this$0.findViewById(R.id.bk4));
            }
        });
        this.f7043t = LazyKt__LazyJVMKt.lazy(new Function0<C323340CfB>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$leftPanGuideComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C323340CfB invoke() {
                int i2;
                AnchorV4VM anchorV4VMH4 = this.this$0.h4();
                AnchorV4Activity anchorV4Activity = this.this$0;
                if (anchorV4Activity.f) {
                    i2 = R.id.aui;
                } else {
                    i2 = R.id.auh;
                }
                return new C323340CfB(anchorV4VMH4, (RecyclerView) anchorV4Activity.findViewById(i2), (LeftPanGuideLayout) this.this$0.findViewById(R.id.oo4), (LeftPanGuideView) this.this$0.findViewById(R.id.oo5));
            }
        });
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 294));
        this.v = true;
        this.y = "";
        this.D = LazyKt__LazyJVMKt.lazy((AnchorV4Activity$hostService$2) new Function0<IEShoppingHostService>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$hostService$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IEShoppingHostService invoke() {
                return (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            }
        });
        this.K = System.identityHashCode(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String fractionListenerId;
        V4NativeParams nativeParams;
        IECUserTrackerMarketingService marketingService;
        try {
            h4().Jl1();
            ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
            long j = h4().pl1().LJJII;
            String str = h4().c;
            eCProcessMonitor.getClass();
            ECProcessMonitor.LJIIZILJ(j, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.anc14", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        a4().onDestroy();
        super.onDestroy();
        C303640BoV.LIZIZ();
        if (this.B) {
            return;
        }
        BottomButtonComponent bottomButtonComponent = this.i;
        if (bottomButtonComponent != null) {
            EventBusWrapper.unregister(bottomButtonComponent);
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LIZJ();
            }
        }
        ((AbstractC333690Cvs) this.l.getValue()).onDestroy();
        ((AbstractC333690Cvs) this.f7042m.getValue()).onDestroy();
        d4().LJJL();
        ImmersionBar immersionBar = this.L;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        JediView.DefaultImpls.getLifecycleOwner(this);
        getLifecycle().removeObserver(h4());
        if (h4().pl1().LJIIJJI) {
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VMH4 = h4();
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMH4);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type", "full_screen"));
                anchorV4TrackerImplLIZIZ.LIZ("close_product_detail_preload", true, "", false, null);
            }
        }
        h4().onDestroy();
        C328960CoF.LIZ.getClass();
        SceneInfo sceneInfo = C328960CoF.LIZJ;
        C0DVZ c0dvz = C328960CoF.LIZIZ;
        if (sceneInfo != null && c0dvz != null) {
            WsConnectionManager.INSTANCE.unregister(sceneInfo, c0dvz);
        }
        GULShowManager gULShowManagerLl1 = h4().ll1();
        gULShowManagerLl1.LIZ.clear();
        CompositeDisposable compositeDisposable = gULShowManagerLl1.LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null) {
            iECUserTrackerService.leavePage(new UserTrackerContext(this, "product_detail", true, null, null));
        }
        IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
            marketingService.postAction("product_detail_visit_seconds", PostActionType.END_DURATION, "product_detail");
        }
        C2399551Ipq.LIZIZ.getIECLightMissionService().removeObserver(this, this.A);
        String sessionId = null;
        this.A = null;
        EventBusWrapper.post(PageDestroyTypeEvent.PRODUCT_DETAIL_FULL);
        ((C320820Cb7) this.e.getValue()).LIZ();
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJI.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4ParamZ3 = Z3();
            if (anchorV4ParamZ3 != null && (nativeParams = anchorV4ParamZ3.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
        ((AbstractC333690Cvs) this.o.getValue()).clearDisposable();
        c4().clearDisposable();
        InterfaceC327380Clh interfaceC327380Clh = c4().s;
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.onDestroy();
        }
        if (C0DSK.LIZ()) {
            Lazy lazy = CommentPreloadHelper.LIZ;
            CommentPreloadHelper.LIZJ(this.C, this);
        }
        ((AbstractC333690Cvs) this.u.getValue()).onDestroy();
        AnchorV4Param anchorV4ParamZ32 = Z3();
        if (anchorV4ParamZ32 != null) {
            sessionId = anchorV4ParamZ32.getSessionId();
        }
        C333680Cvr.LIZIZ(sessionId);
        PdpOpenMonitor pdpOpenMonitor = h4().G3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call AnchorV4Activity.onDestroy this=");
        sb.append(this.K);
        pdpOpenMonitor.LIZ(StringBuilderCache.release(sb), false);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        AdNationalTaskInfo taskInfo;
        String fractionListenerId;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        String normalSkuId;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String str = h4().c;
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJ = str;
        if (!this.v && ((ECExperiments.LJJIIJ() && h4().b1) || !ECExperiments.LJJIIJ())) {
            h4().jm1();
            h4().b1 = false;
        }
        AnchorV4VM anchorV4VMH4 = h4();
        if (anchorV4VMH4.K > 0) {
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - h4().K) / 1000);
            a4().LJIIL().LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("background_time", Integer.valueOf(iCurrentTimeMillis))), false);
            GlobalActionHandler globalActionHandler = anchorV4VMH4.H2;
            if (globalActionHandler != null) {
                globalActionHandler.LJ();
            }
            anchorV4VMH4.K = 0L;
            AnchorV4TrackerImpl anchorV4TrackerImpl = h4().H0;
            if (anchorV4TrackerImpl != null) {
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("background_time", Integer.valueOf(iCurrentTimeMillis));
                CommonMeta commonMetaBl1 = h4().bl1();
                if (commonMetaBl1 == null || (normalSkuId = commonMetaBl1.getNormalSkuId()) == null) {
                    normalSkuId = "";
                }
                pairArr[1] = TuplesKt.to("pdp_selected_sku_id", normalSkuId);
                anchorV4TrackerImpl.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImpl.LIZ("leave_pdp_duration", true, "", false, null);
            }
        }
        this.v = false;
        d4().LJJLI();
        h4().em1();
        h4().onResume();
        this.x = true;
        BottomButtonComponent bottomButtonComponent = this.i;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = false;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(true);
            }
        }
        ((AbstractC333690Cvs) this.r.getValue()).onResume();
        h4().tm1().LIZJ();
        AnchorV4Param anchorV4ParamZ3 = Z3();
        if (anchorV4ParamZ3 != null && (nativeParams2 = anchorV4ParamZ3.getNativeParams()) != null) {
            taskInfo = nativeParams2.getTaskInfo();
        } else {
            taskInfo = null;
        }
        C0D56.LIZIZ(taskInfo);
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) this.D.getValue();
        if (iEShoppingHostService != null) {
            iEShoppingHostService.onConvertPageResume(hashCode());
        }
        ECAnchorV3Service.LIZ.getClass();
        Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJ.iterator();
        while (it.hasNext()) {
            Function1<String, Unit> next = it.next();
            AnchorV4Param anchorV4ParamZ32 = Z3();
            if (anchorV4ParamZ32 != null && (nativeParams = anchorV4ParamZ32.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId);
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$10, reason: invalid class name */
    public /* synthetic */ class AnonymousClass10 extends PropertyReference1Impl {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        public AnonymousClass10() {
            super(AnchorV4State.class, "componentVOS", "getComponentVOS()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getComponentVOS();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$11, reason: invalid class name */
    public /* synthetic */ class AnonymousClass11 extends PropertyReference1Impl {
        public static final AnonymousClass11 INSTANCE = new AnonymousClass11();

        public AnonymousClass11() {
            super(AnchorV4State.class, "detailHeadVO", "getDetailHeadVO()Lcom/bytedance/android/shopping/anchorv4/voavhs/detailhead/AnchorV4DetailHeadVO;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getDetailHeadVO();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$12, reason: invalid class name */
    public /* synthetic */ class AnonymousClass12 extends PropertyReference1Impl {
        public static final AnonymousClass12 INSTANCE = new AnonymousClass12();

        public AnonymousClass12() {
            super(AnchorV4State.class, "detailImageVOS", "getDetailImageVOS()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getDetailImageVOS();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$13, reason: invalid class name */
    public /* synthetic */ class AnonymousClass13 extends PropertyReference1Impl {
        public static final AnonymousClass13 INSTANCE = new AnonymousClass13();

        public AnonymousClass13() {
            super(AnchorV4State.class, "unifiedTipsVOS", "getUnifiedTipsVOS()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getUnifiedTipsVOS();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$14, reason: invalid class name */
    public /* synthetic */ class AnonymousClass14 extends PropertyReference1Impl {
        public static final AnonymousClass14 INSTANCE = new AnonymousClass14();

        public AnonymousClass14() {
            super(AnchorV4State.class, "guessUVOS", "getGuessUVOS()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getGuessUVOS();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$16, reason: invalid class name */
    public /* synthetic */ class AnonymousClass16 extends PropertyReference1Impl {
        public static final AnonymousClass16 INSTANCE = new AnonymousClass16();

        public AnonymousClass16() {
            super(AnchorV4State.class, "shopRecommends", "getShopRecommends()Lcom/bytedance/android/shopping/anchorv3/repository/dto/PromotionRecommendResponse;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getShopRecommends();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$18, reason: invalid class name */
    public /* synthetic */ class AnonymousClass18 extends PropertyReference1Impl {
        public static final AnonymousClass18 INSTANCE = new AnonymousClass18();

        public AnonymousClass18() {
            super(AnchorV4State.class, "instantRevisionRecommendData", "getInstantRevisionRecommendData()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getInstantRevisionRecommendData();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$20, reason: invalid class name */
    public /* synthetic */ class AnonymousClass20 extends PropertyReference1Impl {
        public static final AnonymousClass20 INSTANCE = new AnonymousClass20();

        public AnonymousClass20() {
            super(AnchorV4State.class, "detailImageList", "getDetailImageList()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getDetailImageList();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$22, reason: invalid class name */
    public /* synthetic */ class AnonymousClass22 extends PropertyReference1Impl {
        public static final AnonymousClass22 INSTANCE = new AnonymousClass22();

        public AnonymousClass22() {
            super(AnchorV4State.class, "supermarketCartBarData", "getSupermarketCartBarData()Ljava/util/Map;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getSupermarketCartBarData();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$24, reason: invalid class name */
    public /* synthetic */ class AnonymousClass24 extends PropertyReference1Impl {
        public static final AnonymousClass24 INSTANCE = new AnonymousClass24();

        public AnonymousClass24() {
            super(AnchorV4State.class, "commentPreloadData", "getCommentPreloadData()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getCommentPreloadData();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$26, reason: invalid class name */
    public /* synthetic */ class AnonymousClass26 extends PropertyReference1Impl {
        public static final AnonymousClass26 INSTANCE = new AnonymousClass26();

        public AnonymousClass26() {
            super(AnchorV4State.class, "collapseInfo", "getCollapseInfo()Lcom/bytedance/android/shopping/anchorv4/vm/CollapseInfo;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getCollapseInfo();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$28, reason: invalid class name */
    public /* synthetic */ class AnonymousClass28 extends PropertyReference1Impl {
        public static final AnonymousClass28 INSTANCE = new AnonymousClass28();

        public AnonymousClass28() {
            super(AnchorV4State.class, "topRightControlsVO", "getTopRightControlsVO()Lcom/bytedance/android/shopping/anchorv4/nav/controls/TopRightControlsVO;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getTopRightControlsVO();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$29, reason: invalid class name */
    public /* synthetic */ class AnonymousClass29 extends PropertyReference1Impl {
        public static final AnonymousClass29 INSTANCE = new AnonymousClass29();

        public AnonymousClass29() {
            super(AnchorV4State.class, "topNavVO", "getTopNavVO()Lcom/bytedance/android/shopping/anchorv4/topnav/TopNavVO;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getTopNavVO();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$31, reason: invalid class name */
    public /* synthetic */ class AnonymousClass31 extends PropertyReference1Impl {
        public static final AnonymousClass31 INSTANCE = new AnonymousClass31();

        public AnonymousClass31() {
            super(AnchorV4State.class, "bottomButtonVO", "getBottomButtonVO()Lcom/bytedance/android/shopping/anchorv4/bottom/BottomButtonVO;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getBottomButtonVO();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$33, reason: invalid class name */
    public /* synthetic */ class AnonymousClass33 extends PropertyReference1Impl {
        public static final AnonymousClass33 INSTANCE = new AnonymousClass33();

        public AnonymousClass33() {
            super(AnchorV4State.class, "bottomNavVO", "getBottomNavVO()Lcom/bytedance/android/shopping/anchorv4/bottomnav/BottomNavVO;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getBottomNavVO();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$35, reason: invalid class name */
    public /* synthetic */ class AnonymousClass35 extends PropertyReference1Impl {
        public static final AnonymousClass35 INSTANCE = new AnonymousClass35();

        public AnonymousClass35() {
            super(AnchorV4State.class, "scrollNodes", "getScrollNodes()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getScrollNodes();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends PropertyReference1Impl {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(AnchorV4State.class, "showGuessULike", "getShowGuessULike()Lcom/bytedance/android/shopping/anchorv3/guessulike/model/GuessULikeByMallInfo;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getShowGuessULike();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends PropertyReference1Impl {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(AnchorV4State.class, "templates", "getTemplates()Ljava/util/Map;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getTemplates();
        }
    }

    /* renamed from: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$onCreate$8, reason: invalid class name */
    public /* synthetic */ class AnonymousClass8 extends PropertyReference1Impl {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        public AnonymousClass8() {
            super(AnchorV4State.class, "bottomTipsVisible", "getBottomTipsVisible()Ljava/lang/Boolean;", 0);
        }

        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return ((AnchorV4State) obj).getBottomTipsVisible();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        h4().Ql1(outState);
    }

    @Override // X.InterfaceC327280ClX
    public final void toggleStatusFont(boolean z) {
        ImmersionBar immersionBar = this.L;
        if (immersionBar != null) {
            immersionBar.reset();
            immersionBar.statusBarDarkFont(z);
            immersionBar.init();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            C2399551Ipq.LIZIZ.getIECLightMissionService().dispatchShopPageTouchEvent(ev, this.A);
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        C2399551Ipq.LIZIZ.getIECLightMissionService().dispatchShopPageTouchEvent(ev, this.A);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    public final void j4(boolean z) {
        int i;
        if (z) {
            if (this.j != null) {
                return;
            }
        } else if (this.i != null) {
            return;
        }
        if (z) {
            BottomButtonComponent bottomButtonComponent = this.i;
            if (bottomButtonComponent != null) {
                bottomButtonComponent.a.b2 = null;
                EventBusWrapper.unregister(bottomButtonComponent);
                C325330CiO c325330CiO = bottomButtonComponent.c;
                if (c325330CiO != null) {
                    c325330CiO.LIZJ();
                }
            }
            this.i = null;
            this.j = new C325920CjL(h4(), (C325890CjI) findViewById(R.id.arv), a4().LJIIL().I);
            return;
        }
        C325920CjL c325920CjL = this.j;
        if (c325920CjL != null) {
            c325920CjL.LJII();
        }
        this.j = null;
        AnchorV4VM anchorV4VMH4 = h4();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        C325330CiO c325330CiO2 = (C325330CiO) findViewById(R.id.aro);
        if (this.f) {
            i = R.id.aui;
        } else {
            i = R.id.auh;
        }
        this.i = new BottomButtonComponent(anchorV4VMH4, supportFragmentManager, c325330CiO2, (RecyclerView) findViewById(i), a4().LJIIL().I);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.con19.anc14", "INVOKESPECIAL_com_bytedance_android_shopping_anchorv4_containers_AnchorV4Activity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (findViewById(R.id.asl) != null) {
            ((C333020Cun) this.f7042m.getValue()).LJIJJ(C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenWidthDp)), C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenHeightDp)));
        }
    }

    public final void l4(String str) {
        String skuId;
        Long productMinPrice;
        Long discountMinPrice;
        Long regularPrice;
        Long subsidyPrice;
        Long subsidyMarketPrice;
        String str2;
        V4NativeParams nativeParams;
        String skuId2;
        Long productMinPrice2;
        Long discountMinPrice2;
        Long regularPrice2;
        Long subsidyPrice2;
        Long subsidyMarketPrice2;
        String productBuyStatus;
        Object obj;
        Object obj2;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMH4 = h4();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMH4);
        String str3 = ProfileManager.VERSION;
        String str4 = "3_4";
        String productBuyStatus2 = null;
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[12];
            pairArr[0] = TuplesKt.to("log_id", h4().vl1().LIZIZ);
            CommonMeta commonMetaBl1 = h4().bl1();
            if (commonMetaBl1 != null) {
                skuId2 = commonMetaBl1.getSkuId();
            } else {
                skuId2 = null;
            }
            pairArr[1] = TuplesKt.to("sku_id", skuId2);
            CommonMeta commonMetaBl12 = h4().bl1();
            if (commonMetaBl12 != null) {
                productMinPrice2 = commonMetaBl12.getProductMinPrice();
            } else {
                productMinPrice2 = null;
            }
            pairArr[2] = TuplesKt.to("effective_min_price", productMinPrice2);
            CommonMeta commonMetaBl13 = h4().bl1();
            if (commonMetaBl13 != null) {
                discountMinPrice2 = commonMetaBl13.getDiscountMinPrice();
            } else {
                discountMinPrice2 = null;
            }
            pairArr[3] = TuplesKt.to("discount_min_price", discountMinPrice2);
            CommonMeta commonMetaBl14 = h4().bl1();
            if (commonMetaBl14 != null) {
                regularPrice2 = commonMetaBl14.getRegularPrice();
            } else {
                regularPrice2 = null;
            }
            pairArr[4] = TuplesKt.to("regular_price", regularPrice2);
            CommonMeta commonMetaBl15 = h4().bl1();
            if (commonMetaBl15 != null) {
                subsidyPrice2 = commonMetaBl15.getSubsidyPrice();
            } else {
                subsidyPrice2 = null;
            }
            pairArr[5] = TuplesKt.to("subsidy_price", subsidyPrice2);
            CommonMeta commonMetaBl16 = h4().bl1();
            if (commonMetaBl16 != null) {
                subsidyMarketPrice2 = commonMetaBl16.getSubsidyMarketPrice();
            } else {
                subsidyMarketPrice2 = null;
            }
            pairArr[6] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice2);
            CommonMeta commonMetaBl17 = h4().bl1();
            if (commonMetaBl17 != null) {
                productBuyStatus = commonMetaBl17.getProductBuyStatus();
            } else {
                productBuyStatus = null;
            }
            pairArr[7] = TuplesKt.to("product_buy_status", productBuyStatus);
            if (h4().pl1().LJIILLIIL) {
                obj = "3_4";
            } else {
                obj = "1_1";
            }
            pairArr[8] = TuplesKt.to("main_pic_size", obj);
            if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[9] = TuplesKt.to("is_auth", obj2);
            pairArr[10] = TuplesKt.to("btm", "a1.b8094.c0.d0");
            pairArr[11] = TuplesKt.to("schema", h4().ol1());
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("enter_product_detail", true, "", false, PageFinder.via(this));
        }
        Pair[] pairArr2 = new Pair[12];
        pairArr2[0] = TuplesKt.to("log_id", h4().vl1().LIZIZ);
        CommonMeta commonMetaBl18 = h4().bl1();
        if (commonMetaBl18 != null) {
            skuId = commonMetaBl18.getSkuId();
        } else {
            skuId = null;
        }
        pairArr2[1] = TuplesKt.to("sku_id", skuId);
        CommonMeta commonMetaBl19 = h4().bl1();
        if (commonMetaBl19 != null) {
            productMinPrice = commonMetaBl19.getProductMinPrice();
        } else {
            productMinPrice = null;
        }
        pairArr2[2] = TuplesKt.to("effective_min_price", productMinPrice);
        CommonMeta commonMetaBl110 = h4().bl1();
        if (commonMetaBl110 != null) {
            discountMinPrice = commonMetaBl110.getDiscountMinPrice();
        } else {
            discountMinPrice = null;
        }
        pairArr2[3] = TuplesKt.to("discount_min_price", discountMinPrice);
        CommonMeta commonMetaBl111 = h4().bl1();
        if (commonMetaBl111 != null) {
            regularPrice = commonMetaBl111.getRegularPrice();
        } else {
            regularPrice = null;
        }
        pairArr2[4] = TuplesKt.to("regular_price", regularPrice);
        CommonMeta commonMetaBl112 = h4().bl1();
        if (commonMetaBl112 != null) {
            subsidyPrice = commonMetaBl112.getSubsidyPrice();
        } else {
            subsidyPrice = null;
        }
        pairArr2[5] = TuplesKt.to("subsidy_price", subsidyPrice);
        CommonMeta commonMetaBl113 = h4().bl1();
        if (commonMetaBl113 != null) {
            subsidyMarketPrice = commonMetaBl113.getSubsidyMarketPrice();
        } else {
            subsidyMarketPrice = null;
        }
        pairArr2[6] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
        CommonMeta commonMetaBl114 = h4().bl1();
        if (commonMetaBl114 != null) {
            productBuyStatus2 = commonMetaBl114.getProductBuyStatus();
        }
        pairArr2[7] = TuplesKt.to("product_buy_status", productBuyStatus2);
        if (!h4().pl1().LJIILLIIL) {
            str4 = "1_1";
        }
        pairArr2[8] = TuplesKt.to("main_pic_size", str4);
        if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            str3 = "0";
        }
        pairArr2[9] = TuplesKt.to("is_auth", str3);
        CommonMeta commonMetaBl115 = h4().bl1();
        if (commonMetaBl115 != null && commonMetaBl115.getFromLive()) {
            str2 = "live";
        } else {
            AnchorV4Param anchorV4Param = h4().e;
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFullMode()) {
                str2 = "full";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
        }
        pairArr2[10] = TuplesKt.to("pdp_type", str2);
        pairArr2[11] = TuplesKt.to("status", "0");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        LinkedTreeMap<String, Object> linkedTreeMapIm1 = h4().im1();
        if (linkedTreeMapIm1 != null) {
            mapMutableMapOf.putAll(linkedTreeMapIm1);
        }
        C338520D8t.LIZ.getClass();
        C338520D8t.LIZJ(mapMutableMapOf);
    }

    @Override // X.InterfaceC327280ClX
    public final void closeAnchorV4(boolean z, boolean z2) {
        if (z) {
            h4().el1();
        }
        if (z2 && h4().El1(new Function1<String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$closeAnchorV4$intercepted$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                ECRouterService.INSTANCE.openSchema(this.this$0, it);
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity$closeAnchorV4$intercepted$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                ECRouterService.INSTANCE.openSchema(this.this$0, it);
                this.this$0.n4();
                return Unit.INSTANCE;
            }
        })) {
            return;
        }
        n4();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AnchorV4Activity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd A[PHI: r13 r14 r19
      0x00dd: PHI (r13v2 boolean) = (r13v0 boolean), (r13v3 boolean) binds: [B:103:0x0241, B:38:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:103:0x0241, B:38:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r19v3 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:103:0x0241, B:38:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0234  */
    @Override // X.C0CXE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r37, int r38, java.lang.Integer r39, java.util.Map<java.lang.String, ? extends java.lang.Object> r40) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity.openComment(com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, int, java.lang.Integer, java.util.Map):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
