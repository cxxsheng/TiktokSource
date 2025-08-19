package com.ss.android.ugc.aweme.closefriends.impls;

import com.ss.android.ugc.aweme.closefriends.runtime.service.IMomentInternalApiProviderService;

/* loaded from: classes30.dex */
public final class MomentInternalApiProviderServiceImpl implements IMomentInternalApiProviderService {
    public static volatile MomentInternalApiProviderServiceImpl LIZ;

    public static MomentInternalApiProviderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MomentInternalApiProviderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentInternalApiProviderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.runtime.service.IMomentInternalApiProviderService
    public final MomentInternalApiImpl LIZ() {
        return new MomentInternalApiImpl();
    }
}
