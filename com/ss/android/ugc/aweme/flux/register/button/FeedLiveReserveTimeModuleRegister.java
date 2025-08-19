package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FeedLiveReserveTimeModuleRegister implements IActionGroupModuleRegister {
    public static volatile FeedLiveReserveTimeModuleRegister LIZ;

    public static FeedLiveReserveTimeModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FeedLiveReserveTimeModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedLiveReserveTimeModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
