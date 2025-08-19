package com.tt.miniapp.process.bdpipc.mini;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes4.dex */
public class MiniAppChildProcessMultiInsInnerIpcProviderImpl implements MiniAppChildProcessMultiInsInnerIpcProvider {
    @Override // com.tt.miniapp.process.bdpipc.mini.MiniAppChildProcessMultiInsInnerIpcProvider
    public void killMiniApp(String str) {
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId != null) {
            AppContextManager.finishAppContext(appContextByAppId, 1);
        }
    }
}
