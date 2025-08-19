package com.bytedance.bdp.live.livecontainer.base.ability;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;

/* loaded from: classes28.dex */
public final class BdpLogger {
    public static final BdpLogger INSTANCE = new BdpLogger();
    public static final BdpLogService LIZ = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);

    public final void e(String str, String str2) {
        LIZ.e(str, str2);
    }

    public final void i(String str, String str2) {
        LIZ.i(str, str2);
    }
}
