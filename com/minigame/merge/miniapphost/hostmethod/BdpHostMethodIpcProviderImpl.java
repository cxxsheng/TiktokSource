package com.minigame.merge.miniapphost.hostmethod;

import X.C1810510x6c;
import X.RunnableC1810500x6b;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpHostMethodIpcProviderImpl implements BdpHostMethodIpcProvider {
    @Override // com.minigame.merge.miniapphost.hostmethod.BdpHostMethodIpcProvider
    public BdpHostMethodResult callHostMethodInMainProcessSync(String str, JSONObject jSONObject) {
        BdpIpcHostMethod bdpIpcHostMethod;
        try {
            BdpHostMethod hostMethod = BdpHostMethodManager.getInstance().getHostMethod(str);
            if ((hostMethod instanceof BdpIpcHostMethod) && (bdpIpcHostMethod = (BdpIpcHostMethod) hostMethod) != null) {
                return bdpIpcHostMethod.callSync(jSONObject);
            }
            return BdpHostMethodResult.Builder.createFail("host method not found in main process").build();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.hos4.bdp44", "calhosmetinmaiprsy", "java/lang/Throwable", ProfileManager.VERSION);
            return C1810510x6c.LIZ(th);
        }
    }

    @Override // com.minigame.merge.miniapphost.hostmethod.BdpHostMethodIpcProvider
    public void callHostMethodInMainProcessAsync(String str, JSONObject jSONObject, IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback) {
        BdpThreadUtil.runOnWorkThread(new RunnableC1810500x6b(str, ipcBaseCallback, jSONObject));
    }
}
