package com.tt.miniapp.video.strategy;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = VideoMainIpcProviderImpl.class)
/* loaded from: classes30.dex */
public interface VideoMainIpcProvider extends IpcInterface {
    @SyncIpc
    float getNetworkSpeed();
}
