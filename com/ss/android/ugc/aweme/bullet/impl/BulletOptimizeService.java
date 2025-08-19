package com.ss.android.ugc.aweme.bullet.impl;

import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletOptimizeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BulletOptimizeService implements IBulletOptimizeService {
    public static volatile BulletOptimizeService singletonServiceImplInstanceOfSPI;
    public final boolean isEnabled = true;

    public static BulletOptimizeService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BulletOptimizeService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BulletOptimizeService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public Uri appendOptimizeParam(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return uri;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public static IBulletOptimizeService createIBulletOptimizeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletOptimizeService.class, z);
        if (serviceFromMap != null) {
            return (IBulletOptimizeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
