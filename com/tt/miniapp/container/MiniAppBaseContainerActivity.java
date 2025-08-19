package com.tt.miniapp.container;

import X.C0J1W;
import X.C477680IhX;
import X.C482860Ipt;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.route.NavigationBarButtonClickedType;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.core.appinst.MiniAppStatusListenerStub;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.utils.StartUpPendingLog;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.screen.UserScreenService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.ui.AlertBeforeUnloadConfigService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.apt.api.cpapi.builder.OnNavigationBarButtonClickedApiInvokeParamBuilder;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.file.localcache.MiniAppCloudClear;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout;
import com.tt.miniapp.card.MiniAppCardService;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import com.tt.miniapp.container.TranslucentHelper;
import com.tt.miniapp.container.listeners.BaseContainerAppStatusListener;
import com.tt.miniapp.container.listeners.IBdpActivityResultListener;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.event.commercialization.PageClassifyInfoReporter;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.monitor.frame.FrameMetricsHelper;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.HomePageSlideABHelper;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.PreloadSubpageService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.util.ActivityUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.util.Trick4MoneyUtil;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.window.utils.BdpLargeScreenConfig;
import com.tt.miniapphost.util.UIUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MiniAppBaseContainerActivity extends BaseContainerActivity implements SystemEventCapture.OnSystemEventListener {
    public boolean hasConvertToTranslucent;
    public IBdpActivityResultListener mActivityResultListener;
    public MiniAppContext mAppContext;
    public LiveCastController.OnBeforeBackgroundListener mLiveCastBackgroundListener;
    public final Lazy mStatusBar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 536));
    public int mSavedScreenOrientation = -1;

    /* renamed from: com_tt_miniapp_container_MiniAppBaseContainerActivity_-321079702_com_tt_miniapp_container_BaseContainerActivity_onRequestPermissionsResult_super, reason: not valid java name */
    public static void m1057xa831bbe4(BaseContainerActivity baseContainerActivity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, baseContainerActivity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, baseContainerActivity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(-321079702);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "com/tt/miniapp/container/BaseContainerActivity", "onRequestPermissionsResult", baseContainerActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void com_tt_miniapp_container_MiniAppBaseContainerActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean immediateCallback() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_tt_miniapp_container_MiniAppBaseContainerActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_container_MiniAppBaseContainerActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenOff() {
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenOn() {
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onScreenUnLock() {
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public boolean useTransparentConvert() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public Object getAppContextOrAppContextUniqueId() {
        return this.mAppContext;
    }

    public final LiveCastController.OnBeforeBackgroundListener getMLiveCastBackgroundListener() {
        return this.mLiveCastBackgroundListener;
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    private final ImmersedStatusBarHelper getMStatusBar() {
        return (ImmersedStatusBarHelper) this.mStatusBar$delegate.getValue();
    }

    public void com_tt_miniapp_container_MiniAppBaseContainerActivity__onStop$___twin___() {
        super.onStop();
        BdpPool.directRun("BaseContainerActivity onActivityResult", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onStop.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                MiniAppViewService.BdpAppViewImpl bdpAppView = MiniAppBaseContainerActivity.this.getBdpAppView();
                if (bdpAppView != null) {
                    bdpAppView.onStop();
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }

    public void doStart() {
        MiniAppViewService.BdpAppViewImpl bdpAppView = getBdpAppView();
        if (bdpAppView != null) {
            bdpAppView.onStart();
        }
    }

    @Override // android.app.Activity
    public boolean isDestroyed() {
        if (Trick4MoneyUtil.isDouYinHooKReleaseImage()) {
            return false;
        }
        return super.isDestroyed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        BdpPool.directRun("BaseContainerActivity onActivityResult", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onPause.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                MiniAppBaseContainerActivity miniAppBaseContainerActivity = MiniAppBaseContainerActivity.this;
                miniAppBaseContainerActivity.mSavedScreenOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(miniAppBaseContainerActivity);
                MiniAppViewService.BdpAppViewImpl bdpAppView = MiniAppBaseContainerActivity.this.getBdpAppView();
                if (bdpAppView != null) {
                    bdpAppView.onPause();
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        BdpPool.directRun("BaseContainerActivity onStart", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onStart.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                MiniAppBaseContainerActivity.this.doStart();
            }
        });
    }

    public final MiniAppContext getAppContext() {
        MiniAppContext miniAppContext = this.mAppContext;
        if (miniAppContext == null || !Intrinsics.areEqual(miniAppContext.getCurrentActivity(), this)) {
            return null;
        }
        return miniAppContext;
    }

    public final MiniAppViewService.BdpAppViewImpl getBdpAppView() {
        MiniAppViewService miniAppViewService;
        MiniAppContext appContext = getAppContext();
        if (appContext != null && (miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class)) != null) {
            return miniAppViewService.getBdpAppView();
        }
        return null;
    }

    public final MiniAppView getContextContentView() {
        MiniAppViewService miniAppViewService;
        MiniAppContext appContext = getAppContext();
        if (appContext != null && (miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class)) != null) {
            return miniAppViewService.getMiniAppView();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        BdpLogger.w("MiniAppBaseContainerActivity", "onLowMemory");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        final MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        BdpPool.directRun("BaseContainerActivity onResume", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onResume.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                MiniAppBaseContainerActivity.this.doResume(appContext);
            }
        });
    }

    public final void convertToTranslucent() {
        if (this.hasConvertToTranslucent) {
            BdpLogger.i("MiniAppBaseContainerActivity", "current status is transparent, no need to convert to translucent");
        } else {
            this.hasConvertToTranslucent = true;
            TranslucentHelper.INSTANCE.convertActivityToTranslucent(this, isInHostStack(), new TranslucentHelper.TranslucentListener() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.convertToTranslucent.1
                @Override // com.tt.miniapp.container.TranslucentHelper.TranslucentListener
                public void onConvertFromTranslucent(boolean z) {
                }

                @Override // com.tt.miniapp.container.TranslucentHelper.TranslucentListener
                public void onConvertToTranslucent(final boolean z, long j) {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("convert to success, cost=");
                        sb.append(j);
                        sb.append(", set enable drag");
                        BdpLogger.i("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("convert to fail, cost=");
                        sb2.append(j);
                        sb2.append(", set unable drag");
                        BdpLogger.i("MiniAppBaseContainerActivity", StringBuilderCache.release(sb2));
                    }
                    final MiniAppView contextContentView = MiniAppBaseContainerActivity.this.getContextContentView();
                    if (contextContentView != null) {
                        MiniAppBaseContainerActivity miniAppBaseContainerActivity = MiniAppBaseContainerActivity.this;
                        contextContentView.setBackgroundColor(0);
                        if (miniAppBaseContainerActivity.isInHostStack()) {
                            contextContentView.setHomePageEnableDrag(z);
                        } else {
                            BdpPool.postMain(TranslucentHelper.INSTANCE.getDelayTime(), new Runnable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity$convertToTranslucent$1$onConvertToTranslucent$1$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    contextContentView.setHomePageEnableDrag(z);
                                }
                            });
                        }
                    }
                    TranslucentHelper.INSTANCE.reportConvertResult(MiniAppBaseContainerActivity.this.getAppContext(), MiniAppBaseContainerActivity.this.isInHostStack(), z, j);
                }
            });
        }
    }

    public final void doOnBackPressed() {
        final MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        JsRuntimeService jsRuntimeService = (JsRuntimeService) appContext.getService(JsRuntimeService.class);
        OnNavigationBarButtonClickedApiInvokeParamBuilder onNavigationBarButtonClickedApiInvokeParamBuilderCreate = OnNavigationBarButtonClickedApiInvokeParamBuilder.create();
        onNavigationBarButtonClickedApiInvokeParamBuilderCreate.action(NavigationBarButtonClickedType.BACK.getAction());
        jsRuntimeService.sendJsonDataToJsCore("onNavigationBarButtonClicked", onNavigationBarButtonClickedApiInvokeParamBuilderCreate.build().toJson().toJson()).start();
        BdpPool.directRun("BaseContainerActivity onBackPressed", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.doOnBackPressed.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppBaseContainerActivity", "onBackPressed");
                }
                MiniAppViewService miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class);
                ExitReason exitReason = ExitReason.ANDROID_PHYSICAL_BACK_BTN;
                if (!miniAppViewService.onBackPress(exitReason, "")) {
                    ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).setStopReason("backpress");
                    ((ExitReasonService) appContext.getService(ExitReasonService.class)).setExitReason(exitReason, "");
                    this.moveBackOrFinish(100);
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MiniAppContext appContext;
        AlertBeforeUnloadConfigService alertBeforeUnloadConfigService;
        MiniAppViewService miniAppViewService;
        BdpLogger.i("MiniAppLiveCastWrapper", "onBackPressed");
        MiniAppContext miniAppContext = this.mAppContext;
        if ((miniAppContext == null || (miniAppViewService = (MiniAppViewService) miniAppContext.getService(MiniAppViewService.class)) == null || !miniAppViewService.onBackPressed()) && (appContext = getAppContext()) != null && (alertBeforeUnloadConfigService = (AlertBeforeUnloadConfigService) appContext.getService(AlertBeforeUnloadConfigService.class)) != null) {
            alertBeforeUnloadConfigService.tryAlertWhenClickBack(new ALambdaS842S0100000_11(this, 537));
        }
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("MiniAppBaseContainerActivity", "onDestroy isFinishing: ", Boolean.valueOf(isFinishing()));
        BdpPool.directRun("BaseContainerActivity onDestroy", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onDestroy.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                FragmentActivity currentActivity;
                FrameMetricsHelper.INSTANCE.stop(MiniAppBaseContainerActivity.this);
                if (MiniAppBaseContainerActivity.this.getMLiveCastBackgroundListener() != null) {
                    MiniAppBaseContainerActivity.this.setMLiveCastBackgroundListener(null);
                }
                UIUtils.removeParentView(MiniAppBaseContainerActivity.this.getContextContentView());
                MiniAppView contextContentView = MiniAppBaseContainerActivity.this.getContextContentView();
                if (contextContentView != null) {
                    contextContentView.clearDragListener();
                }
                SystemEventCapture.INSTANCE.removeSystemEventListener(MiniAppBaseContainerActivity.this);
                MiniAppContext appContext = MiniAppBaseContainerActivity.this.getAppContext();
                MiniAppBaseContainerActivity miniAppBaseContainerActivity = MiniAppBaseContainerActivity.this;
                if (appContext != null) {
                    currentActivity = appContext.getCurrentActivity();
                } else {
                    currentActivity = null;
                }
                if (Intrinsics.areEqual(miniAppBaseContainerActivity, currentActivity)) {
                    if (MiniAppBaseContainerActivity.this.isInHostStack() && appContext.getAppInfo().isLiveInteractTool()) {
                        if (((MiniAppCardService) appContext.getService(MiniAppCardService.class)).noCardExist()) {
                            AppContextManager.finishAppContext(appContext, 1);
                            return;
                        }
                        ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).unBindActivity();
                        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_interaction_plugin_config");
                        if (settings != null && settings.optBoolean("destroy_all_pages_disable", false)) {
                            return;
                        }
                        ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().destroyAllViewWindow(350L, true, appContext);
                        return;
                    }
                    if (MiniAppBaseContainerActivity.this.isInHostStack() && !appContext.getAppInfo().isPreview() && !((LineUpService) appContext.getService(LineUpService.class)).isLaunchLiningUp() && !((StopLossService) appContext.getService(StopLossService.class)).isStopLossByTriggerType(null)) {
                        ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).unBindActivity();
                    } else {
                        AppContextManager.finishAppContext(appContext, 1);
                    }
                }
            }
        });
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onHome() {
        if (!isInHostStack() || isTaskRoot()) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("MiniAppBaseContainerActivity", "onHome, disable home page slide");
            }
            MiniAppView contextContentView = getContextContentView();
            if (contextContentView != null) {
                contextContentView.disableHomePageSlide();
            }
        }
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
    public void onRecentApps() {
        if (!isInHostStack() || isTaskRoot()) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("MiniAppBaseContainerActivity", "onRecentApps, disable home page slide");
            }
            MiniAppView contextContentView = getContextContentView();
            if (contextContentView != null) {
                contextContentView.disableHomePageSlide();
            }
        }
    }

    public void unbindContextAndRest() {
        MiniAppContext appContext = getAppContext();
        if (appContext != null) {
            ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).unBindActivity();
            this.mAppContext = null;
        } else {
            BdpLogger.e("MiniAppBaseContainerActivity", "not get appContext, return");
        }
    }

    private final boolean checkKillApp() {
        JSONObject settingJson;
        int iOptInt;
        Object objOpt;
        MiniAppContext appContext = getAppContext();
        if (appContext == null || (settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_trim_memory_ab_experiment")) == null || (iOptInt = settingJson.optInt("enable", 1)) == 1) {
            return false;
        }
        if (iOptInt == 2) {
            String appId = appContext.getAppInfo().getAppId();
            if (settingJson != null) {
                objOpt = settingJson.opt("white_list");
            } else {
                objOpt = null;
            }
            String strValueOf = String.valueOf(objOpt);
            if (appId != null && StringsKt__StringsKt.contains$default((CharSequence) strValueOf, (CharSequence) appId, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final void setActivityResultListener(IBdpActivityResultListener iBdpActivityResultListener) {
        this.mActivityResultListener = iBdpActivityResultListener;
    }

    public final void setMLiveCastBackgroundListener(LiveCastController.OnBeforeBackgroundListener onBeforeBackgroundListener) {
        this.mLiveCastBackgroundListener = onBeforeBackgroundListener;
    }

    public void com_tt_miniapp_container_MiniAppBaseContainerActivity__onCreate$___twin___(final Bundle bundle) {
        super.onCreate(null);
        BdpPool.directRun("BaseContainerActivity onCreate", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onCreate.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                int intExtra;
                SchemaInfo fromUriWithoutCheck;
                boolean z = false;
                MiniAppBaseContainerActivity.this.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(MiniAppBaseContainerActivity.this.getWindow()).setBackground(null);
                BlockALog.startBlock();
                Intent intent = MiniAppBaseContainerActivity.this.getIntent();
                long longExtra = 0;
                if (intent != null) {
                    longExtra = intent.getLongExtra(StartProcessKey.StartTime.key, 0L);
                }
                Intent intent2 = MiniAppBaseContainerActivity.this.getIntent();
                if (intent2 != null) {
                    intExtra = intent2.getIntExtra(StartProcessKey.TriggerProcessId.key, 0);
                } else {
                    intExtra = 0;
                }
                Uri uri = (Uri) MiniAppBaseContainerActivity.this.getIntent().getParcelableExtra("schema_entity");
                if (uri != null) {
                    fromUriWithoutCheck = SchemaInfo.Companion.parseFromUriWithoutCheck(uri);
                } else {
                    fromUriWithoutCheck = null;
                }
                JSONObject jSONObjectActivityOnCreateInit = MiniAppPreload.activityOnCreateInit(fromUriWithoutCheck, longExtra, intExtra);
                Bundle bundle2 = (Bundle) MiniAppBaseContainerActivity.this.getIntent().getParcelableExtra("mp_launch_extra");
                SafeBundle safeBundle = new SafeBundle(bundle2);
                String string = safeBundle.getString("bdp_open_route_id", null);
                if (string != null && fromUriWithoutCheck != null) {
                    if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                        MiniAppBaseContainerActivity.this.finish();
                        return;
                    }
                    Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                    MiniAppContext miniAppContext = (MiniAppContext) AppContextManager.bindAppContext(fromUriWithoutCheck, C482860Ipt.LIZ(), MiniAppBaseContainerActivity.this.getClass());
                    if (miniAppContext == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("#onCreate bindAppContext failed routeId=");
                        sb.append(string);
                        sb.append(" schema=");
                        sb.append(fromUriWithoutCheck);
                        BdpLogger.e("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
                        MiniAppBaseContainerActivity.this.finish();
                        return;
                    }
                    if (jSONObjectActivityOnCreateInit == null && bundle2 != null) {
                        JatoController.bindBigCore();
                        MiniAppBaseContainerActivity.this.doCreate(bundle, miniAppContext, fromUriWithoutCheck, LaunchData.Companion.createLaunchData(MiniAppBaseContainerActivity.this.checkRecreate(bundle, string), safeBundle), false);
                        return;
                    }
                    StartUpPendingLog.LIZ.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#onCreate error routeId=");
                    sb2.append(string);
                    sb2.append(" initResult=");
                    sb2.append(jSONObjectActivityOnCreateInit);
                    sb2.append(" schema=");
                    sb2.append(fromUriWithoutCheck);
                    sb2.append(" ext=");
                    sb2.append(bundle2);
                    BdpLogger.e("MiniAppBaseContainerActivity", StringBuilderCache.release(sb2));
                    PageTimeline pageTimeline = (PageTimeline) miniAppContext.getService(PageTimeline.class);
                    String appId = fromUriWithoutCheck.getAppId();
                    ErrorCode.MAIN main = ErrorCode.MAIN.SDK_INIT_ERROR;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("miniappInit:");
                    sb3.append(jSONObjectActivityOnCreateInit);
                    sb3.append(" bundle:");
                    if (bundle2 == null) {
                        z = true;
                    }
                    sb3.append(z);
                    pageTimeline.failedAndCollectEnd(string, appId, new ErrorCodeEvent(main, StringBuilderCache.release(sb3), null, null));
                    MiniAppBaseContainerActivity.this.finish();
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("#onCreate (start up error null) routeId routeId=");
                sb4.append(string);
                sb4.append(" schema=");
                sb4.append(fromUriWithoutCheck);
                BdpLogger.e("MiniAppBaseContainerActivity", StringBuilderCache.release(sb4));
                MiniAppBaseContainerActivity.this.finish();
            }
        });
    }

    public static void com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppBaseContainerActivity miniAppBaseContainerActivity) {
        miniAppBaseContainerActivity.com_tt_miniapp_container_MiniAppBaseContainerActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppBaseContainerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.con.MiniAppBaseContainerActivity", "com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ViewGroup onCreateContentView(final MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return (ViewGroup) BdpPool.directRun("BaseContainerActivity onCreateContentView", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onCreateContentView.1
            @Override // java.util.concurrent.Callable
            public final ViewGroup call() {
                MiniAppView miniAppView = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getMiniAppView();
                UIUtils.removeParentView(miniAppView);
                miniAppView.setBackgroundColor(-1);
                return miniAppView;
            }
        });
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public void moveBackOrFinish(int i) throws JSONException {
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        if (this.mLiveCastBackgroundListener != null) {
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            ExitReasonEntity exitReason = ((ExitReasonService) appContext.getService(ExitReasonService.class)).getExitReason();
            LiveCastController.OnBeforeBackgroundListener onBeforeBackgroundListener = this.mLiveCastBackgroundListener;
            Intrinsics.checkNotNull(onBeforeBackgroundListener);
            onBeforeBackgroundListener.onBeforeBackground(appId, exitReason.getExitReason(), new ALambdaS156S0101000_11(this, i, 14));
            return;
        }
        moveBackOrFinish(i, i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        TTVideoPrerender.INSTANCE.onTrimMemory(i);
        if (i >= 80 && checkKillApp()) {
            BdpLogger.w("MiniAppBaseContainerActivity", "onTrimMemory, finish activity. level: ", Integer.valueOf(i));
            MiniAppContext appContext = getAppContext();
            if (appContext != null) {
                AppContextManager.finishAppContext(appContext, 1);
            }
        }
    }

    private final boolean launchFromDesktop(SchemaInfo schemaInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchFrom=");
        sb.append(schemaInfo.getLaunchFrom());
        sb.append(", scene=");
        sb.append(schemaInfo.getScene());
        BdpLogger.i("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
        String launchFrom = schemaInfo.getLaunchFrom();
        if (Intrinsics.areEqual(launchFrom, "desktop") || Intrinsics.areEqual(launchFrom, "miniapk")) {
            return true;
        }
        return false;
    }

    public void doResume(MiniAppContext appContext) {
        String schema;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppBaseContainerActivity", "appcontext:resume", "unique:", appContext.getUniqueId());
        }
        if (this.mSavedScreenOrientation != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this)) {
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
            UIUtils.setActivityOrientation(miniAppLaunchConfig, this, this.mSavedScreenOrientation);
        }
        MiniAppView contextContentView = getContextContentView();
        if (contextContentView != null) {
            contextContentView.reset();
        }
        MiniAppViewService.BdpAppViewImpl bdpAppView = getBdpAppView();
        if (bdpAppView != null) {
            bdpAppView.onResume();
        }
        MiniAppLaunchConfig miniAppLaunchConfig2 = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig2, "appContext.getService(Mi…java).miniAppLaunchConfig");
        if (!miniAppLaunchConfig2.isLaunchWithFloatStyle()) {
            BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
            FragmentActivity currentActivity = appContext.getCurrentActivity();
            if (currentActivity == null) {
                DebugUtil.logOrThrow("MiniAppBaseContainerActivity", "activity is null when showLiveWindowView");
                return;
            }
            if (bdpMiniAppService == null) {
                return;
            }
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                schema = "";
            }
            bdpMiniAppService.showLiveWindowView(currentActivity, schema);
        }
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) throws JSONException {
        JsRuntimeService jsRuntimeService;
        JsRuntime jsRuntime;
        String str;
        MiniAppContext appContext;
        JsRuntimeService jsRuntimeService2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        INVOKESPECIAL_com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, newConfig);
        MiniAppContext appContext2 = getAppContext();
        if (appContext2 == null || (jsRuntimeService = (JsRuntimeService) appContext2.getService(JsRuntimeService.class)) == null || (jsRuntime = jsRuntimeService.getJsRuntime()) == null || !jsRuntime.isJscReady()) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this);
        if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 1) {
                if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 8) {
                    if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation != 9) {
                        str = null;
                    } else {
                        str = "portraitUpsideDown";
                    }
                } else {
                    str = "landscapeLeft";
                }
            } else {
                str = "portrait";
            }
        } else {
            str = "landscapeRight";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send onConfigurationChanged direction ");
        sb.append(str);
        BdpLogger.i("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
        if (str != null && (appContext = getAppContext()) != null && (jsRuntimeService2 = (JsRuntimeService) appContext.getService(JsRuntimeService.class)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("direction", str);
            jsRuntimeService2.sendMsgToJsCore("onContainerDirectionChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        SchemaInfo fromUriWithoutCheck;
        MiniAppView contextContentView;
        setIntent(intent);
        super.onNewIntent(intent);
        Uri uri = (Uri) getIntent().getParcelableExtra("schema_entity");
        if (uri != null) {
            fromUriWithoutCheck = SchemaInfo.Companion.parseFromUriWithoutCheck(uri);
        } else {
            fromUriWithoutCheck = null;
        }
        SafeBundle safeBundle = new SafeBundle((Bundle) getIntent().getParcelableExtra("mp_launch_extra"));
        String string = safeBundle.getString("bdp_open_route_id", null);
        if (string != null && fromUriWithoutCheck != null) {
            if (!Intrinsics.areEqual(AppContextManager.getAppContextByAppId(fromUriWithoutCheck.getAppId()), getAppContext())) {
                BdpLogger.e("MiniAppBaseContainerActivity", "#onNewIntent(start up error null) get cache context error!");
                return;
            }
            if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                return;
            }
            if (!launchFromDesktop(fromUriWithoutCheck) && (contextContentView = getContextContentView()) != null) {
                contextContentView.setHomePageEnableSlideGesture(true);
                contextContentView.setHomePageEnableDrag(this.hasConvertToTranslucent);
            }
            dispatchHotLaunch(fromUriWithoutCheck, LaunchData.Companion.createLaunchData(false, safeBundle), "newIntent");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onNewIntent(start up error null) routeId routeId=");
        sb.append(string);
        sb.append(" schema=");
        sb.append(fromUriWithoutCheck);
        BdpLogger.e("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(final int i, final KeyEvent keyEvent) {
        BdpPool.directRun("BaseContainerActivity onKeyDown", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onKeyDown.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                MiniAppViewService miniAppViewService;
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onKeyDown keyCode=");
                    sb.append(i);
                    BdpLogger.d("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
                }
                MiniAppContext miniAppContext = this.mAppContext;
                if (miniAppContext != null && (miniAppViewService = (MiniAppViewService) miniAppContext.getService(MiniAppViewService.class)) != null) {
                    miniAppViewService.onKeyDown(i, keyEvent);
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
        return super.onKeyDown(i, keyEvent);
    }

    public final void restartMiniApp(final SchemaInfo schemaEntity, final SafeBundle extraBundle) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        BdpPool.directRun("BaseContainerActivity restartMiniApp", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.restartMiniApp.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                LaunchInfo bindLaunchInfo;
                MiniAppBaseContainerActivity.this.getWindow().setBackgroundDrawable(new ColorDrawable(-1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(MiniAppBaseContainerActivity.this.getWindow()).setBackground(null);
                String strCreateRouteId = RouteIdCreator.createRouteId();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jUptimeMillis = SystemClock.uptimeMillis();
                SafeBundle safeBundle = extraBundle;
                safeBundle.putLong("bdp_open_start_timestamp", jCurrentTimeMillis);
                safeBundle.putLong("bdp_open_start_uptime", jUptimeMillis);
                safeBundle.putLong("bdp_start_activity_timestamp", jCurrentTimeMillis);
                safeBundle.putLong("bdp_start_activity_uptime", jUptimeMillis);
                safeBundle.putString("bdp_open_route_id", strCreateRouteId);
                safeBundle.putBoolean("relaunch_with_activity", true);
                SchemaInfo schemaInfo = schemaEntity;
                Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                MiniAppContext miniAppContext = (MiniAppContext) AppContextManager.bindAppContext(schemaInfo, C482860Ipt.LIZ(), MiniAppBaseContainerActivity.this.getClass());
                if (miniAppContext == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#onCreate bindAppContext failed routeId=");
                    sb.append(strCreateRouteId);
                    sb.append(" schema=");
                    sb.append(schemaEntity);
                    BdpLogger.e("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
                    MiniAppBaseContainerActivity.this.finish();
                    return;
                }
                Application application = BdpBaseApp.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                extraBundle.putBoolean("cloud_clean_pkg", MiniAppCloudClear.cleanWhenColdBootApp(application, schemaEntity.getAppId()));
                MiniAppBaseContainerActivity.this.doCreate(null, miniAppContext, schemaEntity, LaunchData.Companion.createLaunchData(false, extraBundle), true);
                MiniAppBaseContainerActivity.this.doStart();
                MiniAppBaseContainerActivity.this.doResume(miniAppContext);
                if (ProcessUtils.isMainProcess(MiniAppBaseContainerActivity.this) && (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(schemaEntity.getAppId())) != null) {
                    bindLaunchInfo.updateRestartLaunchConfig(strCreateRouteId, jCurrentTimeMillis, jUptimeMillis);
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        ForeBackgroundService foreBackgroundService;
        INVOKESPECIAL_com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, i);
        MiniAppContext appContext = getAppContext();
        if (appContext != null && (foreBackgroundService = (ForeBackgroundService) appContext.getService(ForeBackgroundService.class)) != null) {
            foreBackgroundService.pauseBackgroundOverLimitTimeStrategy();
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(BaseContainerActivity baseContainerActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(baseContainerActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.con.MiniAppBaseContainerActivity", "INVOKESPECIAL_com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_tt_miniapp_container_MiniAppBaseContainerActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(MiniAppBaseContainerActivity miniAppBaseContainerActivity, Bundle bundle) {
        String name = miniAppBaseContainerActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(miniAppBaseContainerActivity.getSupportFragmentManager());
        }
        miniAppBaseContainerActivity.com_tt_miniapp_container_MiniAppBaseContainerActivity__onCreate$___twin___(bundle);
    }

    public final boolean checkRecreate(Bundle bundle, String str) {
        if (bundle != null || (getIntent().getFlags() & 1048576) != 0 || (getIntent().getFlags() & 2097152) != 0 || (!PageTimeline.Companion.checkRouteIdAvailable(str))) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public boolean onCustomEvent(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "enable_light_status_bar")) {
            if (bundle != null) {
                getMStatusBar().setUseLightStatusBarInternal(bundle.getBoolean("key_enable_light_status_bar", false));
                return true;
            }
            return true;
        }
        if (!Intrinsics.areEqual(event, "update_screen_orientation")) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        this.mSavedScreenOrientation = bundle.getInt("key_screen_orientation", 0);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public void moveBackOrFinish(int i, int i2) throws JSONException {
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        String schema;
        MiniAppContext appContext = getAppContext();
        if (appContext == null) {
            return;
        }
        ActivityExitHelper activityExitHelper = ActivityExitHelper.INSTANCE;
        boolean zIsUserCloseApp = activityExitHelper.isUserCloseApp(i2);
        if (zIsUserCloseApp) {
            ((MpTimeLineReporterService) appContext.getService(MpTimeLineReporterService.class)).addPoint("user_close_app");
        }
        String str = "";
        if ((zIsUserCloseApp || DebugUtil.debug() || DebugUtil.isLocalTest()) && (topNormalViewWindow = ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            C477680IhX c477680IhX = RegulusManager.LIZ;
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            String pageUrl = currentPage.getPageUrl();
            if (pageUrl == null) {
                pageUrl = "";
            }
            if (RegulusManager.LIZIZ().LIZ && RegulusManager.LIZIZ.get() == 1) {
                RegulusManager.Timing timing = RegulusManager.Timing.MP_EXIT;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mpId", appId);
                jSONObject.put("pageUrl", pageUrl);
                RegulusManager.LJI(appId, timing, jSONObject);
            }
            ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).detectBlankView(currentPage, true);
            BaseRenderView renderView = currentPage.getRenderView();
            if (renderView instanceof NativeNestWebView) {
                PageTimeline pageTimeline = (PageTimeline) appContext.getService(PageTimeline.class);
                String routeId = renderView.getRouteId();
                Intrinsics.checkNotNullExpressionValue(routeId, "renderView.routeId");
                pageTimeline.runtimePerfEvent(routeId, "closeApp");
            }
        }
        boolean zIsInHostStack = isInHostStack();
        boolean zIsFinishApp = activityExitHelper.isFinishApp(i);
        boolean zIsRemoveTask = activityExitHelper.isRemoveTask(i);
        boolean zIsSilentClose = activityExitHelper.isSilentClose(i);
        if (i == 5) {
            z = true;
        } else {
            z = false;
        }
        String curRouteId = ((PageTimeline) appContext.getService(PageTimeline.class)).getCurRouteId();
        PageTimeline pageTimeline2 = (PageTimeline) appContext.getService(PageTimeline.class);
        CollectEndType.Leave leave = CollectEndType.Leave.INSTANCE;
        pageTimeline2.firstExit(leave.toString(), System.currentTimeMillis(), curRouteId);
        ((PageTimeline) appContext.getService(PageTimeline.class)).collectEnd(curRouteId, leave, String.valueOf(i2));
        if (i != 1 && !z) {
            i3 = 0;
            i4 = 5;
            InnerHostProcessBridge.backApp(appContext.getAppInfo().getAppId(), null, false, ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle(), zIsFinishApp, activityExitHelper.isAbnormalExit(i), null);
        } else {
            i3 = 0;
            i4 = 5;
        }
        if (((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).isFloatState()) {
            ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).screenStateChange(4);
        } else {
            ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).screenStateChange(i4);
        }
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        if (!miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
            FragmentActivity currentActivity = appContext.getCurrentActivity();
            if (currentActivity == null) {
                Object[] objArr = new Object[1];
                objArr[i3] = "activity is null when dismissLiveWindowView";
                DebugUtil.logOrThrow("MiniAppBaseContainerActivity", objArr);
            } else if (bdpMiniAppService != null) {
                SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                bdpMiniAppService.dismissLiveWindowView(currentActivity, schema, i3);
            }
        }
        if (!ComponentConfig.Companion.getRollbackBdAudioFix()) {
            ((BackgroundAudioService) appContext.getService(BackgroundAudioService.class)).operateBackgroundAudio(BackgroundAudioService.Companion.getCOMMAND_STOP(), new BackgroundAudioService.ResultLessCallback() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.moveBackOrFinish.2
                @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
                public void onSucceed() {
                    BdpLogger.i("MiniAppBaseContainerActivity", "moveBackOrFinish, stop bgAudio succeed");
                }

                @Override // com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService.ResultLessCallback
                public void onFailed(int i5, String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("moveBackOrFinish, stop bgAudio failed, ");
                    sb.append(i5);
                    sb.append(", ");
                    sb.append(extraMsg);
                    BdpLogger.w("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
                }
            }, new Object[i3]);
        }
        PreloadSubpageService preloadSubpageService = PreloadSubpageService.INSTANCE;
        if (preloadSubpageService.relaunchIfNeed(appContext)) {
            PreloadEntryType.SubPageWeb subPageWeb = PreloadEntryType.SubPageWeb.INSTANCE;
            String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(subPageWeb);
            String appId2 = appContext.getAppInfo().getAppId();
            if (appId2 != null) {
                str = appId2;
            }
            BdpPreloadTimelineUtil.preStartSubPageWeb(strCreatePreloadId, str);
            preloadSubpageService.preloadPageFrame(appContext, strCreatePreloadId, subPageWeb);
        }
        if (!z) {
            boolean zIsLaunchLiningUp = ((LineUpService) appContext.getService(LineUpService.class)).isLaunchLiningUp();
            boolean zIsStopLossByTriggerType = ((StopLossService) appContext.getService(StopLossService.class)).isStopLossByTriggerType(null);
            if (!zIsLaunchLiningUp && !zIsStopLossByTriggerType) {
                z2 = false;
            } else {
                z2 = true;
            }
            activityExitHelper.exitApp(this, zIsFinishApp, zIsRemoveTask, zIsInHostStack, z2);
            if (zIsSilentClose) {
                ActivityUtil.changeToSilentHideActivityAnimation(this);
                ((UserScreenService) appContext.getService(UserScreenService.class)).operateUserScreenAbility(false, false);
            } else {
                overrideActivityExitAnimation();
            }
        }
        PageClassifyInfoReporter.INSTANCE.updateCacheSp();
        ((ForeBackgroundService) appContext.getService(ForeBackgroundService.class)).setGoingBackground(true);
    }

    private final void dispatchHotLaunch(final SchemaInfo schemaInfo, final LaunchData launchData, final String str) {
        BdpPool.directRun("BaseContainerActivity onNewIntent", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.dispatchHotLaunch.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                PageTimeline pageTimeline;
                PageTimeline pageTimeline2;
                LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(schemaInfo.getAppId());
                if (bindLaunchInfo == null) {
                    return;
                }
                if (bindLaunchInfo.curStatus().compareTo(LaunchStatus.Ready.INSTANCE) < 0) {
                    MiniAppContext appContext = this.getAppContext();
                    if (appContext != null && (pageTimeline2 = (PageTimeline) appContext.getService(PageTimeline.class)) != null) {
                        pageTimeline2.collectEndOfNotReady(launchData.routeId, schemaInfo.getAppId(), "no double ready!");
                    }
                    BdpLogger.e("MiniAppBaseContainerActivity", "checkStartupEnable no double ready!");
                    return;
                }
                MiniAppContext appContext2 = this.getAppContext();
                if (appContext2 != null && (pageTimeline = (PageTimeline) appContext2.getService(PageTimeline.class)) != null) {
                    pageTimeline.startUpRouteEnv(RouteType.WarmBoot.INSTANCE, launchData, schemaInfo, str);
                }
                MiniAppViewService.BdpAppViewImpl bdpAppView = this.getBdpAppView();
                if (bdpAppView != null) {
                    bdpAppView.onNewIntent(schemaInfo, launchData);
                }
                MiniAppBaseContainerActivity miniAppBaseContainerActivity = this;
                miniAppBaseContainerActivity.overrideActivityInAnimation(ActivityUtil.isMoveActivityToFrontSilentIntent(miniAppBaseContainerActivity.getIntent()), true);
            }
        });
    }

    public void com_tt_miniapp_container_MiniAppBaseContainerActivity__onActivityResult$___twin___(final int i, final int i2, final Intent intent) {
        super.onActivityResult(i, i2, intent);
        BdpPool.directRun("BaseContainerActivity onActivityResult", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onActivityResult.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                IBdpActivityResultListener iBdpActivityResultListener = MiniAppBaseContainerActivity.this.mActivityResultListener;
                if (iBdpActivityResultListener != null) {
                    iBdpActivityResultListener.onBdpActivityResult(i, i2, intent);
                }
                MiniAppBaseContainerActivity miniAppBaseContainerActivity = MiniAppBaseContainerActivity.this;
                miniAppBaseContainerActivity.mActivityResultListener = null;
                MiniAppViewService.BdpAppViewImpl bdpAppView = miniAppBaseContainerActivity.getBdpAppView();
                if (bdpAppView == null) {
                    return null;
                }
                bdpAppView.onActivityResult(i, i2, intent);
                return Unit.INSTANCE;
            }
        });
    }

    public void com_tt_miniapp_container_MiniAppBaseContainerActivity__onRequestPermissionsResult$___twin___(final int i, final String[] permissions, final int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        m1057xa831bbe4(this, i, permissions, grantResults);
        BdpPool.directRun("BaseContainerActivity onRequestPermissionsResult", new Callable() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.onRequestPermissionsResult.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                MiniAppViewService.BdpAppViewImpl bdpAppView = MiniAppBaseContainerActivity.this.getBdpAppView();
                if (bdpAppView != null) {
                    bdpAppView.onRequestPermissionsResult(i, permissions, grantResults);
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }

    public static void INVOKESPECIAL_com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(BaseContainerActivity baseContainerActivity, Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, baseContainerActivity);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, baseContainerActivity);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(baseContainerActivity, intent);
        }
        super.startActivityForResult(intent, i);
    }

    public static void com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(MiniAppBaseContainerActivity miniAppBaseContainerActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        miniAppBaseContainerActivity.com_tt_miniapp_container_MiniAppBaseContainerActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void com_tt_miniapp_container_MiniAppBaseContainerActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(MiniAppBaseContainerActivity miniAppBaseContainerActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(miniAppBaseContainerActivity.getClass().getSimpleName());
        }
        miniAppBaseContainerActivity.com_tt_miniapp_container_MiniAppBaseContainerActivity__onActivityResult$___twin___(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void doCreate(Bundle bundle, final MiniAppContext appContext, SchemaInfo schemaEntity, LaunchData launchData, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        BdpAppContextLogger log = appContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreate this=");
        sb.append(appContext);
        sb.append(", launchId=");
        sb.append(launchData.routeId);
        sb.append(" savedInstanceState=");
        sb.append(bundle);
        sb.append(" isRecreate=");
        sb.append(launchData.getFromHistory());
        sb.append(" restart=");
        sb.append(z);
        sb.append(" intent.flags=");
        sb.append(getIntent().getFlags());
        sb.append(" launchExtra=");
        sb.append(launchData.bundleData.toBundle());
        sb.append(" schema=");
        sb.append(schemaEntity);
        log.i("MiniAppBaseContainerActivity", StringBuilderCache.release(sb));
        ((PageTimeline) appContext.getService(PageTimeline.class)).containerCreateBegin(launchData.routeId);
        LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(schemaEntity.getAppId());
        if (bindLaunchInfo == 0) {
            appContext.getLog().e("MiniAppBaseContainerActivity", "#onCreate launchInfo == null");
        } else {
            bindLaunchInfo.bindActivity(getClass());
        }
        this.mAppContext = appContext;
        MiniAppViewService miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class);
        String appId = schemaEntity.getAppId();
        Intrinsics.checkNotNullParameter(appId, "appId");
        BaseContainerAppStatusListener baseContainerAppStatusListener = new BaseContainerAppStatusListener(new MiniAppStatusListenerStub(appId), new WeakReference(this));
        boolean hasBoundActivity = miniAppViewService.getHasBoundActivity();
        miniAppViewService.bindActivity(this, baseContainerAppStatusListener);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, onCreateContentView(appContext), new ViewGroup.LayoutParams(-1, -1));
        getMStatusBar().setup(true);
        getMStatusBar().setUseLightStatusBarInternal(true);
        if (WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation(this)) {
            if (!BdpLargeScreenConfig.INSTANCE.getLargeScreenConfigFollowHost()) {
                i = 13;
            } else {
                i = 3;
            }
        } else {
            i = 1;
        }
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        UIUtils.setActivityOrientation(miniAppLaunchConfig, this, i);
        this.mSavedScreenOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this);
        overrideActivityInAnimation(false, false);
        final boolean zIsLaunchWithFloatStyle = miniAppLaunchConfig.isLaunchWithFloatStyle();
        if (HomePageSlideABHelper.INSTANCE.getEnableHomePageSlide()) {
            MiniAppView contextContentView = getContextContentView();
            if (contextContentView != null) {
                contextContentView.resetHomePageDragStatus();
            }
            MiniAppView contextContentView2 = getContextContentView();
            if (contextContentView2 != null) {
                contextContentView2.setDragListener(new ViewWindowSlideLayout.OnDragListener() { // from class: com.tt.miniapp.container.MiniAppBaseContainerActivity.doCreate.1
                    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
                    public void onFirstTriggerDrag() {
                        if (this.useTransparentConvert()) {
                            this.convertToTranslucent();
                        }
                    }

                    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
                    public void onScrollStart() {
                        if (zIsLaunchWithFloatStyle) {
                            ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().setEnableLift(false);
                        }
                        LiveCastController.OnBeforeBackgroundListener mLiveCastBackgroundListener = this.getMLiveCastBackgroundListener();
                        if (mLiveCastBackgroundListener != null) {
                            String appId2 = appContext.getAppInfo().getAppId();
                            if (appId2 == null) {
                                appId2 = "";
                            }
                            mLiveCastBackgroundListener.onSlideScrollStart(appId2);
                        }
                        ((RevisitGuideService) appContext.getService(RevisitGuideService.class)).preSaveSnapshotBitmap();
                    }

                    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
                    public void onScrollFinish(boolean z2) {
                        if (zIsLaunchWithFloatStyle) {
                            ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().setEnableLift(true);
                        }
                        String str = "";
                        if (z2) {
                            ((AlertBeforeUnloadConfigService) appContext.getService(AlertBeforeUnloadConfigService.class)).clearDialogBeforeUnloadConfig();
                            ((ExitReasonService) appContext.getService(ExitReasonService.class)).setExitReason(ExitReason.SLIDE, "");
                            this.moveBackOrFinish(3);
                        }
                        LiveCastController.OnBeforeBackgroundListener mLiveCastBackgroundListener = this.getMLiveCastBackgroundListener();
                        if (mLiveCastBackgroundListener != null) {
                            String appId2 = appContext.getAppInfo().getAppId();
                            if (appId2 != null) {
                                str = appId2;
                            }
                            mLiveCastBackgroundListener.onSlideScrollEnd(str, z2);
                        }
                        if (!z2) {
                            ((RevisitGuideService) appContext.getService(RevisitGuideService.class)).clearSnapshotBitmap();
                        }
                    }
                });
            }
            if (useTransparentConvert() && TranslucentHelper.INSTANCE.getNeedToSetElevation()) {
                getWindow().setElevation(com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(this, 1.0f));
            }
            SystemEventCapture.INSTANCE.addSystemEventListener(this);
            if (launchFromDesktop(schemaEntity)) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("MiniAppBaseContainerActivity", "launch from desktop, disable home page slide");
                }
                MiniAppView contextContentView3 = getContextContentView();
                if (contextContentView3 != null) {
                    contextContentView3.disableHomePageSlide();
                }
            }
        }
        if (hasBoundActivity) {
            appContext.getLog().i("MiniAppBaseContainerActivity", "#onCreate hasBoundActivity == true");
            dispatchHotLaunch(schemaEntity, launchData, "onCreate");
        } else {
            appContext.getLog().i("MiniAppBaseContainerActivity", "#onCreate hasBoundActivity == false");
            miniAppViewService.startLaunch(schemaEntity, launchData);
        }
        ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getBdpAppView().onCreate();
        FrameMetricsHelper.INSTANCE.start(this, appContext);
        ((PageTimeline) appContext.getService(PageTimeline.class)).containerCreateEnd(launchData.routeId);
    }
}
