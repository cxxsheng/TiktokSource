package com.bytedance.ies.ugc.aweme.learning.page.fullscreen;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class LearnFeedFactoryProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile LearnFeedFactoryProvider LIZ;

    public static LearnFeedFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (LearnFeedFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new LearnFeedFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new FeedLearningExtensionsFactory();
    }
}
