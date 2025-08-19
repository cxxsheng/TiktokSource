package com.ss.android.ugc.aweme.discover.hitrank;

/* loaded from: classes12.dex */
public final class RankHelperServiceImpl implements IRankHelperService {
    public static volatile RankHelperServiceImpl LIZ;

    public static RankHelperServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (RankHelperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RankHelperServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
