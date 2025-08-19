package com.tt.miniapp.process.bdpipc;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class BdpHostSupportServiceImpl extends AbsBdpHostSupportService {
    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void closeAnchorBaseActivity() {
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public boolean enableAnchorHandleRequire() {
        return false;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public boolean enableHandleUserRelation() {
        return false;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public boolean enableUploadFeedback() {
        return false;
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public String getNetCommonParams() {
        return null;
    }

    @Override // com.tt.miniapp.process.bdpipc.AbsBdpHostSupportService, com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void handleUserRelation(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void uploadFeedback(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void uploadAlog(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpHostSupportService", "uploadAlog", str);
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void handleMiniAppToFavoriteMiniAppList(String str, int i) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miniAppId = ");
            sb.append(str);
            sb.append(" handleModeAdd = ");
            sb.append(i);
            BdpLogger.d("BdpHostSupportService", "handleMiniAppToFavoriteMiniAppList", StringBuilderCache.release(sb));
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public void logMisc(String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName = ");
            sb.append(str);
            sb.append(" eventDataJsonStr = ");
            sb.append(str2);
            BdpLogger.d("BdpHostSupportService", "logMisc", StringBuilderCache.release(sb));
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService
    public Boolean anchorRequire(String str, String str2, String str3, IpcBaseCallback<Bundle> ipcBaseCallback) {
        return Boolean.FALSE;
    }
}
