package com.ss.android.ugc.aweme.feed;

/* loaded from: classes12.dex */
public final class FeedDiffAbilityDefaultImpl implements IFeedDiffAbility {
    public static volatile FeedDiffAbilityDefaultImpl LIZ;

    public static FeedDiffAbilityDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (FeedDiffAbilityDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedDiffAbilityDefaultImpl();
                }
            }
        }
        return LIZ;
    }
}
