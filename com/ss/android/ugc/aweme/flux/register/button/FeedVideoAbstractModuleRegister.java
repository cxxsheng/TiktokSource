package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FeedVideoAbstractModuleRegister implements IActionGroupModuleRegister {
    public static volatile FeedVideoAbstractModuleRegister LIZ;

    public static FeedVideoAbstractModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FeedVideoAbstractModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedVideoAbstractModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
