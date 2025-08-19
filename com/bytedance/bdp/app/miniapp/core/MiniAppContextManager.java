package com.bytedance.bdp.app.miniapp.core;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Deprecated;

@Deprecated(message = "to use [AppContextManager]")
/* loaded from: classes4.dex */
public final class MiniAppContextManager {
    public static final MiniAppContextManager INSTANCE = new MiniAppContextManager();

    @Deprecated(message = "")
    public final BdpAppContext getAppContextByAppId(String str) {
        if (str == null) {
            return null;
        }
        return AppContextManager.getAppContextByAppId(str);
    }
}
