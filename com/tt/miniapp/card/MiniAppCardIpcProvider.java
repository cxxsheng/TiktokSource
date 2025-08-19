package com.tt.miniapp.card;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.NotDispatched;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = MiniAppCardIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MiniAppCardIpcProvider extends IpcInterface {
    @NotDispatched
    void executeCommand(String str, String str2, Bundle bundle, @Callback IpcBaseCallback<Bundle> ipcBaseCallback);
}
