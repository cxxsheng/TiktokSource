package com.ss.android.ugc.aweme.flavorservice;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultDeeplinkFlavorService implements IDeepLinkFlavorService {
    public static volatile DefaultDeeplinkFlavorService LIZ;

    public static DefaultDeeplinkFlavorService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultDeeplinkFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultDeeplinkFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public final boolean canJumpToDeeplinkActivity(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flavorservice.IDeepLinkFlavorService
    public final boolean activityPassed(boolean z, String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        return z;
    }
}
