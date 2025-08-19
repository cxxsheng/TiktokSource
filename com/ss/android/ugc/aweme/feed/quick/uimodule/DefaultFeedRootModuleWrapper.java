package com.ss.android.ugc.aweme.feed.quick.uimodule;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DefaultFeedRootModuleWrapper implements IFeedRootModuleWrapper {
    public static volatile DefaultFeedRootModuleWrapper LIZ;

    public static DefaultFeedRootModuleWrapper LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultFeedRootModuleWrapper.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFeedRootModuleWrapper();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedRootModuleWrapper
    public final FeedRightModule LIZ(View view, BaseFeedPageParams baseFeedPageParams, FeedRootModuleConfig feedRootModuleConfig, String eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new FeedRightModule(view, feedRootModuleConfig);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedRootModuleWrapper
    public final FeedLeftModule LIZIZ(int i, View view, BaseFeedPageParams baseFeedPageParams, FeedRootModuleConfig feedRootModuleConfig, String eventType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        return new FeedLeftModule(i, view, baseFeedPageParams, feedRootModuleConfig, eventType);
    }
}
