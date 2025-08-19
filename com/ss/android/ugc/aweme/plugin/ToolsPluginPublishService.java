package com.ss.android.ugc.aweme.plugin;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.IToolsPluginPublishService;

/* loaded from: classes12.dex */
public final class ToolsPluginPublishService implements IToolsPluginPublishService {
    public static volatile ToolsPluginPublishService LIZ;

    public static ToolsPluginPublishService LIZ() {
        if (LIZ == null) {
            synchronized (ToolsPluginPublishService.class) {
                if (LIZ == null) {
                    LIZ = new ToolsPluginPublishService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IToolsPluginPublishService
    public final int getPublishNotifyIcon() {
        return R.drawable.__res_0x7f08009e;
    }
}
