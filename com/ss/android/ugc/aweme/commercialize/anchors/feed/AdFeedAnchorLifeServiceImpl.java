package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorLifeServiceImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorLifeServiceImpl c;

    public static AdFeedAnchorLifeServiceImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorLifeServiceImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorLifeServiceImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10009;
    }
}
