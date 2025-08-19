package com.ss.android.ugc.aweme.share_fission.feed.full_feed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class ShareFissionFullFeedExtensionsFactoryProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile ShareFissionFullFeedExtensionsFactoryProvider LIZ;

    public static ShareFissionFullFeedExtensionsFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareFissionFullFeedExtensionsFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new ShareFissionFullFeedExtensionsFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new ShareFissionFullFeedExtensionsFactory();
    }
}
