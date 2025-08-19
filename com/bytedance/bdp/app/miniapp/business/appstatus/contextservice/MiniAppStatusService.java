package com.bytedance.bdp.app.miniapp.business.appstatus.contextservice;

import X.C484630Isk;
import X.C484720Ist;
import X.InterfaceC484640Isl;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.PageCustomModel;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.webview.NativeWebView;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.process.ServiceBindManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.view.IMiniAppContainerView;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapphost.process.HostProcessBridge;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public class MiniAppStatusService extends ContextService<BdpAppContext> implements ServiceBindManager.HostProcessLifeListener {
    public boolean a;
    public Long b;
    public WeakReference<FragmentActivity> c;
    public C484720Ist d;
    public final List<InterfaceC484640Isl> e;
    public boolean f;
    public final ConcurrentHashMap<String, PageCustomModel> g;
    public String h;
    public IMiniAppContainerView mMiniAppContainerView;
    public MiniAppLaunchConfig mMiniAppLaunchConfig;

    public void finish() {
    }

    @Override // com.tt.miniapp.process.ServiceBindManager.HostProcessLifeListener
    public void onAlive(boolean z) {
    }

    @Override // com.tt.miniapp.process.ServiceBindManager.HostProcessLifeListener
    public void onDied() {
    }

    public void onError(String str) {
    }

    public IMiniAppContainerView getMiniAppContainerView() {
        return this.mMiniAppContainerView;
    }

    public MiniAppLaunchConfig getMiniAppLaunchConfig() {
        return this.mMiniAppLaunchConfig;
    }

    public Long getStartUpTimeMs() {
        return this.b;
    }

    public String getStopReason() {
        return this.h;
    }

    public boolean isFloatState() {
        return this.f;
    }

    public boolean isOpenedSchema() {
        return this.a;
    }

    public FragmentActivity getCurrentActivity() {
        WeakReference<FragmentActivity> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public String getCurPage() {
        getAppContext().getAppInfo();
        String currentPageUrl = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusService", "currentPage:", currentPageUrl);
        }
        if (TextUtils.isEmpty(currentPageUrl)) {
            return CharacterUtils.empty();
        }
        return currentPageUrl;
    }

    public WebView getCurrentWebView() {
        NativeNestWebView nativeNestWebViewLIZ;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (nativeNestWebViewLIZ = C484630Isk.LIZ(topNormalViewWindow.getCurrentPage())) != null) {
            return nativeNestWebViewLIZ.getWebView();
        }
        return null;
    }

    public int getCurrentWebViewId() {
        NativeNestWebView nativeNestWebViewLIZ;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (nativeNestWebViewLIZ = C484630Isk.LIZ(topNormalViewWindow.getCurrentPage())) != null) {
            return nativeNestWebViewLIZ.getWebViewId();
        }
        return -1;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        ((CopyOnWriteArrayList) this.e).clear();
        ServiceBindManager.getInstance().unregisterHostProcessLifeListener(this);
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().unregisterActivityLifecycleCallbacks(this.d);
    }

    public void onHide() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusService", "onHide");
        }
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppEnterBackground();
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendAppEnterBackground(getAppContext());
    }

    public String getCurrentWebViewUrl() {
        NativeNestWebView nativeNestWebViewLIZ;
        BaseAppComponent firstComponentOfWebView;
        NativeWebView nativeWebView;
        WebView webView;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (nativeNestWebViewLIZ = C484630Isk.LIZ(topNormalViewWindow.getCurrentPage())) != null && (firstComponentOfWebView = ((NativeComponentService) getAppContext().getService(NativeComponentService.class)).getFirstComponentOfWebView("webHtml", nativeNestWebViewLIZ.getWebViewId())) != null && (firstComponentOfWebView.getView() instanceof NativeWebView) && (nativeWebView = (NativeWebView) firstComponentOfWebView.getView()) != null && (webView = nativeWebView.getWebView()) != null) {
            return webView.getUrl();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ist] */
    public void onCreate() {
        ((LifeCycleManager) getAppContext().getService(LifeCycleManager.class)).notifyAppCreate();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusService", "--------onCreate---- ");
        }
        this.d = new Application.ActivityLifecycleCallbacks(this) { // from class: X.0Ist
            public final WeakReference<MiniAppStatusService> a;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            {
                this.a = new WeakReference<>(this);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                MiniAppStatusService miniAppStatusService = this.a.get();
                if (miniAppStatusService != null) {
                    if (miniAppStatusService.getCurrentActivity() == activity || miniAppStatusService.getCurrentActivity() == null) {
                        miniAppStatusService.getAppContext().getService(MenuService.class).onDestroy();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                String appId;
                if (this.a.get() != null) {
                    appId = this.a.get().getAppContext().getAppInfo().getAppId();
                } else {
                    appId = "";
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppStatusService", "onActivityPaused");
                }
                HostProcessBridge.callHostLifecycleAction(activity, appId, "onPause");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                String appId;
                if (this.a.get() != null) {
                    appId = this.a.get().getAppContext().getAppInfo().getAppId();
                } else {
                    appId = "";
                }
                HostProcessBridge.callHostLifecycleAction(activity, appId, "onResume");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppStatusService", "onActivityResumed");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                String appId;
                if (this.a.get() != null) {
                    appId = this.a.get().getAppContext().getAppInfo().getAppId();
                } else {
                    appId = "";
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppStatusService", "onActivityStopped");
                }
                HostProcessBridge.callHostLifecycleAction(activity, appId, "onStop");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("MiniAppStatusService", "onActivitySaveInstanceState");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                String appId;
                if (this.a.get() != null) {
                    appId = this.a.get().getAppContext().getAppInfo().getAppId();
                } else {
                    appId = "";
                }
                HostProcessBridge.callHostLifecycleAction(activity, appId, "onCreate");
            }
        };
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().registerActivityLifecycleCallbacks(this.d);
        ServiceBindManager.getInstance().registerHostProcessLifeListener(this);
        MiniAppSettingsHelper.INSTANCE.checkSettingsVersion(getAppContext());
    }

    public void onShow() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppStatusService", "onShow");
        }
        this.a = false;
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendAppEnterForeground();
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendAppEnterForeground(getAppContext(), getAppContext().getAppInfo().getSchemeInfo());
    }

    public void setFloatState(boolean z) {
        this.f = z;
    }

    public void setOpenedSchema(boolean z) {
        this.a = z;
    }

    public void setStopReason(String str) {
        this.h = str;
    }

    public void registerActivityAttachListener(InterfaceC484640Isl interfaceC484640Isl) {
        ((CopyOnWriteArrayList) this.e).add(interfaceC484640Isl);
    }

    public void unregisterActivityResultHandler(InterfaceC484640Isl interfaceC484640Isl) {
        ((CopyOnWriteArrayList) this.e).remove(interfaceC484640Isl);
    }

    public PageCustomModel getPageModal(String str) {
        return this.g.get(str);
    }

    public void setMiniAppContainerView(IMiniAppContainerView iMiniAppContainerView) {
        this.mMiniAppContainerView = iMiniAppContainerView;
        iMiniAppContainerView.configStyle(getAppContext(), this.mMiniAppLaunchConfig);
    }

    public void setMiniAppLaunchConfig(MiniAppLaunchConfig miniAppLaunchConfig) {
        this.mMiniAppLaunchConfig = miniAppLaunchConfig;
        ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0Isj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isFloatState()) {
                    ((LaunchScheduler) this.a.getAppContext().getService(LaunchScheduler.class)).enableContainerDrag(false, false);
                }
                MiniAppStatusService miniAppStatusService = this.a;
                IMiniAppContainerView iMiniAppContainerView = miniAppStatusService.mMiniAppContainerView;
                if (iMiniAppContainerView != null) {
                    iMiniAppContainerView.configStyle(miniAppStatusService.getAppContext(), this.a.mMiniAppLaunchConfig);
                }
            }
        });
    }

    public MiniAppStatusService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mMiniAppLaunchConfig = MiniAppLaunchConfig.DEFAULT;
        this.e = new CopyOnWriteArrayList();
        this.f = false;
        this.g = new ConcurrentHashMap<>();
        this.h = "";
    }

    public void setCurrentActivity(FragmentActivity fragmentActivity) {
        this.c = new WeakReference<>(fragmentActivity);
        if (fragmentActivity != null) {
            Iterator it = ((CopyOnWriteArrayList) this.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC484640Isl) it.next()).onActivityAttach(fragmentActivity);
            }
        }
    }

    public void setPageModel(String str, PageCustomModel pageCustomModel) {
        this.g.put(str, pageCustomModel);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START && this.b == null) {
            this.b = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
