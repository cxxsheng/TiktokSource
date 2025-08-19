package com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpAnchorService extends IBdpService {
    BdpAnchorConfig getAnchorConfig(BdpAppContext bdpAppContext);
}
