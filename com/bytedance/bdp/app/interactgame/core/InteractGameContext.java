package com.bytedance.bdp.app.interactgame.core;

import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import com.bytedance.aweme.open.commonbasic.BdpMgModuleService;
import com.bytedance.aweme.open.commonbasic.IModuleService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.miniapp.module.CommonBasicModule;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.module.BdpInfrastructureModule;
import com.bytedance.bdp.appbase.module.CommonCpApiModule;
import com.bytedance.bdp.appbase.module.EcoCoreMiscModule;
import com.bytedance.bdp.appbase.module.ExtModule;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.open.common.cpapi.CommonApiModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractGameContext extends BdpAppContext {
    public final AppInfo a;

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final IAppInfo getAppInfo() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final Activity getCurrentActivity() {
        try {
            return ((InteractViewService) getService(InteractViewService.class)).getCurrentActivity();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.co.InteractGameContext", "gcuac", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void init() {
        ((AppbrandBroadcastService) getService(AppbrandBroadcastService.class)).onAppCreate();
        ((MpTimeLineReporterService) getService(MpTimeLineReporterService.class)).onAppCreate();
        ((DeviceInfoService) getService(DeviceInfoService.class)).onAppCreate();
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final List<AppBaseModule> getDependAppBaseModules() {
        ArrayList arrayList = new ArrayList();
        List<AppBaseModule> expandAppBaseModuleList = ((IModuleService) BdpManager.getInst().getService(IModuleService.class)).getExpandAppBaseModuleList();
        if (expandAppBaseModuleList != null) {
            arrayList.addAll(expandAppBaseModuleList);
        }
        arrayList.add(new InteractGameModule());
        List<AppBaseModule> miniGameExpandModuleList = ((BdpMgModuleService) BdpManager.getInst().getService(BdpMgModuleService.class)).getMiniGameExpandModuleList();
        List<AppBaseModule> miniAppExpandModuleList = ((IModuleService) BdpManager.getInst().getService(IModuleService.class)).getMiniAppExpandModuleList();
        if (miniGameExpandModuleList != null) {
            BdpLogger.i(getTAG(), "interact game dependency MiniGameModule");
            arrayList.addAll(miniGameExpandModuleList);
        } else if (miniAppExpandModuleList != null) {
            BdpLogger.i(getTAG(), "interact game dependency MiniAppModule/SE、EE");
            if (DebugUtil.DEBUG) {
                ToastUtils.INSTANCE.showToast(getApplicationContext(), "depend miniapp module", 1);
            }
            arrayList.addAll(miniAppExpandModuleList);
        }
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new AppBaseModule[]{new CommonCpApiModule(), new CommonBasicModule(), new CommonApiModule(), new ExtModule(), new EcoCoreMiscModule(), new BdpInfrastructureModule()}));
        return arrayList;
    }

    public InteractGameContext(Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.a = new AppInfo(getUniqueId());
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void finishApp(int i) {
        LaunchInfo launchInfoLIZLLL;
        if (isDestroyed()) {
            return;
        }
        String appId = this.a.getAppId();
        if (appId != null && (launchInfoLIZLLL = InteractLaunchInfoPool.LIZLLL(appId)) != null) {
            launchInfoLIZLLL.release();
        }
        ((InteractLaunchSchedulerService) getService(InteractLaunchSchedulerService.class)).tryFinishApp(i);
        super.finishApp(i);
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void setSchemaInfo(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        SchemaInfo schemeInfo = this.a.getSchemeInfo();
        this.a.setSchemeInfo(schemaInfo);
        if (schemeInfo == null) {
            setStartUpTimeMs(Long.valueOf(SystemClock.elapsedRealtime()));
            BdpPool.runOnMain(new Runnable() { // from class: X.0Ism
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iOrdinal = this.a.getLifecycle().getCurrentState().ordinal();
                    Lifecycle.Event event = Lifecycle.Event.ON_START;
                    if (iOrdinal < event.ordinal()) {
                        this.a.dispatchLifecycleEvent(event);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void preloadContext(String preloadId, String entryType, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        BdpPool.execute(BdpTask.TaskType.OWN, new ALambdaS842S0100000_11(this, 20));
    }
}
