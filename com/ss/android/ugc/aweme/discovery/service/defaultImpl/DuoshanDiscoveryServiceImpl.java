package com.ss.android.ugc.aweme.discovery.service.defaultImpl;

import com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuoshanDiscoveryServiceImpl implements IDuoshanDiscoveryService {
    public static volatile DuoshanDiscoveryServiceImpl LIZ;

    public static DuoshanDiscoveryServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DuoshanDiscoveryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanDiscoveryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final Class<?> LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discovery.service.IDuoshanDiscoveryService
    public final boolean LIZJ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }
}
