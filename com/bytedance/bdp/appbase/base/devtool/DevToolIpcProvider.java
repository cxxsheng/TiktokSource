package com.bytedance.bdp.appbase.base.devtool;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;

@RemoteInterface(implementClass = DevToolIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface DevToolIpcProvider extends IpcInterface {
    @SyncIpc
    BdpDevToolService.DevEnvEntity getDevEnvEntity();
}
