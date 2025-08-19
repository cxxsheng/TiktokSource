package com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice;

import X.C0J50;
import X.C0J9U;
import X.C2364481HaN;
import X.C485620IuL;
import X.C486560Ivr;
import X.C486620Ivx;
import X.C486640Ivz;
import X.C486700Iw5;
import X.InterfaceC486600Ivv;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.listener.ActivityAttachListener;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.storage.StorageEventHelper;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.memory.ResidentMemoryManager;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MiniAppStatusService extends ContextService<BdpAppContext> implements InterfaceC486600Ivv {
    public boolean isOpenedSchema;
    public final List<ActivityAttachListener> mActivityAttachListenerList;
    public ArrayMap<String, Boolean> mCurrentPageHideRestartMenuArrayMap;
    public ArrayMap<String, Boolean> mCurrentPageHideShareMenuArrayMap;
    public final C486620Ivx mForeBackgroundManager;
    public FragmentActivity mMiniAppActivity;
    public C0J50 mMiniAppContainerView;
    public MiniAppLaunchConfig mMiniAppLaunchConfig;
    public Long mStartUpTimeMs;
    public String mStopReason;
    public VolumeCtrlInterface volumeCtrlInterface;

    public String getCurrentWebViewUrl() {
        return null;
    }

    @Override // X.InterfaceC486600Ivv
    public void onAlive(boolean z) {
    }

    public void onError(String str) {
    }

    public FragmentActivity getCurrentActivity() {
        return this.mMiniAppActivity;
    }

    public ArrayMap<String, Boolean> getCurrentPageHideRestartMenuArrayMap() {
        return this.mCurrentPageHideRestartMenuArrayMap;
    }

    public ArrayMap<String, Boolean> getCurrentPageHideShareMenuArrayMap() {
        return this.mCurrentPageHideShareMenuArrayMap;
    }

    public C486620Ivx getForeBackgroundManager() {
        return this.mForeBackgroundManager;
    }

    public C0J50 getMiniAppContainerView() {
        return this.mMiniAppContainerView;
    }

    public MiniAppLaunchConfig getMiniAppLaunchConfig() {
        return this.mMiniAppLaunchConfig;
    }

    public Long getStartUpTimeMs() {
        return this.mStartUpTimeMs;
    }

    public String getStopReason() {
        return this.mStopReason;
    }

    public VolumeCtrlInterface getVolumeCtrlInterface() {
        return this.volumeCtrlInterface;
    }

    public boolean isOpenedSchema() {
        return this.isOpenedSchema;
    }

    public boolean isFloatState() {
        if (this.mMiniAppContainerView == null) {
            return false;
        }
        return !r0.i;
    }

    public void finish() {
        C486620Ivx c486620Ivx = this.mForeBackgroundManager;
        ((CopyOnWriteArrayList) c486620Ivx.LJI).clear();
        BdpPool.cancelRunnable(c486620Ivx.LJII);
        BdpPool.cancelRunnable(c486620Ivx.LJIIIIZZ);
    }

    public void onCreate() {
        ((LifeCycleManager) getAppContext().getService(LifeCycleManager.class)).notifyAppCreate();
        AppBrandLogger.d("MiniAppStatusService", "--------onCreate---- ");
        HostAppInfoUtil.getHostApplication().registerActivityLifecycleCallbacks(new AppbrandActivityLifeCycleCallback(this));
        C486560Ivr.LIZ.LIZ(this);
        MiniAppSettingsHelper.INSTANCE.checkSettingsVersion(getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mActivityAttachListenerList.clear();
        C486560Ivr.LIZ.LIZIZ(this);
        String appId = getAppContext().getAppInfo().getAppId();
        for (C2364481HaN c2364481HaN : C486700Iw5.LIZ.keySet()) {
            if (appId != null) {
                c2364481HaN.getClass();
                if (Intrinsics.areEqual(appId, (Object) null)) {
                    C486700Iw5.LIZ.remove(c2364481HaN);
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC486600Ivv
    public void onDied() {
        if (getAppContext().getCurrentActivity() == null) {
            AppBrandLogger.i("MiniAppStatusService", "killCurrentPreloadProcessWhenHostProcessDied");
            ProcessUtils.killCurrentMiniAppProcess();
        } else {
            C486640Ivz.LIZIZ(getAppContext(), "mp_special_error", "host process died", null);
        }
    }

    public void onHide() {
        Activity currentActivity;
        AppBrandLogger.d("MiniAppStatusService", "onHide");
        final C486620Ivx c486620Ivx = this.mForeBackgroundManager;
        c486620Ivx.getClass();
        AppBrandLogger.i("ForeBackgroundManager", "onBackground");
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(c486620Ivx.LIZ.getAppInfo().getAppId());
        if (launchInfoLJIIIIZZ != null) {
            launchInfoLJIIIIZZ.setForeBackground(false);
        }
        c486620Ivx.LIZIZ = false;
        c486620Ivx.LIZJ = false;
        c486620Ivx.LJ = System.currentTimeMillis();
        BdpAppContext bdpAppContext = c486620Ivx.LIZ;
        if (bdpAppContext != null && (currentActivity = bdpAppContext.getCurrentActivity()) != null && ((currentActivity.getFragmentManager().findFragmentById(0) instanceof BdpActivityResultRequest.OnActivityResultFragment) || ((FeedDirectPlayCardService) c486620Ivx.LIZ.getService(FeedDirectPlayCardService.class)).interceptLifecycle())) {
            AppBrandLogger.i("ForeBackgroundManager", "pauseBackgroundOverLimit for startActivityForResult");
            c486620Ivx.LIZ();
        }
        if (!c486620Ivx.LIZLLL) {
            BdpPool.postMain(5000L, c486620Ivx.LJII);
            BdpPool.postMain(ResidentMemoryManager.INSTANCE.getMiniGameKillTimeThreshold(), c486620Ivx.LJIIIIZZ);
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(c486620Ivx.LJFF);
        builder.onOWN();
        builder.runnable(new Runnable() { // from class: X.0Iw0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c486620Ivx) {
                    AppBrandLogger.i("ForeBackgroundManager", "notifyOnBackground");
                    Iterator it = ((CopyOnWriteArrayList) c486620Ivx.LJI).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC486690Iw4) it.next()).onBackground();
                    }
                    if (!TextUtils.isEmpty(c486620Ivx.LIZ.getAppInfo().getAppId())) {
                        ((MiniAppSecrecyService) c486620Ivx.LIZ.getService(MiniAppSecrecyService.class)).onBackground();
                    }
                }
            }
        });
        builder.build().start();
        if (!((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppEnterBackground();
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).audioInterruptionBegin();
        }
        StorageEventHelper.reportDiskOccupy(getAppContext().getApplicationContext(), "micro_game");
    }

    public void onShow() {
        final C486620Ivx c486620Ivx = this.mForeBackgroundManager;
        c486620Ivx.getClass();
        AppBrandLogger.i("ForeBackgroundManager", "onForeground");
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(c486620Ivx.LIZ.getAppInfo().getAppId());
        if (launchInfoLJIIIIZZ != null) {
            launchInfoLJIIIIZZ.setForeBackground(true);
        }
        c486620Ivx.LIZIZ = true;
        c486620Ivx.LIZJ = false;
        c486620Ivx.LJ = -1L;
        c486620Ivx.LIZLLL = false;
        BdpPool.cancelRunnable(c486620Ivx.LJII);
        BdpPool.cancelRunnable(c486620Ivx.LJIIIIZZ);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(c486620Ivx.LJFF);
        builder.onOWN();
        builder.runnable(new Runnable() { // from class: X.0Iw3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c486620Ivx) {
                    AppBrandLogger.i("ForeBackgroundManager", "notifyOnForeground");
                    Iterator it = ((CopyOnWriteArrayList) c486620Ivx.LJI).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC486690Iw4) it.next()).onForeground();
                    }
                }
            }
        });
        builder.build().start();
        getAppContext().getService(IGameModuleManagerService.class);
        AppBrandLogger.d("MiniAppStatusService", "onShow");
        this.isOpenedSchema = false;
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppEnterForeground();
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).audioInterruptionEnd();
    }

    public static class AppbrandActivityLifeCycleCallback implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        public AppbrandActivityLifeCycleCallback(MiniAppStatusService miniAppStatusService) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AppBrandLogger.d("MiniAppStatusService", "onActivityStopped");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AppBrandLogger.d("MiniAppStatusService", "onActivityPaused");
            C485620IuL.LIZ(activity, "onPause");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            C485620IuL.LIZ(activity, "onResume");
            AppBrandLogger.d("MiniAppStatusService", "onActivityResumed");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C485620IuL.LIZ(activity, "onCreate");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AppBrandLogger.d("MiniAppStatusService", "onActivitySaveInstanceState");
        }
    }

    public void setCurrentPageHideShareMenuArrayMap(ArrayMap<String, Boolean> arrayMap) {
        this.mCurrentPageHideShareMenuArrayMap = arrayMap;
    }

    public void setOpenedSchema(boolean z) {
        this.isOpenedSchema = z;
    }

    public void setStopReason(String str) {
        this.mStopReason = str;
    }

    public void setVolumeCtrlInterface(VolumeCtrlInterface volumeCtrlInterface) {
        this.volumeCtrlInterface = volumeCtrlInterface;
    }

    public void registerActivityAttachListener(ActivityAttachListener activityAttachListener) {
        this.mActivityAttachListenerList.add(activityAttachListener);
    }

    public void unregisterActivityResultHandler(ActivityAttachListener activityAttachListener) {
        this.mActivityAttachListenerList.remove(activityAttachListener);
    }

    public void setMiniAppContainerView(C0J50 c0j50) {
        this.mMiniAppContainerView = c0j50;
        c0j50.LJ(getAppContext(), this.mMiniAppLaunchConfig);
    }

    public MiniAppStatusService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mCurrentPageHideShareMenuArrayMap = new ArrayMap<>();
        this.mCurrentPageHideRestartMenuArrayMap = new ArrayMap<>();
        this.mMiniAppContainerView = null;
        this.mMiniAppLaunchConfig = MiniAppLaunchConfig.DEFAULT;
        this.mActivityAttachListenerList = new CopyOnWriteArrayList();
        this.mStopReason = "";
        this.mForeBackgroundManager = new C486620Ivx(bdpAppContext);
    }

    public void setCurrentActivity(FragmentActivity fragmentActivity) {
        this.mMiniAppActivity = fragmentActivity;
        ((MenuDialogService) getAppContext().getService(MenuDialogService.class)).notifyActivityChanged();
        Iterator<ActivityAttachListener> it = this.mActivityAttachListenerList.iterator();
        while (it.hasNext()) {
            it.next().onActivityAttach(fragmentActivity);
        }
    }

    public void setMiniAppLaunchConfig(MiniAppLaunchConfig miniAppLaunchConfig) {
        this.mMiniAppLaunchConfig = miniAppLaunchConfig;
        ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).setCurrentXScreen(miniAppLaunchConfig.isLaunchWithFloatStyle());
        if (TextUtils.equals(getAppContext().getAppInfo().getAppId(), "tt8c3dfa801305686d")) {
            this.mMiniAppLaunchConfig.setShowLoading(false);
        }
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (MiniAppStatusService.this.isFloatState()) {
                    ((LaunchScheduler) MiniAppStatusService.this.getAppContext().getService(LaunchScheduler.class)).enableContainerDrag(false);
                }
                MiniAppStatusService miniAppStatusService = MiniAppStatusService.this;
                C0J50 c0j50 = miniAppStatusService.mMiniAppContainerView;
                if (c0j50 != null) {
                    c0j50.LJ(miniAppStatusService.getAppContext(), MiniAppStatusService.this.mMiniAppLaunchConfig);
                }
            }
        }, true);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START && this.mStartUpTimeMs == null) {
            this.mStartUpTimeMs = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
