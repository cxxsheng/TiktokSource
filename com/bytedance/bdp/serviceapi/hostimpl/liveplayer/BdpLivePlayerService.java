package com.bytedance.bdp.serviceapi.hostimpl.liveplayer;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface BdpLivePlayerService extends IBdpService {
    ITTLivePlayer createLivePlayer(Context context);

    ILivePlayerDns getLivePlayerDnsOptimizer(Context context);

    boolean isSupportNativeLivePlayer();
}
