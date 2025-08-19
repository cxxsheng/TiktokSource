package com.ss.ugc.aweme.visitor.impl.followfeed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class VisitorFollowFeedExtensionsFactoryProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile VisitorFollowFeedExtensionsFactoryProvider LIZ;

    public static VisitorFollowFeedExtensionsFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (VisitorFollowFeedExtensionsFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new VisitorFollowFeedExtensionsFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new VisitorFollowFeedExtensionsFactory();
    }
}
