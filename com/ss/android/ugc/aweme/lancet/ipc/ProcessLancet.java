package com.ss.android.ugc.aweme.lancet.ipc;

import X.C709802j7;
import android.content.Context;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.LiveIPCMonitor;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ProcessLancet {
    public static boolean isAppForegroundProxy(Context context) {
        if (!IPCLiveOptAB.INSTANCE.optGetRunningProcesses()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        boolean zIsAppForeground = LiveIPCMonitor.isAppForeground();
        if (IPCOpt.needCheck()) {
            IPCOpt.compareOpt("process", String.valueOf(((Boolean) Origin.call()).booleanValue()), String.valueOf(zIsAppForeground));
        }
        return zIsAppForeground;
    }

    public static boolean isMainProcess(Context context) {
        if (!IPCLiveOptAB.INSTANCE.optGetRunningProcesses()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        boolean zLIZIZ = C709802j7.LIZIZ();
        if (IPCOpt.needCheck()) {
            IPCOpt.compareOpt("process", String.valueOf(((Boolean) Origin.call()).booleanValue()), String.valueOf(zLIZIZ));
        }
        return zLIZIZ;
    }

    public static boolean isMainProcessStart(Context context) {
        if (!IPCLiveOptAB.INSTANCE.optGetRunningProcesses()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        boolean zLIZIZ = C709802j7.LIZIZ();
        if (IPCOpt.needCheck()) {
            IPCOpt.compareOpt("process", String.valueOf(((Boolean) Origin.call()).booleanValue()), String.valueOf(zLIZIZ));
        }
        return zLIZIZ;
    }
}
