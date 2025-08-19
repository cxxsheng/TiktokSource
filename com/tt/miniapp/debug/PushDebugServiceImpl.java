package com.tt.miniapp.debug;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PushDebugServiceImpl implements PushDebugService {
    @Override // com.tt.miniapp.debug.PushDebugService
    public boolean filesChanged(String appId, String[] diffs) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(diffs, "diffs");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId == null) {
            return true;
        }
        return ((MiniAppPushDebugService) appContextByAppId.getService(MiniAppPushDebugService.class)).filesChanged(diffs);
    }
}
