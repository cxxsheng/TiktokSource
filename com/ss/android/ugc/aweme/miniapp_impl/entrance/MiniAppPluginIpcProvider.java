package com.ss.android.ugc.aweme.miniapp_impl.entrance;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MiniappPluginIpcProviderImpl.class)
/* loaded from: classes19.dex */
public interface MiniAppPluginIpcProvider extends IpcInterface {
    void installPluginOnMainProcess(String str, boolean z, @Callback IpcBaseCallback<Boolean> ipcBaseCallback);
}
