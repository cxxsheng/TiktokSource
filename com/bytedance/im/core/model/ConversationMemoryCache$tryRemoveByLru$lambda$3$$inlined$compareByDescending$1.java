package com.bytedance.im.core.model;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes.dex */
public final class ConversationMemoryCache$tryRemoveByLru$lambda$3$$inlined$compareByDescending$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Pair) t3).getFirst(), (Comparable) ((Pair) t2).getFirst());
    }
}
