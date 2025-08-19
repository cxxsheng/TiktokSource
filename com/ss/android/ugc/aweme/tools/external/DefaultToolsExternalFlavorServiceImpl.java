package com.ss.android.ugc.aweme.tools.external;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class DefaultToolsExternalFlavorServiceImpl implements IToolsExternalFlavorService {
    public static volatile DefaultToolsExternalFlavorServiceImpl LIZ;

    public static DefaultToolsExternalFlavorServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (DefaultToolsExternalFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultToolsExternalFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.external.IToolsExternalFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.external.IToolsExternalFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.external.IToolsExternalFlavorService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.external.IToolsExternalFlavorService
    public final void LIZLLL() {
    }

    public static IToolsExternalFlavorService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolsExternalFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IToolsExternalFlavorService) serviceFromMap;
        }
        return LJFF();
    }
}
