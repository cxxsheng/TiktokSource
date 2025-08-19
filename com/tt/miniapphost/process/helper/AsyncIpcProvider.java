package com.tt.miniapphost.process.helper;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = AsyncIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface AsyncIpcProvider extends IpcInterface {
    void asyncChildToHostIpcHandler(int i, boolean z, Bundle bundle);

    void asyncHostToChildIpcHandler(int i, boolean z, Bundle bundle);
}
