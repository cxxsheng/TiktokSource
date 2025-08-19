package com.ss.android.ugc.aweme.feed.anchor.framework.visibility;

import X.C1331610keC;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkVisibility;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedAnchorTrendingPageVisibility implements IFeedAnchorFrameworkVisibility {
    public static volatile FeedAnchorTrendingPageVisibility LIZ;

    public static FeedAnchorTrendingPageVisibility LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedAnchorTrendingPageVisibility.class) {
                if (LIZ == null) {
                    LIZ = new FeedAnchorTrendingPageVisibility();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkVisibility
    public final void getDescription() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkVisibility
    public final void getOwner() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkVisibility
    public final boolean LIZ(VideoItemParams model, QUIModuleBusinessScene businessScene) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (Intrinsics.areEqual(model.getEventType(), "trending_page")) {
            IHotSpotFeedService.Companion.getClass();
            if (C1331610keC.LIZIZ.isTrendingPageHideAnchorV2(model.getAweme())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
