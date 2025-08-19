package com.ss.android.ugc.aweme.backflow.service;

/* loaded from: classes12.dex */
public final class DefaultVideoShareForceInsertService implements IVideoShareForceInsertService {
    public static volatile DefaultVideoShareForceInsertService LIZ;

    public static DefaultVideoShareForceInsertService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultVideoShareForceInsertService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultVideoShareForceInsertService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.service.IVideoShareForceInsertService
    public final boolean needForceInsertAfterPlay(String str) {
        return false;
    }
}
