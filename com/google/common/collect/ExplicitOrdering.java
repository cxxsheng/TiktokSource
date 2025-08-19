package com.google.common.collect;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.Ordering;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes39.dex */
public final class ExplicitOrdering<T> extends Ordering<T> implements Serializable {
    public static final long serialVersionUID = 0;
    public final ImmutableMap<T, Integer> rankMap;

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ordering.explicit(");
        sb.append(this.rankMap.keySet());
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public ExplicitOrdering(List<T> list) {
        this(Maps.LIZ(list));
    }

    public ExplicitOrdering(ImmutableMap<T, Integer> immutableMap) {
        this.rankMap = immutableMap;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.rankMap.equals(((ExplicitOrdering) obj).rankMap);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t2, T t3) {
        Integer num = this.rankMap.get(t2);
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = this.rankMap.get(t3);
            if (num2 != null) {
                return iIntValue - num2.intValue();
            }
            throw new Ordering.IncomparableValueException(t3);
        }
        throw new Ordering.IncomparableValueException(t2);
    }
}
