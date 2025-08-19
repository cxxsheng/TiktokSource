package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider;
import java.util.List;

/* loaded from: classes.dex */
public final class CommonStoreConfigProvider implements SceneStoreConfigProvider {
    public static CommonStoreConfigProvider LIZ() {
        return new CommonStoreConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        CommonStoreConfigData commonStoreConfigData = CommonStoreConfigAB.LIZ;
        return (List) CommonStoreConfigAB.LIZIZ.getValue();
    }
}
