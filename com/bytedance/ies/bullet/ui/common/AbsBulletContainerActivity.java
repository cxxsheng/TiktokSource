package com.bytedance.ies.bullet.ui.common;

import X.AbstractC1510410pIa;
import X.C0WR6;
import X.C1068203zp;
import X.C1224980hsD;
import X.C1430480nDf;
import X.C1524020peX;
import X.C1525980phh;
import X.C1529320pn5;
import X.C1532390ps2;
import X.C1534550pvW;
import X.C1534970pwC;
import X.C1535530px6;
import X.C1536570pym;
import X.C1536620pyr;
import X.C1536650pyu;
import X.C1541590q6s;
import X.C1546710qF8;
import X.C652602Zt;
import X.C840940Ws5;
import X.C853500XTl;
import X.C964960b6p;
import X.ViewTreeObserverOnGlobalLayoutListenerC1536630pys;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS3S1100100_31;
import Y.ACallableS8S2100000_31;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager$lastViewHashCodes$1;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.container.api.ILongClickListenerProvider;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.BulletWebContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IActionModeProvider;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.router.config.StackManager;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.bullet.ui.common.container.IBulletEventInterceptor;
import com.bytedance.ies.bullet.ui.common.container.IFullScreenController;
import com.bytedance.ies.bullet.ui.common.view.AutoRTLImageView;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public abstract class AbsBulletContainerActivity extends AbsActivity implements IBulletEventInterceptor, IFullScreenController, IBulletLifeCycle, IRouterAbilityProvider, IActionModeProvider, ILongClickListenerProvider {
    public static final C1536650pyu Companion = new Object() { // from class: X.0pyu
    };
    public static boolean initializeDefaultBid;
    public BulletContainerView bulletContainerView;
    public BulletContext bulletContext;
    public Bundle bundle;
    public BDXContainerModel containerModel;
    public ContextProviderFactory contextProviderFactory;
    public boolean hasShowKeyBoardAuto;
    public ImmersionBar immersionBar;
    public boolean isFirstShow;
    public boolean isUseOuterContainer;
    public ILynxClientDelegate lynxClient;
    public Boolean openPreRenderOpt;
    public boolean openReUseOpt;
    public boolean openedPopup;
    public ViewGroup rootLayout;
    public View titleBar;
    public IBulletViewProvider.IBulletTitleBarProvider titleBarProvider;
    public BDXPageModel uiModel;
    public Uri uri;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final IBulletActivityWrapper activityWrapper = new C1541590q6s() { // from class: X.0pyq
        @Override // X.C1541590q6s, com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
        public final void LIZJ() {
            this.c.doBackPress();
        }

        {
            super(this.c);
        }
    };
    public boolean canBack = true;
    public AtomicBoolean isPause = new AtomicBoolean(false);
    public final Lazy poolService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 205));
    public final C1536620pyr softKeyboardHelper = new C1536620pyr();
    public C1529320pn5 annieXContainer = new C1529320pn5();
    public int originalRequestOrientation = 1;

    public static void android_view_ViewGroup_fork_by_sceneContext_setId(ViewGroup viewGroup, int i) {
        viewGroup.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity.enterFullScreen()");
    }

    /* renamed from: com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_-594902966_com_bytedance_ies_uikit_base_AbsActivity_onRequestPermissionsResult_super, reason: not valid java name */
    public static void m415x2c4f217b(AbsActivity absActivity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, absActivity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, absActivity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(-594902966);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "com/bytedance/ies/uikit/base/AbsActivity", "onRequestPermissionsResult", absActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Deprecated(message = "use #titleBarProvider instead")
    public static /* synthetic */ void getTitleBar$annotations() {
    }

    @Override // com.bytedance.ies.bullet.core.container.IActionModeProvider
    public void callAction(int i, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public String getBid() {
        return "default_bid";
    }

    public boolean initOuterContainer(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return false;
    }

    public void onActivityLoadUri() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onClose() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    public void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(this, z);
    }

    @Deprecated(message = "即将废弃的接口，请使用 IViewService 来定制 LoadingView")
    public View provideErrorView() {
        return null;
    }

    @Deprecated(message = "即将废弃的接口，请使用 IViewService 来定制 LoadingView")
    public View provideLoadingView() {
        return null;
    }

    @Deprecated(message = "即将废弃的接口，请使用 IViewService 来定制 LoadingView")
    public FrameLayout.LayoutParams provideLoadingViewLayoutParams() {
        return null;
    }

    public CharSequence provideTitleBarText() {
        return "";
    }

    public void setTitleBarStatus(TitleBarConfig titleBarConfig) {
    }

    @Override // com.bytedance.ies.bullet.ui.common.container.IBulletEventInterceptor
    public boolean shouldInterceptBackgroundEvent() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.container.IBulletEventInterceptor
    public boolean shouldInterceptForegroundEvent() {
        return false;
    }

    public boolean shouldStatusBarUseDarkFontByDefault() {
        return true;
    }

    public final IBulletActivityWrapper getActivityWrapper() {
        return this.activityWrapper;
    }

    public final BulletContainerView getBulletContainerView() {
        return this.bulletContainerView;
    }

    public final BulletContext getBulletContext() {
        return this.bulletContext;
    }

    public final boolean getCanBack() {
        return this.canBack;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    public final Boolean getOpenPreRenderOpt() {
        return this.openPreRenderOpt;
    }

    public final ViewGroup getRootLayout() {
        return this.rootLayout;
    }

    public final BDXPageModel getUiModel() {
        return this.uiModel;
    }

    public void onInitUI() {
        initUI();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getContainerId() {
        return getReactId();
    }

    public final Uri getCurrentUri() {
        Uri uri = this.uri;
        if (uri == null) {
            return null;
        }
        return uri;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public Uri getSchema() {
        return getCurrentUri();
    }

    public final void transStatusBar() {
        removeRootPadding();
        C853500XTl.LIZJ(0, this);
    }

    private final IPreRenderService getPoolService() {
        return (IPreRenderService) this.poolService$delegate.getValue();
    }

    private final void sendBackPressEvent() {
        onEvent(new IEvent(this) { // from class: X.0pyn
            public final Object LIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "bulletOnBackPressAction";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZ;
            }

            {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("containerID", this.getContainerId());
                this.LIZ = jSONObject;
            }
        });
    }

    public final String getReactId() {
        String sessionId;
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView == null || (sessionId = bulletContainerView.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    public boolean hideLoading() {
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView == null) {
            return false;
        }
        bulletContainerView.dispatchHideLoading();
        return true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.activityWrapper.onStart(this);
    }

    public final void removeRootPadding() {
        ViewGroup viewGroup = this.rootLayout;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0pyo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup rootLayout = this.a.getRootLayout();
                    if (rootLayout != null) {
                        rootLayout.setPadding(0, 0, 0, 0);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        ImmersionBar immersionBar = this.immersionBar;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        this.immersionBar = null;
    }

    public boolean showLoading() {
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView == null) {
            return false;
        }
        bulletContainerView.dispatchShowLoading();
        return true;
    }

    private final void onPageDestroy() {
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJ(this.contextProviderFactory, this.annieXContainer);
        }
    }

    private final void onPageResume() {
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLJLI(this.contextProviderFactory, this.annieXContainer);
        }
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onStop$___twin___() {
        String sessionId;
        super.onStop();
        this.activityWrapper.onStop(this);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        bulletLogger.printCoreLog(sessionId, "page lifecycle:onStop", "XPage", LogLevel.I);
    }

    public final void doBackPress() {
        if (this.canBack) {
            super.onBackPressed();
        } else {
            sendBackPressEvent();
            onEvent(new IEvent() { // from class: X.0pyp
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "systemBack";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "button");
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBulletTag() {
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null) {
            return null;
        }
        return new StringParam(bulletContext.getSchemaModelUnion().LIZ, "bdx_tag", null).getValue();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onOpen() {
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(getBid(), RouterService.class);
        if (routerService != null) {
            routerService.tryCloseAffinity(this.bulletContext, getChannel(), getBundle(), this);
        }
    }

    public void reCreateKitView() {
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null && !bulletContainerView.hasKitView() && bulletContainerView.isLoadSuccess()) {
            bulletContainerView.reLoadUri();
        }
    }

    private final void initActivityContainer() {
        String string;
        Boolean boolValueOf = this.openPreRenderOpt;
        String string2 = null;
        if (boolValueOf == null) {
            Bundle bundle = this.bundle;
            if (bundle != null) {
                string = bundle.getString("prerender");
            } else {
                string = null;
            }
            boolValueOf = Boolean.valueOf(Intrinsics.areEqual(string, ProfileManager.VERSION));
        }
        this.openPreRenderOpt = boolValueOf;
        Bundle bundle2 = this.bundle;
        if (bundle2 != null) {
            string2 = bundle2.getString("reuse");
        }
        this.openReUseOpt = Intrinsics.areEqual(string2, ProfileManager.VERSION);
    }

    private final void setSecureInfo() {
        AbsBulletMonitorCallback monitorCallback;
        ArgusContainerDelegate argusContainerDelegate;
        AbsBulletMonitorCallback monitorCallback2;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (monitorCallback2 = bulletContext.getMonitorCallback()) != null) {
            monitorCallback2.LJJIIJ("on_container_created_start");
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (argusContainerDelegate = bulletContext2.getArgusContainerDelegate()) != null) {
            argusContainerDelegate.LIZIZ(this, C1524020peX.LIZ(this.bulletContext, ArgusContainerCreateType.Activity));
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (monitorCallback = bulletContext3.getMonitorCallback()) != null) {
            monitorCallback.LJJIIJ("on_container_created_end");
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.container.IFullScreenController
    public void exitFullScreen() {
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this);
        int i = this.originalRequestOrientation;
        if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != i) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        initStatusBar();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.csf);
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBundle() {
        String string;
        String value;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (value = new StringParam(bulletContext.getSchemaModelUnion().LIZ, "bundle", null).getValue()) == null) {
            Bundle bundle = this.bundle;
            if (bundle == null || (string = bundle.getString("__x_param_bundle")) == null) {
                return "";
            }
            return string;
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getChannel() {
        String string;
        String value;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (value = new StringParam(bulletContext.getSchemaModelUnion().LIZ, "channel", null).getValue()) == null) {
            Bundle bundle = this.bundle;
            if (bundle == null || (string = bundle.getString("__x_param_channel")) == null) {
                return "";
            }
            return string;
        }
        return value;
    }

    public final String getIdentifierUrl() {
        C1224980hsD uriIdentifier;
        String strLIZIZ;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (uriIdentifier = bulletContext.getUriIdentifier()) != null && (strLIZIZ = uriIdentifier.LIZIZ()) != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZIZ)) {
            return strLIZIZ;
        }
        return String.valueOf(getCurrentUri());
    }

    private final void fixEMUINavBar() {
        String strLIZ;
        String strLIZ2 = "";
        if (!(!TextUtils.isEmpty(C652602Zt.LIZ()))) {
            strLIZ = "";
        } else {
            strLIZ = C652602Zt.LIZ();
        }
        if (!strLIZ.contains("EmotionUI_3.0")) {
            if (!TextUtils.isEmpty(C652602Zt.LIZ())) {
                strLIZ2 = C652602Zt.LIZ();
            }
            if (!"EmotionUI 3".equals(strLIZ2) && !strLIZ2.contains("EmotionUI_3.1")) {
                return;
            }
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
        }
    }

    private final void initUI() {
        BulletWebContext webContext;
        BulletWebContext webContext2;
        BulletContext bulletContext = this.bulletContext;
        Uri uri = null;
        if (bulletContext != null && (webContext2 = bulletContext.getWebContext()) != null) {
            webContext2.LIZJ = this;
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (webContext = bulletContext2.getWebContext()) != null) {
            webContext.LIZLLL = this;
        }
        initActivityContainer();
        Uri uri2 = this.uri;
        if (uri2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uri");
        } else {
            uri = uri2;
        }
        boolean zInitOuterContainer = initOuterContainer(uri);
        this.isUseOuterContainer = zInitOuterContainer;
        if (!zInitOuterContainer) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d05bb);
            this.bulletContainerView = (BulletContainerView) _$_findCachedViewByID(R.id.but);
            this.rootLayout = (ViewGroup) _$_findCachedViewByID(R.id.root_layout);
        }
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.setMCurrentScene(Scenes.AbsActivity);
        }
        BulletContainerView bulletContainerView2 = this.bulletContainerView;
        if (bulletContainerView2 != null) {
            bulletContainerView2.onBulletViewCreate();
        }
    }

    private final void loadUri() {
        AbsBulletMonitorCallback monitorCallback;
        AbsBulletMonitorCallback monitorCallback2;
        if (this.bulletContainerView == null) {
            BulletLogger.INSTANCE.printLog("Load uri failed: bulletContainerView has not been initialized, finish bullet activity", LogLevel.E, "XPage");
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (monitorCallback2 = bulletContext.getMonitorCallback()) != null) {
                monitorCallback2.LJIIZILJ(AbsBulletMonitorCallback.ErrStage.Container, "activity view uninited", false);
            }
            finish();
            return;
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
            monitorCallback.LJIILLIIL(System.currentTimeMillis(), false);
        }
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            useCacheIfNeeds(bulletContainerView, new ALambdaS968S0100000_31(this, 7));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public void close() {
        String string;
        String string2;
        String sessionId;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        Uri currentUri = getCurrentUri();
        String sessionId2 = null;
        if (currentUri != null) {
            string = currentUri.toString();
        } else {
            string = null;
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close page url", string));
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId2 = bulletContext.getSessionId();
        }
        bulletLogger.printTridentLog("AbsBulletContainerActivity close", mapMapOf, LogLevel.I, "XPage", sessionId2, "", "");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Uri currentUri2 = getCurrentUri();
        String str = "";
        if (currentUri2 == null || (string2 = currentUri2.toString()) == null) {
            string2 = "";
        }
        Map<String, ? extends Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close page url", string2));
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (sessionId = bulletContext2.getSessionId()) != null) {
            str = sessionId;
        }
        loggerContext.pushStage("session_id", str);
        hybridLogger.i("XPage", "AbsBulletContainerActivity close", mapMapOf2, loggerContext);
        finish();
    }

    public IBulletViewProvider.IBulletTitleBarProvider offerTitleBarProvider() {
        IBulletViewProvider.IBulletTitleBarProvider iBulletTitleBarProvider;
        IBulletViewProvider.IBulletTitleBarProvider titleBarProvider;
        BulletContainerContext containerContext;
        IViewService iViewService;
        BulletContainerContext containerContext2;
        BulletContext bulletContext = this.bulletContext;
        IBulletViewProvider.IBulletTitleBarProvider titleBarProvider2 = null;
        if (bulletContext != null && (containerContext2 = bulletContext.getContainerContext()) != null) {
            iBulletTitleBarProvider = containerContext2.LJIIJJI;
        } else {
            iBulletTitleBarProvider = null;
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (containerContext = bulletContext2.getContainerContext()) != null && (iViewService = containerContext.LJIIL) != null) {
            titleBarProvider = iViewService.getTitleBarProvider("page");
        } else {
            titleBarProvider = null;
        }
        IViewService iViewService2 = (IViewService) ServiceCenter.Companion.instance().get(getBid(), IViewService.class);
        if (iViewService2 != null) {
            titleBarProvider2 = iViewService2.getTitleBarProvider("page");
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsBulletContainerActivity.offerTitleBarProvider, titleBarProviderInBulletContext=");
        sb.append(iBulletTitleBarProvider);
        sb.append(", titleBarProviderInContextViewProvider=");
        sb.append(titleBarProvider);
        sb.append(", titleBarProviderInBidViewProvider=");
        sb.append(titleBarProvider2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPage");
        if (iBulletTitleBarProvider == null) {
            if (titleBarProvider == null) {
                return titleBarProvider2;
            }
            return titleBarProvider;
        }
        return iBulletTitleBarProvider;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        String sessionId;
        super.onPause();
        this.isPause.set(true);
        this.activityWrapper.onPause(this);
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.onClose();
        }
        String sessionId2 = null;
        if (IConditionCallKt.enableThirdPartyWebLogic(this.bulletContext)) {
            MonitorCenter monitorCenter = MonitorCenter.LIZJ;
            MonitorCenter monitorCenter2 = MonitorCenter.LIZJ;
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            } else {
                sessionId = null;
            }
            monitorCenter2.getClass();
            if (sessionId != null) {
                Task.callInBackground(new ACallableS3S1100100_31(monitorCenter2, sessionId, System.currentTimeMillis(), 0));
            }
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            sessionId2 = bulletContext2.getSessionId();
        }
        bulletLogger.printCoreLog(sessionId2, "page lifecycle:onPause", "XPage", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.container.api.ILongClickListenerProvider
    public View.OnLongClickListener provideLongClickListener() {
        ISchemaModel kitModel;
        BDXWebKitModel bDXWebKitModel;
        String bid;
        String queryParameterSafely;
        boolean zBooleanValue;
        BooleanParam disableSaveImage;
        Boolean value;
        BulletContext bulletContext;
        C1224980hsD uriIdentifier;
        Uri uri;
        SchemaModelUnion schemaModelUnion;
        BulletContext bulletContext2 = this.bulletContext;
        String sessionId = null;
        if (bulletContext2 != null && (schemaModelUnion = bulletContext2.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (kitModel instanceof BDXWebKitModel) {
            bDXWebKitModel = (BDXWebKitModel) kitModel;
        } else {
            bDXWebKitModel = null;
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 == null || (bid = bulletContext3.getBid()) == null) {
            bid = "default_bid";
        }
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null && (bulletContext = bulletContainerView.getBulletContext()) != null && (uriIdentifier = bulletContext.getUriIdentifier()) != null && (uri = uriIdentifier.LIZ) != null) {
            queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from");
        } else {
            queryParameterSafely = null;
        }
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(bid, C1536570pym.class);
        if (c1536570pym == null) {
            return null;
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null) {
            sessionId = bulletContext4.getSessionId();
        }
        if (bDXWebKitModel != null && (disableSaveImage = bDXWebKitModel.getDisableSaveImage()) != null && (value = disableSaveImage.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return c1536570pym.LJJLIL(this, new C0WR6(sessionId, zBooleanValue, queryParameterSafely));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View viewRealView;
        BDXContainerModel bDXContainerModel;
        BooleanParam booleanParamLIZLLL;
        SchemaModelUnion schemaModelUnion;
        IKitViewService kitView;
        AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = AnnieXBlankDetectorManager.LIZ;
        BulletContainerView bulletContainerView = this.bulletContainerView;
        ISchemaData iSchemaData = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
            iSchemaData = schemaModelUnion.LIZ;
        }
        AnnieXBlankDetectorManager.LIZJ(viewRealView, iSchemaData);
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null && abstractC1510410pIa.LJJLIIIJLLLLLLLZ(this.contextProviderFactory, this.annieXContainer)) {
            abstractC1510410pIa.LJJLIIJ(this.contextProviderFactory, this.annieXContainer);
            return;
        }
        BulletContainerView bulletContainerView2 = this.bulletContainerView;
        if (bulletContainerView2 != null && (bDXContainerModel = this.containerModel) != null && (booleanParamLIZLLL = bDXContainerModel.LIZLLL()) != null && Intrinsics.areEqual(booleanParamLIZLLL.getValue(), Boolean.TRUE) && bulletContainerView2.isLoadSuccess()) {
            sendBackPressEvent();
        } else if (IConditionCallKt.enableThirdPartyWebUi(this.bulletContext)) {
            doBackPress();
        } else if (!this.activityWrapper.shouldInterceptBackPressedEvent(this)) {
            doBackPress();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Uri originUrl;
        String sessionId;
        IKitViewService kitView;
        KitType kitType;
        ISchemaData schemaData;
        String queryParameter;
        ISchemaData schemaData2;
        String sessionId2;
        super.onResume();
        this.isPause.set(false);
        this.activityWrapper.onResume(this);
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.onOpen();
        }
        reCreateKitView();
        fixEMUINavBar();
        Uri originUrl2 = null;
        if (IConditionCallKt.enableThirdPartyWebLogic(this.bulletContext)) {
            MonitorCenter monitorCenter = MonitorCenter.LIZJ;
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId2 = bulletContext.getSessionId();
            } else {
                sessionId2 = null;
            }
            monitorCenter.getClass();
            if (sessionId2 != null) {
                Task.callInBackground(new ACallableS3S1100100_31(monitorCenter, sessionId2, System.currentTimeMillis(), 1));
            }
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (schemaData2 = bulletContext2.getSchemaData()) != null) {
            originUrl = schemaData2.getOriginUrl();
        } else {
            originUrl = null;
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", String.valueOf(originUrl)));
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext3 = this.bulletContext;
        String str = "";
        if (bulletContext3 == null || (sessionId = bulletContext3.getSessionId()) == null) {
            sessionId = "";
        }
        loggerContext.pushStage("session_id", sessionId);
        Uri currentUri = getCurrentUri();
        if (currentUri != null && (queryParameter = currentUri.getQueryParameter("__bullet_trident_call_id")) != null) {
            str = queryParameter;
        }
        loggerContext.pushStage("callId", str);
        hybridLogger.i("XPage", "page lifecycle onResume", mapMapOf, loggerContext);
        onPageResume();
        if (!this.isFirstShow) {
            this.isFirstShow = true;
            BulletContext bulletContext4 = this.bulletContext;
            if (bulletContext4 != null && (schemaData = bulletContext4.getSchemaData()) != null) {
                originUrl2 = schemaData.getOriginUrl();
            }
            String strValueOf = String.valueOf(originUrl2);
            BulletContainerView bulletContainerView2 = this.bulletContainerView;
            if (bulletContainerView2 != null && (kitView = bulletContainerView2.getKitView()) != null && (kitType = kitView.getKitType()) != null) {
                AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
                AnnieXJSWorkerManager.LJII(kitType, strValueOf, getBid());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initStatusBar() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity.initStatusBar():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String sessionId;
        Uri originUrl;
        String sessionId2;
        ISchemaData schemaData;
        String queryParameter;
        ISchemaData schemaData2;
        PoolResult poolResultReUse;
        IPreRenderService poolService;
        String sessionId3;
        super.onDestroy();
        onPageDestroy();
        StackManager companion = StackManager.Companion.getInstance();
        BulletContext bulletContext = this.bulletContext;
        Uri originUrl2 = null;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        companion.remove(this, sessionId);
        ImmersionBar immersionBar = this.immersionBar;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        if (IConditionCallKt.enableThirdPartyWebLogic(this.bulletContext)) {
            MonitorCenter monitorCenter = MonitorCenter.LIZJ;
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (sessionId3 = bulletContext2.getSessionId()) != null) {
                C1534550pvW c1534550pvWRemove = monitorCenter.LIZIZ.remove(sessionId3);
                if (c1534550pvWRemove != null) {
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_container"), TuplesKt.to("container_event", "container_event_destroy"));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Long> entry : c1534550pvWRemove.LIZJ.entrySet()) {
                        linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue().longValue()));
                    }
                    c1534550pvWRemove.LIZIZ.onEvent(c1534550pvWRemove.LIZ, mapMapOf, linkedHashMap);
                }
            } else {
                monitorCenter.getClass();
            }
            C1529320pn5 c1529320pn5 = this.annieXContainer;
            c1529320pn5.a = null;
            c1529320pn5.b = null;
            c1529320pn5.c = null;
        }
        C1536620pyr c1536620pyr = this.softKeyboardHelper;
        c1536620pyr.getClass();
        ViewTreeObserverOnGlobalLayoutListenerC1536630pys viewTreeObserverOnGlobalLayoutListenerC1536630pys = c1536620pyr.LIZJ;
        if (viewTreeObserverOnGlobalLayoutListenerC1536630pys != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1536630pys);
        }
        this.activityWrapper.onDestroy(this);
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            if (this.openReUseOpt && (poolService = getPoolService()) != null) {
                Uri uri = this.uri;
                if (uri == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uri");
                    uri = null;
                }
                poolResultReUse = poolService.reUse(uri, bulletContainerView);
            } else {
                poolResultReUse = null;
            }
            if (poolResultReUse != PoolResult.SUCCESS) {
                bulletContainerView.release();
            }
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (schemaData2 = bulletContext3.getSchemaData()) != null) {
            originUrl = schemaData2.getOriginUrl();
        } else {
            originUrl = null;
        }
        Map<String, ? extends Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", String.valueOf(originUrl)));
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext4 = this.bulletContext;
        String str = "";
        if (bulletContext4 == null || (sessionId2 = bulletContext4.getSessionId()) == null) {
            sessionId2 = "";
        }
        loggerContext.pushStage("session_id", sessionId2);
        Uri currentUri = getCurrentUri();
        if (currentUri != null && (queryParameter = currentUri.getQueryParameter("__bullet_trident_call_id")) != null) {
            str = queryParameter;
        }
        loggerContext.pushStage("callId", str);
        hybridLogger.i("XPage", "page lifecycle onDestroy", mapMapOf2, loggerContext);
        BulletContext bulletContext5 = this.bulletContext;
        if (bulletContext5 != null && (schemaData = bulletContext5.getSchemaData()) != null) {
            originUrl2 = schemaData.getOriginUrl();
        }
        String strValueOf = String.valueOf(originUrl2);
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        AnnieXJSWorkerManager.LJI(strValueOf);
        this.isFirstShow = false;
    }

    public final void setBulletContainerView(BulletContainerView bulletContainerView) {
        this.bulletContainerView = bulletContainerView;
    }

    public final void setBulletContext(BulletContext bulletContext) {
        this.bulletContext = bulletContext;
    }

    public final void setCanBack(boolean z) {
        this.canBack = z;
    }

    public final void setContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        this.contextProviderFactory = contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    public final void setOpenPreRenderOpt(Boolean bool) {
        this.openPreRenderOpt = bool;
    }

    public final void setRootLayout(ViewGroup viewGroup) {
        this.rootLayout = viewGroup;
    }

    public final void setUiModel(BDXPageModel bDXPageModel) {
        this.uiModel = bDXPageModel;
    }

    public final void onEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(event);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        this.activityWrapper.onRestoreInstanceState(this, savedInstanceState);
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AbsBulletContainerActivity absBulletContainerActivity) {
        absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(absBulletContainerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.abs32", "com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void onPageCreate(Bundle bundle) {
        AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get(getBid(), AbstractC1510410pIa.class);
        if (abstractC1510410pIa != null) {
            abstractC1510410pIa.LJJLIL(this.contextProviderFactory, this.annieXContainer, bundle);
        }
    }

    public final void useDarkStatusBarFont(boolean z) {
        C1535530px6 c1535530px6;
        BDXPageModel bDXPageModel = this.uiModel;
        if (bDXPageModel != null) {
            if (z) {
                c1535530px6 = new C1535530px6(StatusFontMode.DARK);
            } else {
                c1535530px6 = new C1535530px6(StatusFontMode.LIGHT);
            }
            bDXPageModel.setStatusFontMode(c1535530px6);
        }
        initStatusBar();
    }

    public View _$_findCachedViewByID(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewFindViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.activityWrapper.onSaveInstanceState(this, outState);
        String bid = getBid();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState: getBid()=");
        sb.append(bid);
        hybridLogger.i("XPage", StringBuilderCache.release(sb), null, null);
        outState.putString("bullet_bid_AbsBulletContainerActivity", bid);
    }

    public void reload(ContextProviderFactory contextProviderFactory) {
        AbsBulletMonitorCallback monitorCallback;
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView == null) {
            BulletLogger.INSTANCE.printLog("Reload uri failed: bulletContainerView has not been initialized, finish bullet activity", LogLevel.E, "XPage");
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
                monitorCallback.LJIIZILJ(AbsBulletMonitorCallback.ErrStage.Container, "activity view uninited", false);
            }
            finish();
            return;
        }
        bulletContainerView.reload(contextProviderFactory, this);
    }

    @Override // com.bytedance.ies.bullet.ui.common.container.IFullScreenController
    public void enterFullScreen(View view) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        this.originalRequestOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 11);
        C853500XTl.LIZ(this);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.csf);
        View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            FrameLayout frameLayout2 = new FrameLayout(this);
            android_view_ViewGroup_fork_by_sceneContext_setId(frameLayout2, R.id.csf);
            viewGroup.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
            view2 = frameLayout2;
        }
        view2.setVisibility(0);
        try {
            ViewParent parent = view.getParent();
            if ((parent instanceof FrameLayout) && (frameLayout = (FrameLayout) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            }
            ((ViewGroup) view2).addView(view, new ViewGroup.LayoutParams(-1, -1));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.abs32", "enfuscr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        INVOKESPECIAL_com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, newConfig);
        C1536620pyr c1536620pyr = this.softKeyboardHelper;
        c1536620pyr.getClass();
        if (c1536620pyr.LIZ != 0) {
            if ((AnnieXRuntime.LIZIZ().LJFF() || AnnieXRuntime.LIZIZ().LJ()) && IConditionCallKt.enablePadUpdateFrameBottomFix()) {
                Application application = BulletEnv.Companion.getInstance().getApplication();
                if (application != null && (applicationContext = application.getApplicationContext()) != null) {
                    c1536620pyr.LIZ = UIUtils.LIZIZ(newConfig.screenHeightDp, applicationContext);
                }
            } else {
                c1536620pyr.LIZ = ResUtil.INSTANCE.getScreenHeight();
            }
        }
        this.activityWrapper.onConfigurationChanged(this, newConfig);
    }

    @Override // com.bytedance.ies.bullet.core.container.IActionModeProvider
    public List<C964960b6p> provideSelectMenuItemList(Menu menu) {
        ISchemaModel kitModel;
        BDXWebKitModel bDXWebKitModel;
        String bid;
        String queryParameterSafely;
        boolean zBooleanValue;
        BooleanParam enableWebviewSelectSearch;
        Boolean value;
        BulletContext bulletContext;
        C1224980hsD uriIdentifier;
        Uri uri;
        SchemaModelUnion schemaModelUnion;
        Intrinsics.checkNotNullParameter(menu, "menu");
        BulletContext bulletContext2 = this.bulletContext;
        String sessionId = null;
        if (bulletContext2 != null && (schemaModelUnion = bulletContext2.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (kitModel instanceof BDXWebKitModel) {
            bDXWebKitModel = (BDXWebKitModel) kitModel;
        } else {
            bDXWebKitModel = null;
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 == null || (bid = bulletContext3.getBid()) == null) {
            bid = "default_bid";
        }
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null && (bulletContext = bulletContainerView.getBulletContext()) != null && (uriIdentifier = bulletContext.getUriIdentifier()) != null && (uri = uriIdentifier.LIZ) != null) {
            queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from");
        } else {
            queryParameterSafely = null;
        }
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(bid, C1536570pym.class);
        if (c1536570pym == null) {
            return null;
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null) {
            sessionId = bulletContext4.getSessionId();
        }
        if (bDXWebKitModel != null && (enableWebviewSelectSearch = bDXWebKitModel.getEnableWebviewSelectSearch()) != null && (value = enableWebviewSelectSearch.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return c1536570pym.LJJLJ(this, menu, new C1430480nDf(sessionId, zBooleanValue, queryParameterSafely));
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onWindowFocusChanged$___twin___(boolean z) {
        BDXContainerModel bDXContainerModel;
        boolean zBooleanValue;
        String value;
        StringParam nativeTriggerShowHideEvent;
        super.onWindowFocusChanged(z);
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null) {
            return;
        }
        Intrinsics.checkNotNull(bulletContext);
        ISchemaModel iSchemaModel = bulletContext.getSchemaModelUnion().LIZIZ;
        BDXPageModel bDXPageModel = null;
        if (iSchemaModel instanceof BDXContainerModel) {
            bDXContainerModel = (BDXContainerModel) iSchemaModel;
        } else {
            bDXContainerModel = null;
        }
        if (bDXContainerModel != null) {
            BooleanParam booleanParam = bDXContainerModel.LJIIJ;
            if (booleanParam != null) {
                Boolean value2 = booleanParam.getValue();
                if (value2 != null) {
                    zBooleanValue = value2.booleanValue();
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("enableTriggerShowhide");
            }
            zBooleanValue = true;
        } else {
            zBooleanValue = true;
        }
        BulletContext bulletContext2 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext2);
        ISchemaModel iSchemaModel2 = bulletContext2.getSchemaModelUnion().LIZJ;
        if (iSchemaModel2 instanceof BDXPageModel) {
            bDXPageModel = (BDXPageModel) iSchemaModel2;
        }
        if (bDXPageModel == null || (nativeTriggerShowHideEvent = bDXPageModel.getNativeTriggerShowHideEvent()) == null || (value = nativeTriggerShowHideEvent.getValue()) == null) {
            value = "none";
        }
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext3 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext3);
        loggerContext.pushStage("session_id", bulletContext3.getSessionId());
        if (!zBooleanValue && Intrinsics.areEqual(value, "none")) {
            HybridLogger.INSTANCE.i("XPage", "onWindowFocusChanged: ignore", MapsKt__MapsKt.mapOf(TuplesKt.to("enableTriggerShowHide", Boolean.valueOf(zBooleanValue)), TuplesKt.to("nativeTriggerShowHideEvent", value)), loggerContext);
            return;
        }
        this.activityWrapper.onWindowFocusChanged(this, z);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged hasFocus == ");
        sb.append(z);
        sb.append(", openedPopup == ");
        sb.append(this.openedPopup);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPage");
        if (z) {
            if (this.openedPopup) {
                this.openedPopup = false;
                BulletContainerView bulletContainerView = this.bulletContainerView;
                if (bulletContainerView != null) {
                    bulletContainerView.onEnterForeground();
                }
                HybridLogger.INSTANCE.i("XPage", "onEnterForeground by close popup", null, loggerContext);
                return;
            }
            return;
        }
        if (zBooleanValue && getSupportFragmentManager().getFragments().size() > 0) {
            for (Fragment fragment : getSupportFragmentManager().getFragments()) {
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fragments isVisible == ");
                sb2.append(fragment.isVisible());
                sb2.append(", fragments tag == ");
                sb2.append(fragment.getTag());
                bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPage");
                if (fragment.isAdded() && !fragment.isHidden() && (Intrinsics.areEqual(fragment.getTag(), "BulletPopUp") || Intrinsics.areEqual(fragment.getTag(), "Annie Dialog"))) {
                    HybridLogger.INSTANCE.i("XPage", "onEnterBackground by open popup", null, loggerContext);
                    this.openedPopup = true;
                    BulletContainerView bulletContainerView2 = this.bulletContainerView;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.onEnterBackground();
                        return;
                    }
                    return;
                }
            }
        }
        if (!Intrinsics.areEqual(value, "none")) {
            if (this.isPause.get() && Intrinsics.areEqual(value, "ignore_enter_background")) {
                return;
            }
            HybridLogger.INSTANCE.i("XPage", "onEnterBackground by native dialog", null, loggerContext);
            this.openedPopup = true;
            BulletContainerView bulletContainerView3 = this.bulletContainerView;
            if (bulletContainerView3 != null) {
                bulletContainerView3.onEnterBackground();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v68, types: [X.0pys] */
    private final void initUIByParams(IKitViewService iKitViewService) {
        boolean zAreEqual;
        BooleanParam hideNavBar;
        C1534970pwC c1534970pwCLJJLIL;
        View viewLIZ;
        KitType kitType;
        final ViewGroup viewGroup;
        BooleanParam booleanParamIsAdjustPan;
        BDXPageModel bDXPageModel = this.uiModel;
        if (bDXPageModel != null && (booleanParamIsAdjustPan = bDXPageModel.isAdjustPan()) != null) {
            zAreEqual = Intrinsics.areEqual(booleanParamIsAdjustPan.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Uri uri = null;
        VectorDrawableCompat vectorDrawableCompat = null;
        if (zAreEqual) {
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.WEB && (viewGroup = this.rootLayout) != null) {
                final C1536620pyr c1536620pyr = this.softKeyboardHelper;
                c1536620pyr.getClass();
                final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "hostActivity.window.decorView");
                final Rect rect = new Rect();
                if (c1536620pyr.LIZJ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), c1536620pyr.LIZJ);
                }
                c1536620pyr.LIZJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0pys
                    public final /* synthetic */ int d = 1;

                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                        C1536620pyr c1536620pyr2 = c1536620pyr;
                        if (c1536620pyr2.LIZ == 0) {
                            c1536620pyr2.LIZ = rect.bottom;
                        }
                        if (this.d == 1) {
                            int iAbs = Math.abs(c1536620pyr2.LIZ - rect.bottom);
                            ResUtil resUtil = ResUtil.INSTANCE;
                            c1536620pyr.getClass();
                            resUtil.getClass();
                            int iCoerceAtLeast = 0;
                            if (iAbs > ResUtil.LIZ(100)) {
                                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c1536620pyr.LIZ - rect.bottom, 0);
                            }
                            if (c1536620pyr.LIZIZ != iCoerceAtLeast) {
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("visibleFrameRect.bottom: ");
                                sb.append(rect.bottom);
                                sb.append(" lastVisibleFrameBottom: ");
                                sb.append(c1536620pyr.LIZ);
                                sb.append("; margin: ");
                                sb.append(iCoerceAtLeast);
                                sb.append("; lastMargin: ");
                                sb.append(c1536620pyr.LIZIZ);
                                hybridLogger.i("SoftKeyboardHelper", StringBuilderCache.release(sb), null, null);
                                c1536620pyr.LIZIZ = iCoerceAtLeast;
                                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.bottomMargin = iCoerceAtLeast;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
                            }
                        }
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), c1536620pyr.LIZJ);
            }
        }
        if (IConditionCallKt.enableThirdPartyWebUi(this.bulletContext)) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id._2au_res_0x7f0ab82b);
            C1525980phh c1525980phh = (C1525980phh) ServiceCenter.Companion.instance().get(getBid(), C1525980phh.class);
            if (c1525980phh != null) {
                c1534970pwCLJJLIL = c1525980phh.LJJLIL(this.contextProviderFactory, this.annieXContainer);
            } else {
                c1534970pwCLJJLIL = null;
            }
            ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
            if (contextProviderFactory != null) {
                contextProviderFactory.registerHolder(C840940Ws5.class, new C840940Ws5(this, null, 0));
            }
            ContextProviderFactory contextProviderFactory2 = this.contextProviderFactory;
            if (contextProviderFactory2 != null) {
                contextProviderFactory2.registerHolder(C1534970pwC.class, c1534970pwCLJJLIL);
            }
            if (c1534970pwCLJJLIL != null && (viewLIZ = c1534970pwCLJJLIL.LIZ(this.annieXContainer, this)) != null && viewGroup2 != null) {
                viewGroup2.addView(viewLIZ, -1, -2);
            }
            initStatusBar();
            return;
        }
        View viewFindViewById = findViewById(R.id._2au_res_0x7f0ab82b);
        if (!this.isUseOuterContainer && viewFindViewById != null) {
            BDXPageModel bDXPageModel2 = this.uiModel;
            if (bDXPageModel2 != null && (hideNavBar = bDXPageModel2.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
                _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b).setVisibility(8);
            } else {
                if (this.titleBar == null) {
                    IBulletViewProvider.IBulletTitleBarProvider iBulletTitleBarProviderOfferTitleBarProvider = offerTitleBarProvider();
                    this.titleBarProvider = iBulletTitleBarProviderOfferTitleBarProvider;
                    if (iBulletTitleBarProviderOfferTitleBarProvider == null) {
                        C1068203zp c1068203zp = new C1068203zp(this);
                        BDXPageModel bDXPageModel3 = this.uiModel;
                        if (bDXPageModel3 != null) {
                            Integer value = bDXPageModel3.getNavBarColor().getValue();
                            if (value != null) {
                                c1068203zp.LIZ(R.id._0rg_res_0x7f0aae24).setBackgroundColor(value.intValue());
                            }
                            TextView textView = (TextView) c1068203zp.LIZ(R.id.tv_title);
                            String value2 = bDXPageModel3.getTitle().getValue();
                            if (value2 == null) {
                                value2 = "";
                            }
                            textView.setText(value2);
                            Integer value3 = bDXPageModel3.getTitleColor().getValue();
                            if (value3 != null) {
                                int iIntValue = value3.intValue();
                                ((TextView) c1068203zp.LIZ(R.id.tv_title)).setTextColor(iIntValue);
                                c1068203zp.LIZ(R.id.iv_back).setContentDescription("返回");
                                ViewCompat.setAccessibilityDelegate(c1068203zp.LIZ(R.id.iv_back), new AccessibilityDelegateCompat() { // from class: X.0Lx2
                                    @Override // androidx.core.view.AccessibilityDelegateCompat
                                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                                        Intrinsics.checkNotNullParameter(host, "host");
                                        Intrinsics.checkNotNullParameter(info, "info");
                                        super.onInitializeAccessibilityNodeInfo(host, info);
                                        info.setClassName(Button.class.getName());
                                    }
                                });
                                c1068203zp.LIZ(R.id.iv_back).getAccessibilityNodeProvider();
                                AutoRTLImageView autoRTLImageView = (AutoRTLImageView) c1068203zp.LIZ(R.id.iv_back);
                                VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(c1068203zp.getContext().getResources(), R.drawable.__res_0x7f08315d, c1068203zp.getContext().getTheme());
                                if (vectorDrawableCompatCreate != null) {
                                    vectorDrawableCompatCreate.setTint(iIntValue);
                                    vectorDrawableCompat = vectorDrawableCompatCreate;
                                }
                                autoRTLImageView.setImageDrawable(vectorDrawableCompat);
                            }
                            if (Intrinsics.areEqual(bDXPageModel3.getShowCloseall().getValue(), Boolean.TRUE)) {
                                ((ImageView) c1068203zp.LIZ(R.id.mq__res_0x7f0a55e3)).setVisibility(0);
                            }
                        }
                        c1068203zp.setTitleIfMissing(provideTitleBarText());
                        c1068203zp.setBackListener(new ACListenerS40S0100000_2(this, 1079));
                        c1068203zp.setCloseAllListener(new ACListenerS40S0100000_2(this, 1080));
                        this.titleBar = c1068203zp;
                        ((ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b)).addView(this.titleBar, -1, -2);
                    } else {
                        ViewGroup viewGroup3 = (ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b);
                        Uri uri2 = this.uri;
                        if (uri2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("uri");
                        } else {
                            uri = uri2;
                        }
                        viewGroup3.addView(iBulletTitleBarProviderOfferTitleBarProvider.initWithParams(this, uri, this.uiModel), -1, -2);
                        iBulletTitleBarProviderOfferTitleBarProvider.setDefaultTitle(provideTitleBarText());
                        iBulletTitleBarProviderOfferTitleBarProvider.setBackListener(new ACListenerS40S0100000_2(this, 1081));
                        iBulletTitleBarProviderOfferTitleBarProvider.setCloseAllListener(new ACListenerS40S0100000_2(this, 1082));
                        ContextProviderFactory contextProviderFactory3 = this.contextProviderFactory;
                        if (contextProviderFactory3 != null) {
                            contextProviderFactory3.registerHolder(IBulletViewProvider.IBulletTitleBarProvider.class, this.titleBarProvider);
                        }
                    }
                } else if (((ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b)).getChildCount() == 0) {
                    ((ViewGroup) _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b)).addView(this.titleBar, -1, -2);
                }
                _$_findCachedViewByID(R.id._2au_res_0x7f0ab82b).setVisibility(0);
            }
        }
        initStatusBar();
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onCreate$___twin___(Bundle bundle) throws JSONException {
        Bundle extras;
        SchemaConfig schemaConfig;
        String bid;
        Uri originUrl;
        String sessionId;
        String sessionId2;
        String queryParameter;
        ISchemaData schemaData;
        AbsBulletMonitorCallback monitorCallback;
        Uri data;
        long jCurrentTimeMillis = System.currentTimeMillis();
        supportRequestWindowFeature(10);
        super.onCreate(bundle);
        Companion.getClass();
        if (!initializeDefaultBid) {
            initializeDefaultBid = true;
            try {
                BulletSdk.INSTANCE.ensureDefaultBidReady(this);
                BulletLogger.INSTANCE.printLog("AbsBulletContainerActivity call BulletSdk.ensureDefaultBidReady success", LogLevel.I, "XView");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.abs56", "trinbulifnee", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AbsBulletContainerActivity call BulletSdk.ensureDefaultBidReady failed, message = ");
                sb.append(th.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XView");
            }
        }
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        if (resourceLoader.getApplication() != null && resourceLoader.containsBid("default_bid", "default_bid")) {
            Intent intent = getIntent();
            if (intent != null && (data = intent.getData()) != null) {
                this.uri = data;
            }
            if (this.uri == null) {
                Regex regex = C1546710qF8.LIZ;
                C1546710qF8.LIZLLL(AbsBulletMonitorCallback.ErrStage.Container, "activity invalid uri", getBid());
                finish();
                return;
            }
            String bid2 = getBid();
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("correctBid=");
            sb2.append(bid2);
            hybridLogger.i("XPage", StringBuilderCache.release(sb2), null, null);
            boolean z = false;
            if (bundle != null) {
                String string = bundle.getString("bullet_bid_AbsBulletContainerActivity");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("savedBid=");
                sb3.append(string);
                hybridLogger.i("XPage", StringBuilderCache.release(sb3), null, null);
                if (string != null && string.length() != 0 && !Intrinsics.areEqual(bid2, string)) {
                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AbsBulletContainerActivity.onCreate:correctBid=");
                    sb4.append(string);
                    bulletLogger2.printLog(StringBuilderCache.release(sb4), LogLevel.I, "XPage");
                    bid2 = string;
                }
            }
            Intent intent2 = getIntent();
            if (intent2 != null) {
                extras = intent2.getExtras();
            } else {
                extras = null;
            }
            this.bundle = extras;
            if (IConditionCallKt.enableWebStandard()) {
                schemaConfig = new SchemaConfig();
                Bundle bundle2 = this.bundle;
                if (bundle2 != null) {
                    schemaConfig.addInterceptor(new BundleInterceptor(bundle2));
                }
                schemaConfig.addInterceptor(new C1532390ps2(bid2));
            } else {
                schemaConfig = null;
            }
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            Uri uri = this.uri;
            if (uri == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uri");
                uri = null;
            }
            BulletContext orCreateContext = companion.getOrCreateContext(bid2, uri, this.bundle, false, schemaConfig);
            if (bundle != null) {
                if (Intrinsics.areEqual(orCreateContext.getBid(), "default_bid") && !Intrinsics.areEqual(bid2, orCreateContext.getBid())) {
                    orCreateContext.setBid(bid2);
                }
                z = true;
            }
            orCreateContext.setRebuild(Boolean.valueOf(z));
            this.bulletContext = orCreateContext;
            setSecureInfo();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("bulletContext.bid=");
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                bid = bulletContext.getBid();
            } else {
                bid = null;
            }
            sb5.append(bid);
            hybridLogger.i("XPage", StringBuilderCache.release(sb5), null, null);
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                monitorCallback.LJIIIZ(Long.valueOf(jCurrentTimeMillis));
            }
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null && (schemaData = bulletContext3.getSchemaData()) != null) {
                originUrl = schemaData.getOriginUrl();
            } else {
                originUrl = null;
            }
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", String.valueOf(originUrl)));
            LoggerContext loggerContext = new LoggerContext();
            BulletContext bulletContext4 = this.bulletContext;
            String str = "";
            if (bulletContext4 == null || (sessionId = bulletContext4.getSessionId()) == null) {
                sessionId = "";
            }
            loggerContext.pushStage("session_id", sessionId);
            Uri currentUri = getCurrentUri();
            if (currentUri != null && (queryParameter = currentUri.getQueryParameter("__bullet_trident_call_id")) != null) {
                str = queryParameter;
            }
            loggerContext.pushStage("callId", str);
            hybridLogger.i("XPage", "page lifecycle onCreate", mapMapOf, loggerContext);
            onInitUI();
            loadUri();
            this.activityWrapper.onCreate(this, bundle);
            StackManager companion2 = StackManager.Companion.getInstance();
            BulletContext bulletContext5 = this.bulletContext;
            if (bulletContext5 != null) {
                sessionId2 = bulletContext5.getSessionId();
            } else {
                sessionId2 = null;
            }
            companion2.add(this, sessionId2);
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application application = (Application) applicationContext;
            Uri uri2 = this.uri;
            if (uri2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uri");
                uri2 = null;
            }
            String string2 = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "this.uri.toString()");
            annieXJSWorkerManager.LJFF(application, string2);
            onPageCreate(bundle);
            return;
        }
        finish();
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(AbsBulletContainerActivity absBulletContainerActivity, boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(absBulletContainerActivity, z);
    }

    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        BulletLogger.INSTANCE.printLog("activity onLoadKitInstanceSuccess", LogLevel.I, "XPage");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.isPause.get() && (bulletContainerView = this.bulletContainerView) != null) {
            bulletContainerView.onEnterBackground();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(AbsActivity absActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(absActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.abs32", "INVOKESPECIAL_com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AbsBulletContainerActivity absBulletContainerActivity, Bundle bundle) throws JSONException {
        String name = absBulletContainerActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(absBulletContainerActivity.getSupportFragmentManager());
        }
        absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onCreate$___twin___(bundle);
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(AbsBulletContainerActivity absBulletContainerActivity, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onWindowFocusChanged$___twin___(z);
            return;
        }
        if (absBulletContainerActivity instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust(absBulletContainerActivity, z);
            }
            MLCommonService.instance().onWindowFocusChanged(absBulletContainerActivity, z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged(absBulletContainerActivity, z);
        }
        absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onWindowFocusChanged$___twin___(z);
    }

    private final void useCacheIfNeeds(BulletContainerView bulletContainerView, Function2<? super BulletContainerView, ? super CacheType, Unit> function2) {
        boolean zBooleanValue;
        IPreRenderService poolService = getPoolService();
        Uri uri = null;
        if (poolService != null) {
            Uri uri2 = this.uri;
            if (uri2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uri");
            } else {
                uri = uri2;
            }
            Boolean bool = this.openPreRenderOpt;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            CacheItem cacheItemFetch = poolService.fetch(uri, zBooleanValue, this.openReUseOpt, bulletContainerView);
            if (cacheItemFetch != null) {
                View view = cacheItemFetch.getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
                function2.invoke(view, cacheItemFetch.getCacheType());
                return;
            }
        }
        function2.invoke(bulletContainerView, CacheType.NONE);
    }

    public void onLoadFail(Uri uri, Throwable e) {
        IBulletLifeCycle poolBulletLifeCycle;
        String sessionId;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        if (IConditionCallKt.enableThirdPartyWebLogic(this.bulletContext)) {
            MonitorCenter monitorCenter = MonitorCenter.LIZJ;
            MonitorCenter monitorCenter2 = MonitorCenter.LIZJ;
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            } else {
                sessionId = null;
            }
            String string = e.toString();
            monitorCenter2.getClass();
            if (sessionId != null) {
                Task.callInBackground(new ACallableS8S2100000_31(monitorCenter2, sessionId, string, 0));
            }
        }
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null && (poolBulletLifeCycle = bulletContainerView.getPoolBulletLifeCycle()) != null) {
            poolBulletLifeCycle.onLoadFail(uri, e);
        }
        BulletContainerView bulletContainerView2 = this.bulletContainerView;
        if (bulletContainerView2 != null) {
            bulletContainerView2.removePoolBulletLifeCycle();
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message:activity onLoadFail|e: ");
        sb.append(e.getMessage());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPage");
    }

    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        BooleanParam showKeyboard;
        InputMethodManager inputMethodManager;
        IBulletLifeCycle poolBulletLifeCycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null && (poolBulletLifeCycle = bulletContainerView.getPoolBulletLifeCycle()) != null) {
            poolBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
        }
        BulletContainerView bulletContainerView2 = this.bulletContainerView;
        if (bulletContainerView2 != null) {
            bulletContainerView2.removePoolBulletLifeCycle();
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        bulletLogger.printLog("message:activity onLoadUriSuccess", LogLevel.I, "XPage");
        BDXPageModel bDXPageModel = this.uiModel;
        if (bDXPageModel != null && (showKeyboard = bDXPageModel.getShowKeyboard()) != null && Intrinsics.areEqual(showKeyboard.getValue(), Boolean.TRUE) && !this.hasShowKeyBoardAuto) {
            BulletContainerView bulletContainerView3 = this.bulletContainerView;
            if (bulletContainerView3 == null) {
                bulletLogger.printLog("message:show soft key board failed! bullet container view hasn't been initialized!", LogLevel.I, "XPage");
                return;
            }
            this.hasShowKeyBoardAuto = true;
            this.softKeyboardHelper.getClass();
            bulletContainerView3.requestFocus();
            Object systemService = bulletContainerView3.getContext().getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.toggleSoftInput(0, 2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStatusView(com.bytedance.ies.bullet.ui.common.BulletContainerView r17, android.net.Uri r18) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity.setStatusView(com.bytedance.ies.bullet.ui.common.BulletContainerView, android.net.Uri):void");
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.activityWrapper.onActivityResult(this, i, i2, intent);
    }

    public void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        m415x2c4f217b(this, i, permissions, grantResults);
        this.activityWrapper.onRequestPermissionsResult(this, i, permissions, grantResults);
    }

    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BDXPageModel bDXPageModel;
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
            this.containerModel = bDXContainerModel;
        }
        ISchemaModel iSchemaModel2 = schemaModelUnion.LIZJ;
        if ((iSchemaModel2 instanceof BDXPageModel) && (bDXPageModel = (BDXPageModel) iSchemaModel2) != null) {
            this.uiModel = bDXPageModel;
        }
        initUIByParams(iKitViewService);
        fixEMUINavBar();
    }

    public void loadUri(Uri uri, ContextProviderFactory contextProviderFactory, Bundle bundle) {
        AbsBulletMonitorCallback monitorCallback;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String sessionId = null;
        if (this.bulletContainerView == null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load uri failed. reason: bulletContainerView is null, scheme: ");
            sb.append(uri);
            bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "XPage", LogLevel.E);
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                monitorCallback.LJIIZILJ(AbsBulletMonitorCallback.ErrStage.Container, "activity view uninited", false);
            }
            finish();
            return;
        }
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null) {
            sessionId = bulletContext3.getSessionId();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load uri ");
        sb2.append(uri);
        bulletLogger2.printCoreLog(sessionId, StringBuilderCache.release(sb2), "XPage", LogLevel.I);
        BulletContainerView bulletContainerView = this.bulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.loadUri(uri, bundle, this.bulletContext, contextProviderFactory, this);
        }
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(AbsBulletContainerActivity absBulletContainerActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(AbsBulletContainerActivity absBulletContainerActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(absBulletContainerActivity.getClass().getSimpleName());
        }
        absBulletContainerActivity.com_bytedance_ies_bullet_ui_common_AbsBulletContainerActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
