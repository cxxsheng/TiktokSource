package com.ss.android.ugc.nimbleworker.task;

import java.util.concurrent.Callable;

/* loaded from: classes21.dex */
public class RunnableSessionCallableComparable<V> extends RunnableSessionCallableWrapper<V> implements Comparable {
    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Object origin = getOrigin();
        if (origin instanceof Comparable) {
            if (obj instanceof Wrapper) {
                return ((Comparable) origin).compareTo(((Wrapper) obj).getOrigin());
            }
            return ((Comparable) origin).compareTo(obj);
        }
        return 0;
    }

    public RunnableSessionCallableComparable(String str, Callable<V> callable, long j, long j2, long j3, long j4) {
        super(str, callable, j, j2, j3, j4);
    }
}
