package com.ss.android.ugc.aweme.commercialize.service;

/* loaded from: classes12.dex */
public final class RawURLGetterServiceImpl implements IRawURLGetterService {
    public static volatile RawURLGetterServiceImpl LIZ;

    public static RawURLGetterServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (RawURLGetterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RawURLGetterServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
