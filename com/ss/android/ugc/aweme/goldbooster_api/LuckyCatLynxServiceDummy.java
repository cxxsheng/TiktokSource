package com.ss.android.ugc.aweme.goldbooster_api;

/* loaded from: classes12.dex */
public final class LuckyCatLynxServiceDummy implements ILuckyCatLynxService {
    public static volatile LuckyCatLynxServiceDummy LIZ;

    public static LuckyCatLynxServiceDummy LIZ() {
        if (LIZ == null) {
            synchronized (LuckyCatLynxServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new LuckyCatLynxServiceDummy();
                }
            }
        }
        return LIZ;
    }
}
