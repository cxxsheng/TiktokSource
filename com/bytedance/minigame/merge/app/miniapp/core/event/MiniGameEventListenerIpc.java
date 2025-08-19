package com.bytedance.minigame.merge.app.miniapp.core.event;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = MiniGameEventListenerIpcImpl.class)
/* loaded from: classes4.dex */
public interface MiniGameEventListenerIpc extends IpcInterface {
    @SyncIpc
    Bundle dispatchEvent(String str, String str2, Bundle bundle);
}
