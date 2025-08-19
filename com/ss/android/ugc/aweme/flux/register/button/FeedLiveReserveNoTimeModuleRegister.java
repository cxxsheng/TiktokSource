package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FeedLiveReserveNoTimeModuleRegister implements IActionGroupModuleRegister {
    public static volatile FeedLiveReserveNoTimeModuleRegister LIZ;

    public static FeedLiveReserveNoTimeModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FeedLiveReserveNoTimeModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedLiveReserveNoTimeModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
