package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment;

import X.C881503Pu;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab.CommentLogFeatureConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab.CommentLogFeatureConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentLogFeatureConfigProvider implements LogFeatureConfigProvider {
    public static CommentLogFeatureConfigProvider LIZ() {
        return new CommentLogFeatureConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider
    public final List<LogFeatureProviderConfig> getConfigs() {
        List<LogFeatureProviderConfig> listEmptyList;
        Collection<LogFeatureProviderConfig> collectionValues;
        List<String> list = C881503Pu.LIZIZ;
        List<LogFeatureProviderConfig> list2 = C881503Pu.LIZLLL;
        CommentLogFeatureConfig commentLogFeatureConfig = CommentLogFeatureConfigAB.LIZ;
        Map<String, LogFeatureProviderConfig> configMap = ((CommentLogFeatureConfig) CommentLogFeatureConfigAB.LIZIZ.getValue()).getConfigMap();
        if (configMap == null || (collectionValues = configMap.values()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (LogFeatureProviderConfig logFeatureProviderConfig : listEmptyList) {
            linkedHashMap.put(logFeatureProviderConfig.getFeatureKey(), logFeatureProviderConfig.getLogEvent());
        }
        ArrayList arrayList = new ArrayList();
        for (LogFeatureProviderConfig logFeatureProviderConfig2 : list2) {
            Object obj = linkedHashMap.get(logFeatureProviderConfig2.getFeatureKey());
            if (obj == null || !Intrinsics.areEqual(obj, logFeatureProviderConfig2.getLogEvent())) {
                arrayList.add(logFeatureProviderConfig2);
            }
        }
        arrayList.addAll(listEmptyList);
        return arrayList;
    }
}
