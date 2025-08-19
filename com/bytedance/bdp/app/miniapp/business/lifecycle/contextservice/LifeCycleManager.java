package com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice;

import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.debug.PerformanceService;

/* loaded from: classes4.dex */
public class LifeCycleManager extends ContextService<MiniAppContext> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void notifyAppInfoInited() {
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).onAppInfoInited();
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onAppInfoInited();
    }

    public void notifyAppCreate() {
        ((AppbrandBroadcastService) getAppContext().getService(AppbrandBroadcastService.class)).onAppCreate();
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onAppCreate();
        ((DeviceInfoService) getAppContext().getService(DeviceInfoService.class)).onAppCreate();
    }

    public LifeCycleManager(MiniAppContext miniAppContext) {
        super(miniAppContext);
    }
}
