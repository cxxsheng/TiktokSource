package com.tt.miniapp.debug;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = PushDebugServiceImpl.class)
/* loaded from: classes4.dex */
public interface PushDebugService extends IpcInterface {
    @SyncIpc
    boolean filesChanged(String str, String[] strArr);
}
