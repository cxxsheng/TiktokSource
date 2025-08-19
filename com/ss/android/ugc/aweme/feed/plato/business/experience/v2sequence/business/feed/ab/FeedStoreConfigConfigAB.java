package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import X.C886203Rp;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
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
import kotlin.jvm.functions.Function0;

@ABKey("fanta_feed_store_config")
/* loaded from: classes.dex */
public final class FeedStoreConfigConfigAB implements SceneStoreConfigProvider {
    public static final FeedStoreConfigConfigAB LIZIZ = new FeedStoreConfigConfigAB();

    @Group(isDefault = true, value = "default")
    public static final FeedStoreConfigConfig LIZJ;
    public static final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfigProvider
    public final List<SceneStoreConfig> getConfigs() {
        Collection<SceneStoreConfig> collectionValues;
        List<SceneStoreConfig> list;
        Map<String, SceneStoreConfig> configMap = ((FeedStoreConfigConfig) LIZLLL.getValue()).getConfigMap();
        if (configMap == null || (collectionValues = configMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    static {
        C886203Rp c886203Rp = C886203Rp.LIZ;
        LIZJ = new FeedStoreConfigConfig(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("single_feed_siz", new SceneStoreConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "."}), 5, null, 0))));
        LIZLLL = LazyKt__LazyJVMKt.lazy((FeedStoreConfigConfigAB$abConfig$2) new Function0<FeedStoreConfigConfig>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedStoreConfigConfigAB$abConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedStoreConfigConfig invoke() {
                ABManager aBManager = ABManager.getInstance();
                FeedStoreConfigConfig feedStoreConfigConfig = FeedStoreConfigConfigAB.LIZJ;
                FeedStoreConfigConfig feedStoreConfigConfig2 = (FeedStoreConfigConfig) aBManager.getValueSafely(true, "fanta_feed_store_config", 31744, FeedStoreConfigConfig.class, feedStoreConfigConfig);
                if (feedStoreConfigConfig2 == null) {
                    FeedStoreConfigConfigAB feedStoreConfigConfigAB = FeedStoreConfigConfigAB.LIZIZ;
                    return feedStoreConfigConfig;
                }
                return feedStoreConfigConfig2;
            }
        });
    }
}
