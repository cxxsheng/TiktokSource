package com.bytedance.bdp.appbase.change;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpBreakingChangeService extends IBdpService {
    String getNativeBreakingChangeType(BdpAppContext bdpAppContext, String str, String str2);

    void preload();
}
