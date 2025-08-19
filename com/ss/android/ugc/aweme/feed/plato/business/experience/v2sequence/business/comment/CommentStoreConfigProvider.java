package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab.CommentStoreConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider;
import java.util.List;

/* loaded from: classes.dex */
public final class CommentStoreConfigProvider implements SceneStoreConfigProvider {
    public static CommentStoreConfigProvider LIZ() {
        return new CommentStoreConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        return CommentStoreConfigAB.LIZIZ.getConfigs();
    }
}
