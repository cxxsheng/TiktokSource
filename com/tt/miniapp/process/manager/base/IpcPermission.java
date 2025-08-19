package com.tt.miniapp.process.manager.base;

import android.app.Application;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class IpcPermission {
    public static final IpcPermission INSTANCE = new IpcPermission();

    public final boolean checkProcessCommunicationPermission() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostApplication.getPackageName());
        sb.append(".permission.MINIAPP_PROCESS_COMMUNICATION");
        if (hostApplication.checkCallingOrSelfPermission(StringBuilderCache.release(sb)) == 0) {
            return true;
        }
        return false;
    }

    public final String getProcessCommunicationPermission() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (!checkProcessCommunicationPermission()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hostApplication.getPackageName());
        sb.append(".permission.MINIAPP_PROCESS_COMMUNICATION");
        return StringBuilderCache.release(sb);
    }
}
