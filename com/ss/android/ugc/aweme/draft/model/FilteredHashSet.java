package com.ss.android.ugc.aweme.draft.model;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FilteredHashSet<T> extends HashSet<T> {
    public final Function1<T, Boolean> filter;

    public FilteredHashSet() {
        this(null);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilteredHashSet(Function1<? super T, Boolean> function1) {
        this.filter = function1;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t2) {
        Function1<T, Boolean> function1 = this.filter;
        if (function1 != null && !function1.invoke(t2).booleanValue()) {
            return false;
        }
        return super.add(t2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
        return true;
    }
}
