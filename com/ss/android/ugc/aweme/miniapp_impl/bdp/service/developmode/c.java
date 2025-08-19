package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode;

import Y.ARunnableS9S0210000_35;
import android.app.Application;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;

/* loaded from: classes30.dex */
public final class c implements BdpDevelopModeService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService
    public final boolean initDevelopModeAppMonitor(Application application) {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService
    public final boolean isDevelopMode() {
        return ((IOpenPlatformDevelopModeService) ServiceManagerExt.LIZIZ(IOpenPlatformDevelopModeService.class)).isDevelopMode();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService
    public final void getDevelopAppList(BdpDevelopModeService.OnGetAppListListener onGetAppListListener, boolean z) {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS9S0210000_35((DevelopModeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(DevelopModeIpcProvider.class), z, onGetAppListListener, 0));
    }
}
