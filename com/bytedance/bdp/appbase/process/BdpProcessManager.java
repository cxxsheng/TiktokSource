package com.bytedance.bdp.appbase.process;

import X.C2405001Iyd;
import android.content.Context;

/* loaded from: classes50.dex */
public class BdpProcessManager {
    public IBdpProcessManager processManagerCb;

    public interface IBdpProcessManager {
        boolean finishApp(String str);

        String getProcessIdentity(String str);
    }

    public static BdpProcessManager getInstance() {
        return C2405001Iyd.LIZ;
    }

    public BdpProcessInfo getProcessInfoWithApp(String str) {
        IBdpProcessManager iBdpProcessManager;
        String processIdentity;
        if (str == null || (iBdpProcessManager = this.processManagerCb) == null || (processIdentity = iBdpProcessManager.getProcessIdentity(str)) == null) {
            return null;
        }
        return new BdpProcessInfo(processIdentity);
    }

    public boolean killProcessWithApp(Context context, String str) {
        IBdpProcessManager iBdpProcessManager;
        if (str == null || (iBdpProcessManager = this.processManagerCb) == null) {
            return false;
        }
        return iBdpProcessManager.finishApp(str);
    }
}
