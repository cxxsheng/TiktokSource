package kotlin.collections;

import java.util.Iterator;

/* loaded from: classes13.dex */
public interface Grouping<T, K> {
    K keyOf(T t2);

    Iterator<T> sourceIterator();
}
