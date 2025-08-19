package com.ss.android.ugc.aweme.hotspot.xtab.common;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class Provider implements IFullFeedExtensionsFactoryProvider {
    public static volatile Provider LIZ;

    public static Provider LIZIZ() {
        if (LIZ == null) {
            synchronized (Provider.class) {
                if (LIZ == null) {
                    LIZ = new Provider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new HotSpotXTabExtensionsFactory();
    }
}
