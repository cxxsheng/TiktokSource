package com.ss.android.ugc.aweme.flux.register.button;

/* loaded from: classes12.dex */
public final class FollowFeedFastCommentBottomInputModuleRegister implements IActionGroupModuleRegister {
    public static volatile FollowFeedFastCommentBottomInputModuleRegister LIZ;

    public static FollowFeedFastCommentBottomInputModuleRegister LIZ() {
        if (LIZ == null) {
            synchronized (FollowFeedFastCommentBottomInputModuleRegister.class) {
                if (LIZ == null) {
                    LIZ = new FollowFeedFastCommentBottomInputModuleRegister();
                }
            }
        }
        return LIZ;
    }
}
