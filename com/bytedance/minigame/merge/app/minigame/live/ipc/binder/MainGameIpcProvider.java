package com.bytedance.minigame.merge.app.minigame.live.ipc.binder;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MainGameIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainGameIpcProvider extends IpcInterface {
    void canStartLive(@Callback IpcBaseCallback<Integer> ipcBaseCallback);

    void initHostEnv(@Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void jumpToGame(String str, String str2, String str3, String str4, String str5, boolean z, String str6, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);

    void startLiving(Bundle bundle, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);
}
