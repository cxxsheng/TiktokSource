package com.bytedance.bdp.cpapi.impl.handler.host.businessmethod;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import org.json.JSONObject;

@RemoteInterface(implementClass = CallBusinessIpcProviderImpl.class)
/* loaded from: classes43.dex */
public interface CallBusinessIpcProvider extends IpcInterface {
    void executeBusinessMethod(String str, JSONObject jSONObject, @Callback IpcBaseCallback<IHostBusinessMethodExecutor.BusinessMethodResult> ipcBaseCallback);

    @SyncIpc
    IHostBusinessMethodExecutor.BusinessMethodResult executeBusinessMethodSync(String str, JSONObject jSONObject);
}
