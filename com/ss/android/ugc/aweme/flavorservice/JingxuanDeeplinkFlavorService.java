package com.ss.android.ugc.aweme.flavorservice;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class JingxuanDeeplinkFlavorService implements IDeepLinkFlavorService {
    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public boolean canJumpToDeeplinkActivity(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LIZJ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public boolean activityPassed(boolean z, String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        return z;
    }
}
