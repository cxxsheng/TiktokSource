package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorShopImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorShopImpl c;

    public static AdFeedAnchorShopImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorShopImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorShopImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10028;
    }
}
