package com.ss.android.ugc.aweme.miniapp.bdp.service.live;

import X.C488380Iyn;
import X.InterfaceC488460Iyv;
import com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.IMiniAppCodeFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.MiniAppCodeFlavorServiceDefault;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpLiveMountServiceImpl implements BdpLiveMountService {
    @Override // com.bytedance.bdp.app.miniapp.se.live.BdpLiveMountService
    public final void liveMount(BdpAppContext appContext, C488380Iyn liveMountInfo, InterfaceC488460Iyv callback) {
        IMiniAppCodeFlavorService iMiniAppCodeFlavorServiceLIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(liveMountInfo, "liveMountInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<String> list = MiniAppCodeFlavorServiceDefault.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppCodeFlavorService.class, false);
        if (serviceFromMap != null) {
            iMiniAppCodeFlavorServiceLIZ = (IMiniAppCodeFlavorService) serviceFromMap;
        } else {
            iMiniAppCodeFlavorServiceLIZ = MiniAppCodeFlavorServiceDefault.LIZ();
        }
        iMiniAppCodeFlavorServiceLIZ.liveMount(appContext, liveMountInfo, callback);
    }
}
