package com.bytedance.bdp.appbase.base.devtool;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;

/* loaded from: classes4.dex */
public final class DevToolIpcProviderImpl implements DevToolIpcProvider {
    @Override // com.bytedance.bdp.appbase.base.devtool.DevToolIpcProvider
    public BdpDevToolService.DevEnvEntity getDevEnvEntity() {
        return ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).getDevEnvEntity();
    }
}
