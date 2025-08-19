package com.ss.android.ugc.aweme.awemepaas_adapt;

/* loaded from: classes12.dex */
public final class IIMLocationDefaultServiceImpl implements IIMLocationService {
    public static volatile IIMLocationDefaultServiceImpl LIZ;

    public static IIMLocationDefaultServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (IIMLocationDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IIMLocationDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMLocationService
    public final void LIZ() {
    }
}
