package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedEvaluateConfigV2Kt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateConfigV2Kt$useV2Scenes$2) new Function0<Set<String>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfigV2Kt$useV2Scenes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<String> invoke() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, (Object[]) FeedEvaluateUseV2Config.LIZIZ.getValue());
            linkedHashSet.addAll(((Map) FeedEvaluateUseV2ConfigMap.LIZIZ.getValue()).keySet());
            return linkedHashSet;
        }
    });
}
