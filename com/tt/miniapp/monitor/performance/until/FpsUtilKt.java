package com.tt.miniapp.monitor.performance.until;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class FpsUtilKt {
    public static final <T extends Comparable<? super T>> T compactMinOrNull(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }
}
