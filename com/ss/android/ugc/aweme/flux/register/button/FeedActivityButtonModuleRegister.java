package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FeedActivityButtonModuleRegister implements IActionGroupModuleRegister {
    public static volatile FeedActivityButtonModuleRegister LIZ;

    public static FeedActivityButtonModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FeedActivityButtonModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedActivityButtonModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
