package com.minigame.merge.miniapphost.process;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = InteractHostProcessProviderImpl.class)
/* loaded from: classes4.dex */
public interface InteractHostProcessProvider extends IpcInterface {
    @SyncIpc
    String getPlatformSession(String str);

    @SyncIpc
    Long getPlatformSessionExpiredTime(String str);

    @SyncIpc
    String getSidJson(String str);

    @SyncIpc
    Bundle getUserInfo(String str);

    void savePlatformSession(String str, String str2, long j);

    void saveSidJson(String str, String str2);
}
