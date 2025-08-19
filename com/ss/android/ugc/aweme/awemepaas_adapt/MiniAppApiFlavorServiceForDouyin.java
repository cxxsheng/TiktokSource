package com.ss.android.ugc.aweme.awemepaas_adapt;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;

/* loaded from: classes47.dex */
public final class MiniAppApiFlavorServiceForDouyin implements IMiniAppApiFlavorService {
    public static volatile MiniAppApiFlavorServiceForDouyin LIZ;

    public static MiniAppApiFlavorServiceForDouyin LIZIZ() {
        if (LIZ == null) {
            synchronized (MiniAppApiFlavorServiceForDouyin.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppApiFlavorServiceForDouyin();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppApiFlavorService
    public final boolean LIZ() {
        return ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).canPreDownloadResourceByHost("plugin");
    }
}
