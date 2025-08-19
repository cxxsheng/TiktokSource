package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = BdpBulletIpcProviderImpl.class)
/* loaded from: classes19.dex */
public interface BdpBulletIpcProvider extends IpcInterface {
    void onBulletCardActivityDestroy(String str, int i);

    void onReceiveBulletEvent(String str, String str2, String str3, String str4);
}
