package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.mlvideo.ab;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedStoreConfigConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider;
import java.util.List;

/* loaded from: classes.dex */
public final class DoubleFeedStoreConfigProvider implements SceneStoreConfigProvider {
    public static DoubleFeedStoreConfigProvider LIZ() {
        return new DoubleFeedStoreConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        return FeedStoreConfigConfigAB.LIZIZ.getConfigs();
    }
}
