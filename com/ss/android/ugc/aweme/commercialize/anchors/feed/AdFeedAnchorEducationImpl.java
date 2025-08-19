package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorEducationImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorEducationImpl c;

    public static AdFeedAnchorEducationImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorEducationImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorEducationImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10010;
    }
}
