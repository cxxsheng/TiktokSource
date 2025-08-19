package com.bytedance.minigame.merge.appbase.base.info;

/* loaded from: classes4.dex */
public class CallHostInfoImpl implements ICallHostInfo {
    @Override // com.bytedance.minigame.merge.appbase.base.info.ICallHostInfo
    public String getDeviceId() {
        return HostAppInfoUtil.getHostInfo().getDeviceId("");
    }

    @Override // com.bytedance.minigame.merge.appbase.base.info.ICallHostInfo
    public String getInstallId() {
        return HostAppInfoUtil.getHostInfo().getInstallId();
    }
}
