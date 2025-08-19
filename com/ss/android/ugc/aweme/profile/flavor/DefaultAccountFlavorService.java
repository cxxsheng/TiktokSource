package com.ss.android.ugc.aweme.profile.flavor;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes13.dex */
public final class DefaultAccountFlavorService implements IProfileFlavorService {
    public static volatile DefaultAccountFlavorService LIZ;

    public static DefaultAccountFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultAccountFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultAccountFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.flavor.IProfileFlavorService
    public final void isCurrentAppCallOnAdapted() {
    }

    public static IProfileFlavorService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IProfileFlavorService) serviceFromMap;
        }
        return LIZIZ();
    }
}
