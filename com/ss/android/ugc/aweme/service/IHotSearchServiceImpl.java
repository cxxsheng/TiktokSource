package com.ss.android.ugc.aweme.service;

/* loaded from: classes12.dex */
public final class IHotSearchServiceImpl implements IHotSearchService {
    public static volatile IHotSearchServiceImpl LIZ;

    public static IHotSearchServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (IHotSearchServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IHotSearchServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
