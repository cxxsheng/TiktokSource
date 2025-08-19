package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FeedLiveBottomExtendModuleRegister implements IActionGroupModuleRegister {
    public static volatile FeedLiveBottomExtendModuleRegister LIZ;

    public static FeedLiveBottomExtendModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FeedLiveBottomExtendModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedLiveBottomExtendModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
