package com.tt.miniapp.debug;

import android.os.Bundle;
import com.tt.miniapp.debug.devtool.TechType;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppTechType implements TechType {
    @Override // com.tt.miniapp.debug.devtool.TechType
    public List<LaunchBindInfo> getUsingLaunchBindInfoList() {
        return MiniAppLaunchInfoPool.getUsingLaunchBindInfoList(null);
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public Bundle getDebugInfo(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        MiniAppInnerIpcProvider miniAppInnerIpcProviderIpc = ipc(uniqueId);
        if (miniAppInnerIpcProviderIpc != null) {
            return miniAppInnerIpcProviderIpc.getDebugInfo(uniqueId);
        }
        return null;
    }

    private final MiniAppInnerIpcProvider ipc(String str) {
        Object next;
        Iterator<T> it = getUsingLaunchBindInfoList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LaunchBindInfo) next).uniqueId, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LaunchBindInfo launchBindInfo = (LaunchBindInfo) next;
        if (launchBindInfo == null) {
            return null;
        }
        return (MiniAppInnerIpcProvider) launchBindInfo.launchInfo.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class);
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public void sendToV8DebuggerMessage(String uniqueId, String message) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(message, "message");
        MiniAppInnerIpcProvider miniAppInnerIpcProviderIpc = ipc(uniqueId);
        if (miniAppInnerIpcProviderIpc != null) {
            miniAppInnerIpcProviderIpc.sendToV8DebuggerMessage(uniqueId, message);
        }
    }

    @Override // com.tt.miniapp.debug.devtool.TechType
    public void sendToWebviewDebuggerMessage(String uniqueId, String message) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(message, "message");
        MiniAppInnerIpcProvider miniAppInnerIpcProviderIpc = ipc(uniqueId);
        if (miniAppInnerIpcProviderIpc != null) {
            miniAppInnerIpcProviderIpc.sendToWebviewDebuggerMessage(uniqueId, message);
        }
    }
}
