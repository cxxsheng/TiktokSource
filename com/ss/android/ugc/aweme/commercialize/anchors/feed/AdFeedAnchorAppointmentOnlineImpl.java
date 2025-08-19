package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorAppointmentOnlineImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorAppointmentOnlineImpl c;

    public static AdFeedAnchorAppointmentOnlineImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorAppointmentOnlineImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorAppointmentOnlineImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10024;
    }
}
