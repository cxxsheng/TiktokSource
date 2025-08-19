package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorBarberShopImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorBarberShopImpl c;

    public static AdFeedAnchorBarberShopImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorBarberShopImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorBarberShopImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10007;
    }
}
