package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorCommunicationImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorCommunicationImpl c;

    public static AdFeedAnchorCommunicationImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorCommunicationImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorCommunicationImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10019;
    }
}
