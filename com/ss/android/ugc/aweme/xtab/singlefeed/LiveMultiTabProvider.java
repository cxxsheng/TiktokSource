package com.ss.android.ugc.aweme.xtab.singlefeed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class LiveMultiTabProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile LiveMultiTabProvider LIZ;

    public static LiveMultiTabProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveMultiTabProvider.class) {
                if (LIZ == null) {
                    LIZ = new LiveMultiTabProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new LiveMultiTabExtensionsFactory();
    }
}
