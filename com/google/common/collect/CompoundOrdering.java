package com.google.common.collect;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes39.dex */
public final class CompoundOrdering<T> extends Ordering<T> implements Serializable {
    public static final long serialVersionUID = 0;
    public final Comparator<? super T>[] comparators;

    public int hashCode() {
        return Arrays.hashCode(this.comparators);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ordering.compound(");
        sb.append(Arrays.toString(this.comparators));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.comparators, ((CompoundOrdering) obj).comparators);
        }
        return false;
    }

    public CompoundOrdering(Iterable<? extends Comparator<? super T>> iterable) {
        Collection arrayList;
        Comparator[] comparatorArr = new Comparator[0];
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            Iterator<? extends Comparator<? super T>> it = iterable.iterator();
            arrayList = new ArrayList();
            Iterators.LIZ(arrayList, it);
        }
        this.comparators = (Comparator[]) arrayList.toArray(comparatorArr);
    }

    public CompoundOrdering(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.comparators = new Comparator[]{comparator, comparator2};
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t2, T t3) {
        int i = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.comparators;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(t2, t3);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }
}
