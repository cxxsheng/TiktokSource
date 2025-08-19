package com.bytedance.pia.nsr;

import X.C1233710i6I;
import X.C1249680iW3;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RecordsCache {
    public final int LIZ = 10;
    public final Map<C1233710i6I, C1249680iW3> LIZIZ = new HashMap(10);
    public final PriorityQueue<Pair<Long, C1233710i6I>> LIZJ = new PriorityQueue<>(10, new Comparator() { // from class: X.03SS
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Intrinsics.compare(((Number) ((Pair) obj).getFirst()).longValue(), ((Number) ((Pair) obj2).getFirst()).longValue());
        }
    });

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while ((!this.LIZJ.isEmpty()) && this.LIZJ.peek().getFirst().longValue() <= jCurrentTimeMillis) {
            ((HashMap) this.LIZIZ).remove(this.LIZJ.poll().getSecond());
        }
    }

    public final void LIZIZ(C1233710i6I entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        ((HashMap) this.LIZIZ).remove(entry);
        CollectionsKt__MutableCollectionsKt.removeAll(this.LIZJ, new ALambdaS911S0100000_27(entry, 4));
    }
}
