package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorTourismImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorTourismImpl c;

    public static AdFeedAnchorTourismImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorTourismImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorTourismImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10015;
    }
}
