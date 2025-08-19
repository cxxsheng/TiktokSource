package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorCarImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorCarImpl c;

    public static AdFeedAnchorCarImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorCarImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorCarImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10017;
    }
}
