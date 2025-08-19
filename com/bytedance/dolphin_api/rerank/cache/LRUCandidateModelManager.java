package com.bytedance.dolphin_api.rerank.cache;

import X.C13F2;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LRUCandidateModelManager<ORIGIN_MODEL> implements C13F2<BaseRankModel<ORIGIN_MODEL>> {
    public final LRUCandidateModelManager$candidatePool$1 LIZ = new LRUCandidateModelManager$candidatePool$1(30);

    @Override // X.C13F2
    public final List<BaseRankModel<ORIGIN_MODEL>> LJFF() {
        Collection<BaseRankModel<ORIGIN_MODEL>> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "candidatePool.values");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // X.C13F2
    public final boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.containsKey((Object) key);
    }

    @Override // X.C13F2
    public final BaseRankModel LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (BaseRankModel) this.LIZ.remove((Object) key);
    }

    @Override // X.C13F2
    public final BaseRankModel LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (BaseRankModel) this.LIZ.get((Object) key);
    }

    @Override // X.C13F2
    public final void LIZ(Object obj) {
        BaseRankModel model = (BaseRankModel) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.put(model.getId(), model);
    }

    @Override // X.C13F2
    public final void LIZJ(HashSet<String> sourceSet) {
        Intrinsics.checkNotNullParameter(sourceSet, "sourceSet");
        Set<String> setKeySet = this.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "candidatePool.keys");
        sourceSet.retainAll(setKeySet);
        Iterator<String> it = sourceSet.iterator();
        while (it.hasNext()) {
            this.LIZ.remove((Object) it.next());
        }
    }
}
