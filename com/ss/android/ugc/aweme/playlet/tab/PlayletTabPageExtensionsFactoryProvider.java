package com.ss.android.ugc.aweme.playlet.tab;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider;

/* loaded from: classes12.dex */
public final class PlayletTabPageExtensionsFactoryProvider implements IFullFeedExtensionsFactoryProvider {
    public static volatile PlayletTabPageExtensionsFactoryProvider LIZ;

    public static PlayletTabPageExtensionsFactoryProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (PlayletTabPageExtensionsFactoryProvider.class) {
                if (LIZ == null) {
                    LIZ = new PlayletTabPageExtensionsFactoryProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.IFullFeedExtensionsFactoryProvider
    public final FullFeedExtensionsFactory LIZ() {
        return new PlayletTabPageExtensionsFactory(SharedPrefHelper.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), "homepage_playlet_stream"));
    }
}
