package com.ss.android.ugc.aweme.miniapp.bdp.service.liveplayer;

import X.C1810770x72;
import android.content.Context;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.BDPLivePlayer;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.network.LivePlayerNetworkClient;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ILivePlayerDns;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;

/* loaded from: classes30.dex */
public final class BdpCustomLivePlayerServiceImpl implements BdpLivePlayerService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService
    public final ILivePlayerDns getLivePlayerDnsOptimizer(Context context) {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService
    public final boolean isSupportNativeLivePlayer() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.BdpLivePlayerService
    public final ITTLivePlayer createLivePlayer(Context context) {
        if (context != null) {
            C1810770x72 c1810770x72 = new C1810770x72(context);
            c1810770x72.LIZJ = new LivePlayerNetworkClient();
            c1810770x72.LJ.append(4, 1);
            c1810770x72.LJ.append(11, 30);
            c1810770x72.LJ.append(10, 5000);
            c1810770x72.LJ.append(37, 5);
            c1810770x72.LJ.append(38, 1);
            c1810770x72.LJ.append(54, 1);
            return new BDPLivePlayer(c1810770x72);
        }
        return null;
    }
}
