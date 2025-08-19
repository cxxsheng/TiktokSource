package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class ECMallMultiTabCoinFeedExtensionsFactoryProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile ECMallMultiTabCoinFeedExtensionsFactoryProvider LIZ;

    public static ECMallMultiTabCoinFeedExtensionsFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (ECMallMultiTabCoinFeedExtensionsFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new ECMallMultiTabCoinFeedExtensionsFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new ECMallMultiTabCoinFeedExtensionsFactory();
    }
}
