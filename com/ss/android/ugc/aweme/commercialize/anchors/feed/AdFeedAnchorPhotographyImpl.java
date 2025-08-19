package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorPhotographyImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorPhotographyImpl c;

    public static AdFeedAnchorPhotographyImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorPhotographyImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorPhotographyImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10006;
    }
}
