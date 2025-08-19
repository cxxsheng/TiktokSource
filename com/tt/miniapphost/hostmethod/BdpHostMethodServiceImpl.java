package com.tt.miniapphost.hostmethod;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.service.hostevent.HostEventService;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpHostMethodServiceImpl implements BdpHostMethodService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService
    public boolean shouldCheckPermissionBeforeCallHostMethod() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService
    public BdpHostMethodResult callHostMethodInMainProcessSync(String str, JSONObject jSONObject) {
        BdpHostMethodResult bdpHostMethodResultCallHostMethodInMainProcessSync;
        try {
            bdpHostMethodResultCallHostMethodInMainProcessSync = BdpHostMethodUtils.getIpcProvider().callHostMethodInMainProcessSync(str, jSONObject);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.hos4.bdp121", "calhosmetinmaiprsy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("BdpHostMethodServiceImpl", "callHostMethodInMainProcessSync ipc error", e);
        }
        if (bdpHostMethodResultCallHostMethodInMainProcessSync == null) {
            return BdpHostMethodUtils.buildIpcFailure();
        }
        return bdpHostMethodResultCallHostMethodInMainProcessSync;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService
    public boolean dispatchHostEvent(String str, JSONObject jSONObject) {
        HostEventService hostEventService = (HostEventService) BdpManager.getInst().getService(HostEventService.class);
        if (hostEventService != null) {
            hostEventService.dispatchHostEvent(str, jSONObject);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService
    public void callHostMethodInMainProcessAsync(String str, JSONObject jSONObject, final BdpHostMethodCallback bdpHostMethodCallback) {
        BdpHostMethodUtils.getIpcProvider().callHostMethodInMainProcessAsync(str, jSONObject, new IpcBaseCallback<BdpHostMethodResult>() { // from class: com.tt.miniapphost.hostmethod.BdpHostMethodServiceImpl.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, BdpHostMethodResult bdpHostMethodResult) {
                if (i == 100 && bdpHostMethodResult != null) {
                    bdpHostMethodCallback.onResponse(bdpHostMethodResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("callHostMethodInMainProcessAsync ipc error, code=");
                sb.append(i);
                sb.append(", msg=");
                sb.append(str2);
                BdpLogger.e("BdpHostMethodServiceImpl", StringBuilderCache.release(sb));
                bdpHostMethodCallback.onResponse(BdpHostMethodUtils.buildIpcFailure());
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService
    public boolean dispatchHostEvent(String str, String str2, JSONObject jSONObject) {
        HostEventService hostEventService = (HostEventService) BdpManager.getInst().getService(HostEventService.class);
        if (hostEventService != null) {
            hostEventService.dispatchHostEvent(str, str2, jSONObject);
            return true;
        }
        return false;
    }
}
