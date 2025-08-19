package com.ss.android.ugc.aweme.miniapp;

import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppServiceInstanceCreator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MiniAppServiceInstanceCreator implements IMiniAppServiceInstanceCreator {
    public static volatile MiniAppServiceInstanceCreator LIZ;

    public static MiniAppServiceInstanceCreator LIZ() {
        if (LIZ == null) {
            synchronized (MiniAppServiceInstanceCreator.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppServiceInstanceCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.entrance.IServiceInstanceCreator
    public final IMiniAppNewService getServiceInstance() {
        MiniAppService miniAppServiceInst = MiniAppService.inst();
        Intrinsics.checkNotNullExpressionValue(miniAppServiceInst, "inst(...)");
        return miniAppServiceInst;
    }
}
