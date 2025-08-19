package com.ss.android.ugc.aweme.minigame.merge.bdp.ipc;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = DyliteHostIpcProviderImpl.class)
/* loaded from: classes19.dex */
public interface DyliteHostIpcProvider extends IpcInterface {
    @SyncIpc
    String getExtendParams();

    @SyncIpc
    String invokeLuckyCatMethod(String str);
}
