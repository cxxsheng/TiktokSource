package com.bytedance.bdp.appbase.base.info;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;

/* loaded from: classes4.dex */
public class CallHostInfoImpl implements ICallHostInfo {
    @Override // com.bytedance.bdp.appbase.base.info.ICallHostInfo
    public String getInstallId() {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getInstallId();
    }

    @Override // com.bytedance.bdp.appbase.base.info.ICallHostInfo
    public String getDeviceId(String str) {
        return ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId(str);
    }
}
