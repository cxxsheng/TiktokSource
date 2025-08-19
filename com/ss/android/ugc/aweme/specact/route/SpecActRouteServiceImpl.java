package com.ss.android.ugc.aweme.specact.route;

/* loaded from: classes12.dex */
public final class SpecActRouteServiceImpl implements ISpecActRouteService {
    public static volatile SpecActRouteServiceImpl LIZ;

    public static SpecActRouteServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SpecActRouteServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SpecActRouteServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.route.ISpecActRouteService
    public final boolean isXTabAvailableToReturn() {
        return false;
    }
}
