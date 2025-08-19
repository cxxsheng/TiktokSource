package com.bytedance.minigame.merge.appbase.base.info;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = CallHostInfoImpl.class)
/* loaded from: classes4.dex */
public interface ICallHostInfo extends IpcInterface {
    @Event
    @SyncIpc
    String getDeviceId();

    @SyncIpc
    String getInstallId();
}
