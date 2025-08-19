package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import org.json.JSONObject;

@RemoteInterface(implementClass = ReflectIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface ReflectIpcProvider extends IpcInterface {
    @SyncIpc
    BdpDevToolService.ReflectResult reflectInMainProcess(JSONObject jSONObject);
}
