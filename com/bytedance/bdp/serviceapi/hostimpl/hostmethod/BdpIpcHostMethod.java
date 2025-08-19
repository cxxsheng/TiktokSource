package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class BdpIpcHostMethod extends BdpHostMethod {
    public BdpIpcHostMethod(String str) {
        super(str);
    }

    public BdpHostMethodResult callSync(JSONObject jSONObject) {
        return buildOverrideCallSync();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final BdpHostMethodResult callSync(BdpHostMethodParams bdpHostMethodParams) {
        if (!ProcessUtil.isMainProcess(bdpHostMethodParams.getActivity())) {
            return ((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).callHostMethodInMainProcessSync(getMethodName(), bdpHostMethodParams.getParams());
        }
        return callSync(bdpHostMethodParams.getParams());
    }

    public void callAsync(JSONObject jSONObject, BdpHostMethodCallback bdpHostMethodCallback) {
        bdpHostMethodCallback.onResponse(buildOverrideCallAsync());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams bdpHostMethodParams, BdpHostMethodCallback bdpHostMethodCallback) {
        if (!ProcessUtil.isMainProcess(bdpHostMethodParams.getActivity())) {
            ((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).callHostMethodInMainProcessAsync(getMethodName(), bdpHostMethodParams.getParams(), bdpHostMethodCallback);
        } else {
            callAsync(bdpHostMethodParams.getParams(), bdpHostMethodCallback);
        }
    }
}
