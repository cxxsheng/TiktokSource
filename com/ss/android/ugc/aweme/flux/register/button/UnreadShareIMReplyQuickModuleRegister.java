package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class UnreadShareIMReplyQuickModuleRegister implements IActionGroupModuleRegister {
    public static volatile UnreadShareIMReplyQuickModuleRegister LIZ;

    public static UnreadShareIMReplyQuickModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (UnreadShareIMReplyQuickModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new UnreadShareIMReplyQuickModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
