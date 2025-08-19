package com.bytedance.bdp.appbase.base.info;

import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpAppInfoService extends IBdpService {
    @Event
    String getDeviceId(String str);

    String getInstallId();
}
