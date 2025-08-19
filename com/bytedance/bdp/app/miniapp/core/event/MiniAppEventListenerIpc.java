package com.bytedance.bdp.app.miniapp.core.event;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = MiniAppEventListenerIpcImpl.class)
/* loaded from: classes4.dex */
public interface MiniAppEventListenerIpc extends IpcInterface {
    @SyncIpc
    Bundle dispatchEvent(String str, String str2, Bundle bundle);
}
