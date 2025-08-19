package com.bytedance.bdp.appbase.service.protocol.permission;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpApiPermissionService extends IBdpService {
    boolean isApiInBlockList(BdpAppContext bdpAppContext, String str, String str2, String str3);

    void preload();
}
