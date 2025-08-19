package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorNetServiceImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorNetServiceImpl c;

    public static AdFeedAnchorNetServiceImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorNetServiceImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorNetServiceImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10021;
    }
}
