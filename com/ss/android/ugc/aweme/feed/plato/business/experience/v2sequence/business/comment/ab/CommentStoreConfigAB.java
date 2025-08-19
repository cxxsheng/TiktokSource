package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab;

import X.C886203Rp;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fanta_comment_store_config")
/* loaded from: classes.dex */
public final class CommentStoreConfigAB implements SceneStoreConfigProvider {
    public static final CommentStoreConfigAB LIZIZ = new CommentStoreConfigAB();

    @Group(isDefault = true, value = "default")
    public static final CommentStoreConfig LIZJ;
    public static final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        Collection<SceneStoreConfig> collectionValues;
        List<SceneStoreConfig> list;
        Map<String, SceneStoreConfig> configMap = ((CommentStoreConfig) LIZLLL.getValue()).getConfigMap();
        if (configMap == null || (collectionValues = configMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    static {
        C886203Rp c886203Rp = C886203Rp.LIZ;
        LIZJ = new CommentStoreConfig(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("single_feed_comment_size", new SceneStoreConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", ".", ".", UGCMonitor.EVENT_COMMENT}), 5, SetsKt__SetsJVMKt.setOf("comment_act"), 0))));
        LIZLLL = LazyKt__LazyJVMKt.lazy((CommentStoreConfigAB$abConfig$2) new Function0<CommentStoreConfig>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab.CommentStoreConfigAB$abConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CommentStoreConfig invoke() {
                ABManager aBManager = ABManager.getInstance();
                CommentStoreConfig commentStoreConfig = CommentStoreConfigAB.LIZJ;
                CommentStoreConfig commentStoreConfig2 = (CommentStoreConfig) aBManager.getValueSafely(true, "fanta_comment_store_config", 31744, CommentStoreConfig.class, commentStoreConfig);
                if (commentStoreConfig2 == null) {
                    CommentStoreConfigAB commentStoreConfigAB = CommentStoreConfigAB.LIZIZ;
                    return commentStoreConfig;
                }
                return commentStoreConfig2;
            }
        });
    }
}
