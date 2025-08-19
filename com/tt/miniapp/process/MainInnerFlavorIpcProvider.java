package com.tt.miniapp.process;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;

@RemoteInterface(implementClass = MainInnerFlavorIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface MainInnerFlavorIpcProvider extends IpcInterface {
    @SyncIpc
    BdpLocation getHostLocation();
}
