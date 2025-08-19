package com.huawei.hms.kit.awareness.barrier.internal.f;

import android.util.ArraySet;
import com.huawei.hms.kit.awareness.barrier.internal.f.d;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes43.dex */
public class d {
    public static <E> Set<E> a(Set<E> set) {
        ArraySet arraySet = new ArraySet();
        arraySet.addAll(set);
        return arraySet;
    }

    public static <E> Set<E> a(Set<E> set, final Set<E> set2) {
        if (set != null && set2 != null) {
            return (Set) set.stream().filter(new Predicate() { // from class: X.1BgX
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return d.a(set2, obj);
                }
            }).collect(Collectors.toSet());
        }
        com.huawei.hms.kit.awareness.b.a.c.b("CollectionsUtils", "s1 or s2 is null.", new Object[0]);
        return new ArraySet();
    }

    public static /* synthetic */ boolean a(Set set, Object obj) {
        return !set.contains(obj);
    }
}
