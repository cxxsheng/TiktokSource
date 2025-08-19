package com.bytedance.minigame.merge.app.miniapp.business.lifecycle.contextservice;

import X.C484290IsC;
import X.C484670Iso;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.minigame.merge.miniapp.debug.DebugManager;
import com.minigame.merge.miniapp.launchschedule.UrgentUITaskExecutor;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;

/* loaded from: classes4.dex */
public class LifeCycleManager extends ContextService<C484670Iso> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void notifyAppInfoInited() {
        ((DebugManager) getAppContext().getService(DebugManager.class)).onAppInfoInited();
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).onAppInfoInited();
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onAppInfoInited();
    }

    public void notifyAppCreate() {
        ((AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class)).onAppCreate();
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).onAppCreated();
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onAppCreate();
        ((UrgentUITaskExecutor) getAppContext().getService(UrgentUITaskExecutor.class)).onAppCreated();
        ((DeviceInfoService) getAppContext().getService(DeviceInfoService.class)).onAppCreate();
        ShortcutService shortcutService = (ShortcutService) getAppContext().getService(ShortcutService.class);
        if (shortcutService.isSupported() && shortcutService.getProcessEventBridge() == null) {
            if (C484290IsC.LIZ == null) {
                synchronized (C484290IsC.class) {
                    if (C484290IsC.LIZ == null) {
                        C484290IsC.LIZ = new C484290IsC();
                    }
                }
            }
            shortcutService.setProcessEventBridge(C484290IsC.LIZ);
        }
    }

    public LifeCycleManager(C484670Iso c484670Iso) {
        super(c484670Iso);
    }
}
