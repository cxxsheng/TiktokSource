package com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = BdpBulletIpcProviderImpl.class)
/* loaded from: classes26.dex */
public interface BdpBulletIpcProvider extends IpcInterface {
    void preload(String str);
}
