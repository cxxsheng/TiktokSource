package com.ss.android.ugc.aweme.awemepaas_adapt;

import android.app.NotificationManager;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DefaultUpdateFlavorService implements IUpdateFlavorService {
    public static volatile DefaultUpdateFlavorService LIZ;

    public static DefaultUpdateFlavorService LJ() {
        if (LIZ == null) {
            synchronized (DefaultUpdateFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultUpdateFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IUpdateFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IUpdateFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IUpdateFlavorService
    public final void LIZJ(NotificationManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    public static IUpdateFlavorService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUpdateFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IUpdateFlavorService) serviceFromMap;
        }
        return LJ();
    }
}
