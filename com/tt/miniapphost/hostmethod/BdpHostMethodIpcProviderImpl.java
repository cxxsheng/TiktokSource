package com.tt.miniapphost.hostmethod;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpHostMethodIpcProviderImpl implements BdpHostMethodIpcProvider {
    @Override // com.tt.miniapphost.hostmethod.BdpHostMethodIpcProvider
    public BdpHostMethodResult callHostMethodInMainProcessSync(String str, JSONObject jSONObject) {
        try {
            BdpIpcHostMethod hostMethod = BdpHostMethodUtils.getHostMethod(str);
            if (hostMethod == null) {
                return BdpHostMethodUtils.buildHostMethodNotFound();
            }
            return hostMethod.callSync(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.hos4.bdp44", "calhosmetinmaiprsy", "java/lang/Throwable", ProfileManager.VERSION);
            return BdpHostMethodUtils.buildNativeException(th);
        }
    }

    @Override // com.tt.miniapphost.hostmethod.BdpHostMethodIpcProvider
    public void callHostMethodInMainProcessAsync(final String str, final JSONObject jSONObject, final IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback) {
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapphost.hostmethod.BdpHostMethodIpcProviderImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    BdpIpcHostMethod hostMethod = BdpHostMethodUtils.getHostMethod(str);
                    if (hostMethod == null) {
                        ipcBaseCallback.onResponse(100, null, BdpHostMethodUtils.buildHostMethodNotFound());
                    } else {
                        hostMethod.callAsync(jSONObject, new BdpHostMethodCallback() { // from class: com.tt.miniapphost.hostmethod.BdpHostMethodIpcProviderImpl.1.1
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
                            public void onResponse(BdpHostMethodResult bdpHostMethodResult) {
                                ipcBaseCallback.onResponse(100, null, bdpHostMethodResult);
                            }
                        });
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.min1.hos4.BdpHostMethodIpcProviderImpl$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ipcBaseCallback.onResponse(100, null, BdpHostMethodUtils.buildNativeException(th));
                }
            }
        });
    }
}
