package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.byted.cast.common.CommonOptionConstants;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorECommerceImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorECommerceImpl c;

    public static AdFeedAnchorECommerceImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorECommerceImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorECommerceImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED;
    }
}
