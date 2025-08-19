package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPluginService;
import kotlin.jvm.internal.ALambdaS882S0100000_51;

/* loaded from: classes48.dex */
public final class MiniAppPluginServiceImpl implements IMiniAppPluginService {
    public static volatile MiniAppPluginServiceImpl LIZ;

    /* loaded from: classes12.dex */
    public static final class a {
    }

    public static MiniAppPluginServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MiniAppPluginServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppPluginServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPluginService
    public final void onMiniAppPluginAfterLoad() {
        if (!ProcessUtil.isMainProcess(BdpBaseApp.getApplication())) {
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS882S0100000_51(this, 298));
    }
}
