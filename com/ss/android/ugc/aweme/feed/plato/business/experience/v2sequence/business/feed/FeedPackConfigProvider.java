package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed;

import X.AbstractC793902wg;
import X.C03ST;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedPackConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedPackConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSequenceAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes12.dex */
public final class FeedPackConfigProvider extends AbstractC793902wg {
    public static FeedPackConfigProvider LIZLLL() {
        return new FeedPackConfigProvider();
    }

    @Override // X.AbstractC793902wg
    public final boolean LIZ() {
        return FeedSequenceAB.LIZ();
    }

    @Override // X.AbstractC793902wg
    public final List<SequenceConfig> LIZIZ() {
        List<SequenceConfig> list = C03ST.LIZIZ;
        return C03ST.LIZIZ;
    }

    @Override // X.AbstractC793902wg
    public final List<SequenceConfig> LIZJ() {
        Collection<SequenceConfig> collectionValues;
        List<SequenceConfig> list;
        FeedPackConfig feedPackConfig = FeedPackConfigAB.LIZ;
        Map<String, SequenceConfig> configMap = ((FeedPackConfig) FeedPackConfigAB.LIZIZ.getValue()).getConfigMap();
        if (configMap == null || (collectionValues = configMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
