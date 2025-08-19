package com.tt.miniapp.game;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.process.manager.base.LaunchInfo;

/* loaded from: classes4.dex */
public interface IBdpAppXMiniGameViewService extends IBdpService {
    LaunchInfo getMiniAppBindLaunchInfo(String str);

    LaunchInfo getMiniAppXLaunchInfo();
}
