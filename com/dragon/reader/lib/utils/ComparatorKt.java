package com.dragon.reader.lib.utils;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class ComparatorKt {
    public static final Comparator<Integer> getIntDescentComparator() {
        return new Comparator<Integer>() { // from class: X.0LP7
            @Override // java.util.Comparator
            public final int compare(Integer num, Integer num2) {
                Integer num3 = num;
                Integer num4 = num2;
                if (num3 == null) {
                    if (num4 == null) {
                        return 0;
                    }
                    return -1;
                }
                if (num4 == null) {
                    return 1;
                }
                return num4.intValue() - num3.intValue();
            }
        };
    }
}
