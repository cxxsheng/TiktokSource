package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorHouseImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorHouseImpl c;

    public static AdFeedAnchorHouseImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorHouseImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorHouseImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10023;
    }
}
