package com.tt.miniapphost.process.helper;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapphost.process.data.CallerProcess;

/* loaded from: classes4.dex */
public class AsyncIpcHandler {
    public final CallerProcess mCallerProcess;

    public CallerProcess getCallerProcess() {
        return this.mCallerProcess;
    }

    public AsyncIpcHandler(CallerProcess callerProcess) {
        this.mCallerProcess = callerProcess;
    }

    public void callback(Bundle bundle) {
        if (bundle != null && DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("host process callback to miniapp process with data ");
            sb.append(bundle.toString());
            BdpLogger.d("AsyncIpcHandler", StringBuilderCache.release(sb));
        }
        callback(bundle, false);
    }

    public void callback(Bundle bundle, boolean z) {
        if (getCallerProcess() == null) {
            BdpLogger.e("AsyncIpcHandler", "mCallerProcess == null", bundle);
            return;
        }
        String callerProcessIdentify = getCallerProcess().getCallerProcessIdentify();
        if (TextUtils.isEmpty(callerProcessIdentify)) {
            DebugUtil.logOrThrow("AsyncIpcHandler", "processInfo is empty! ");
            return;
        }
        int callerProcessCallbackId = getCallerProcess().getCallerProcessCallbackId();
        if (TextUtils.equals(callerProcessIdentify, "hostProcess")) {
            ((AsyncIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AsyncIpcProvider.class)).asyncChildToHostIpcHandler(callerProcessCallbackId, z, bundle);
            return;
        }
        ProcessMonitor processMonitorWithProcessIdentify = ProcessManager.getProcessMonitorWithProcessIdentify(callerProcessIdentify);
        if (processMonitorWithProcessIdentify == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processInfo is null! ");
            sb.append(callerProcessIdentify);
            DebugUtil.logOrThrow("AsyncIpcHandler", StringBuilderCache.release(sb));
            return;
        }
        ((AsyncIpcProvider) processMonitorWithProcessIdentify.getBdpIpc().create(AsyncIpcProvider.class)).asyncHostToChildIpcHandler(callerProcessCallbackId, z, bundle);
    }
}
