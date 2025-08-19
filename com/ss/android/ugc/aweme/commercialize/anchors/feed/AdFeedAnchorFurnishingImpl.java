package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorFurnishingImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorFurnishingImpl c;

    public static AdFeedAnchorFurnishingImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorFurnishingImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorFurnishingImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10008;
    }
}
