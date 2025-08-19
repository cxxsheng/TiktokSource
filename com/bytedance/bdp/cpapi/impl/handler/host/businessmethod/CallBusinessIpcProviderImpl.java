package com.bytedance.bdp.cpapi.impl.handler.host.businessmethod;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallBusinessIpcProviderImpl implements CallBusinessIpcProvider {
    @Override // com.bytedance.bdp.cpapi.impl.handler.host.businessmethod.CallBusinessIpcProvider
    public IHostBusinessMethodExecutor.BusinessMethodResult executeBusinessMethodSync(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).syncExecuteBusinessMethod(eventName, jSONObject);
    }

    @Override // com.bytedance.bdp.cpapi.impl.handler.host.businessmethod.CallBusinessIpcProvider
    public void executeBusinessMethod(String eventName, JSONObject jSONObject, final IpcBaseCallback<IHostBusinessMethodExecutor.BusinessMethodResult> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).asyncExecuteBusinessMethod(eventName, jSONObject, new IHostBusinessMethodExecutor.IHostBusinessMethodCallback() { // from class: X.1C92
            @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor.IHostBusinessMethodCallback
            public final void onResponse(IHostBusinessMethodExecutor.BusinessMethodResult businessMethodResult) {
                IpcBaseCallback<IHostBusinessMethodExecutor.BusinessMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, businessMethodResult);
                }
            }
        });
    }
}
