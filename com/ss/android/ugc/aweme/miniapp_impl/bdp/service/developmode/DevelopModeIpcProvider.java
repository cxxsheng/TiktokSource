package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = DevelopModeIpcProviderImpl.class)
/* loaded from: classes19.dex */
public interface DevelopModeIpcProvider extends IpcInterface {
    void getDevelopAppList(boolean z, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
