package com.ss.android.ugc.aweme.feed.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedInteractionContext {
    public final CommonBottomBarContext bottomBarContext;
    public final VideoItemParams videoItemParams;

    public final CommonBottomBarContext LIZ() {
        return this.bottomBarContext;
    }

    public FeedInteractionContext(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.videoItemParams = videoItemParams;
        this.bottomBarContext = new CommonBottomBarContext();
    }
}
