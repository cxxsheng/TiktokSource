package com.tt.miniapp.base;

import android.app.Application;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.aweme.open.commonbasic.IModuleService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.business.MiniAppModule;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.app.miniapp.module.CommonBasicModule;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.module.BdpInfrastructureModule;
import com.bytedance.bdp.appbase.module.CommonCpApiModule;
import com.bytedance.bdp.appbase.module.EcoCoreMiscModule;
import com.bytedance.bdp.appbase.module.ExtModule;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.open.common.cpapi.CommonApiModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class MiniAppContext extends BdpAppContext {
    public final Application mApplicationContext;
    public volatile LifecycleRegistry mLifecycle;
    public final AppInfo mAppInfo = new AppInfo(getUniqueId());
    public SafeBundle launchExtraBundle = null;

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public void initServiceMap() {
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public AppInfo getAppInfo() {
        return this.mAppInfo;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public Application getApplicationContext() {
        return this.mApplicationContext;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public FragmentActivity getCurrentActivity() {
        return ((MiniAppStatusService) getService(MiniAppStatusService.class)).getCurrentActivity();
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public void init() {
        super.init();
        ((MiniAppStatusService) getService(MiniAppStatusService.class)).onCreate();
    }

    public FragmentActivity getCurrentNotFinishedActivity() {
        FragmentActivity currentActivity = getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            return currentActivity;
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext, androidx.lifecycle.LifecycleOwner
    public LifecycleRegistry getLifecycle() {
        Lifecycle lifecycle = super.getLifecycle();
        if (lifecycle instanceof LifecycleRegistry) {
            this.mLifecycle = (LifecycleRegistry) lifecycle;
        }
        if (this.mLifecycle == null) {
            synchronized (this) {
                if (this.mLifecycle == null) {
                    this.mLifecycle = new LifecycleRegistry(this);
                }
            }
        }
        return this.mLifecycle;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public List<AppBaseModule> getDependAppBaseModules() {
        ArrayList arrayList = new ArrayList();
        List<AppBaseModule> expandAppBaseModuleList = ((IModuleService) BdpManager.getInst().getService(IModuleService.class)).getExpandAppBaseModuleList();
        if (expandAppBaseModuleList != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add expand app base module, module size ");
            sb.append(expandAppBaseModuleList.size());
            BdpLogger.i("MiniAppContext", StringBuilderCache.release(sb));
            arrayList.addAll(expandAppBaseModuleList);
        } else {
            BdpLogger.i("MiniAppContext", "add expand app base module, module is null");
        }
        AppBaseModule miniAppExtensionModule = ((BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)).getMiniAppExtensionModule();
        if (miniAppExtensionModule != null) {
            arrayList.add(miniAppExtensionModule);
        }
        arrayList.addAll(Arrays.asList(new MiniAppModule(), new CommonCpApiModule(), new CommonBasicModule(), new ExtModule(), new EcoCoreMiscModule(), new BdpInfrastructureModule(), new CommonApiModule()));
        return arrayList;
    }

    public MiniAppContext(Application application) {
        this.mApplicationContext = application;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public void finishApp(int i) {
        if (isDestroyed()) {
            return;
        }
        String appId = getAppInfo().getAppId();
        if (appId != null) {
            LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(appId);
            if (bindLaunchInfo != null) {
                if (i != 5) {
                    bindLaunchInfo.release();
                } else {
                    bindLaunchInfo.releaseContextAndRestStatus();
                }
            }
            MiniAppEventBridge.INSTANCE.dispatchEventAsync(appId, "app_exit", null);
        }
        ((LaunchScheduler) getService(LaunchScheduler.class)).tryFinishApp(i, ExitReason.OTHERS, "finish all app context");
        super.finishApp(i);
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public void setSchemaInfo(SchemaInfo schemaInfo) {
        SchemaInfo schemeInfo = this.mAppInfo.getSchemeInfo();
        this.mAppInfo.setSchemeInfo(schemaInfo);
        if (schemeInfo == null) {
            setStartUpTimeMs(Long.valueOf(SystemClock.elapsedRealtime()));
            BdpPool.runOnMainQuickly(new Runnable() { // from class: com.tt.miniapp.base.MiniAppContext.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int iOrdinal = MiniAppContext.this.getLifecycle().getCurrentState().ordinal();
                    Lifecycle.Event event = Lifecycle.Event.ON_START;
                    if (iOrdinal < event.ordinal()) {
                        MiniAppContext.this.dispatchLifecycleEvent(event);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public void preloadContext(String str, String str2, ExtraParams extraParams) {
        ((PreloadManager) getService(PreloadManager.class)).preloadOnProcessInit(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), str, PreloadEntryType.Companion.from(str2), extraParams);
    }
}
