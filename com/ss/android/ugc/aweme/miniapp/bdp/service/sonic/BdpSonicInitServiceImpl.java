package com.ss.android.ugc.aweme.miniapp.bdp.service.sonic;

import com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpSonicInitServiceImpl implements BdpSonicInitService {
    @Override // com.bytedance.bdp.app.miniapp.bdpservice.sonic.BdpSonicInitService
    public final void registerServices(BdpAppContext appContext) {
        SonicInitService sonicInitServiceLIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SonicInitService.class, false);
        if (serviceFromMap != null) {
            sonicInitServiceLIZ = (SonicInitService) serviceFromMap;
        } else {
            sonicInitServiceLIZ = DouyinSonicInitService.LIZ();
        }
        if (sonicInitServiceLIZ != null) {
            sonicInitServiceLIZ.registerServices(appContext);
        }
    }
}
