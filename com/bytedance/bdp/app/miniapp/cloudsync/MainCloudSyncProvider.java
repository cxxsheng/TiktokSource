package com.bytedance.bdp.app.miniapp.cloudsync;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MainCloudSyncProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainCloudSyncProvider extends IpcInterface {
    void request(int i, String str, boolean z, int i2);
}
