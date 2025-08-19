package com.ss.android.ugc.aweme.luckycat;

/* loaded from: classes12.dex */
public final class LuckyCatServiceImpl implements ILuckyCatService {
    public static volatile LuckyCatServiceImpl LIZ;

    public static LuckyCatServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LuckyCatServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LuckyCatServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
