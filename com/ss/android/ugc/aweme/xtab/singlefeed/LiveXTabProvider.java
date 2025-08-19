package com.ss.android.ugc.aweme.xtab.singlefeed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class LiveXTabProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile LiveXTabProvider LIZ;

    public static LiveXTabProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveXTabProvider.class) {
                if (LIZ == null) {
                    LIZ = new LiveXTabProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new LiveXTabExtensionsFactory();
    }
}
