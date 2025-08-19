package com.google.common.collect;

import X.AnonymousClass1869;
import X.C185F;
import X.C185Q;
import X.C185X;
import X.C185Y;
import X.C185Z;
import X.C186B;
import X.C186E;
import X.C186F;
import X.C212687185a;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes39.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements C185Q<K, V> {
    public static final long serialVersionUID = 0;
    public final transient ImmutableSet<V> a;
    public transient ImmutableSetMultimap<V, K> b;
    public transient ImmutableSet<Map.Entry<K, V>> c;

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableSetMultimap<K, V> b;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.b.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public AnonymousClass1869<Map.Entry<K, V>> iterator() {
            return this.b.entryIterator();
        }

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.b = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                return this.b.containsEntry(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    public static <K, V> C186B<K, V> builder() {
        return new C186B<>();
    }

    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.c;
        if (immutableSet == null) {
            EntrySet entrySet = new EntrySet(this);
            this.c = entrySet;
            return entrySet;
        }
        return immutableSet;
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.a;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.b;
        if (immutableSetMultimap == null) {
            C186B c186bBuilder = builder();
            Iterator it = entries().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c186bBuilder.LJ(entry.getValue(), entry.getKey());
            }
            ImmutableSetMultimap<V, K> immutableSetMultimapLIZLLL = c186bBuilder.LIZLLL();
            immutableSetMultimapLIZLLL.b = this;
            this.b = immutableSetMultimapLIZLLL;
            return immutableSetMultimapLIZLLL;
        }
        return immutableSetMultimap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        C185X.LIZIZ(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C186B c186b = new C186B();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            c186b.LIZJ(it.next());
        }
        return c186b.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> multimap) {
        Preconditions.checkNotNull(multimap);
        if (multimap.isEmpty()) {
            return of();
        }
        if (multimap instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) multimap;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(multimap.asMap().entrySet(), null);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public ImmutableSet<V> get(K k) {
        return (ImmutableSet) MoreObjects.firstNonNull(this.map.get(k), this.a);
    }

    private void readObject(ObjectInputStream objectInputStream) throws Throwable {
        Object objEmptySet;
        C186E c186f;
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            C185F c185fBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    if (comparator == null) {
                        c186f = new C186E();
                    } else {
                        c186f = new C186F(comparator);
                    }
                    int i5 = 0;
                    do {
                        c186f.LIZLLL(objectInputStream.readObject());
                        i5++;
                    } while (i5 < i4);
                    ImmutableSet immutableSetLJFF = c186f.LJFF();
                    if (immutableSetLJFF.size() == i4) {
                        c185fBuilder.LIZIZ(object, immutableSetLJFF);
                        i2 += i4;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Duplicate key-value pairs exist for key ");
                        sb.append(object);
                        throw new InvalidObjectException(StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Invalid value count ");
                    sb2.append(i4);
                    throw new InvalidObjectException(StringBuilderCache.release(sb2));
                }
            }
            try {
                ImmutableMap<K, V> immutableMapLIZ = c185fBuilder.LIZ();
                C185Y<ImmutableMultimap> c185y = C212687185a.LIZ;
                c185y.getClass();
                try {
                    c185y.LIZ.set(this, immutableMapLIZ);
                    C185Y<ImmutableMultimap> c185y2 = C212687185a.LIZIZ;
                    c185y2.getClass();
                    try {
                        c185y2.LIZ.set(this, Integer.valueOf(i2));
                        C185Y<ImmutableSetMultimap> c185y3 = C185Z.LIZ;
                        if (comparator == null) {
                            objEmptySet = ImmutableSet.of();
                        } else {
                            objEmptySet = ImmutableSortedSet.emptySet(comparator);
                        }
                        c185y3.getClass();
                        try {
                            c185y3.LIZ.set(this, objEmptySet);
                            return;
                        } catch (IllegalAccessException e) {
                            throw new AssertionError(e);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new AssertionError(e2);
                    }
                } catch (IllegalAccessException e3) {
                    throw new AssertionError(e3);
                }
            } catch (IllegalArgumentException e4) {
                throw new InvalidObjectException(e4.getMessage()).initCause(e4);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Invalid key count ");
        sb3.append(i);
        throw new InvalidObjectException(StringBuilderCache.release(sb3));
    }

    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public ImmutableSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Set replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        AbstractCollection abstractCollectionCopyOf;
        if (collection.isEmpty()) {
            return of();
        }
        C185F c185f = new C185F(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                abstractCollectionCopyOf = ImmutableSet.copyOf((Collection) value);
            } else {
                abstractCollectionCopyOf = ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) value);
            }
            if (!abstractCollectionCopyOf.isEmpty()) {
                c185f.LIZIZ(key, abstractCollectionCopyOf);
                size += abstractCollectionCopyOf.size();
            }
        }
        return new ImmutableSetMultimap<>(c185f.LIZ(), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        C186B c186bBuilder = builder();
        c186bBuilder.LJ(k, v);
        return c186bBuilder.LIZLLL();
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i, Comparator<? super V> comparator) {
        ImmutableSet<V> immutableSetEmptySet;
        super(immutableMap, i);
        if (comparator == null) {
            immutableSetEmptySet = ImmutableSet.of();
        } else {
            immutableSetEmptySet = ImmutableSortedSet.emptySet(comparator);
        }
        this.a = immutableSetEmptySet;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        C186B c186bBuilder = builder();
        c186bBuilder.LJ(k, v);
        c186bBuilder.LJ(k2, v2);
        return c186bBuilder.LIZLLL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C186B c186bBuilder = builder();
        c186bBuilder.LJ(k, v);
        c186bBuilder.LJ(k2, v2);
        c186bBuilder.LJ(k3, v3);
        return c186bBuilder.LIZLLL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C186B c186bBuilder = builder();
        c186bBuilder.LJ(k, v);
        c186bBuilder.LJ(k2, v2);
        c186bBuilder.LJ(k3, v3);
        c186bBuilder.LJ(k4, v4);
        return c186bBuilder.LIZLLL();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C186B c186bBuilder = builder();
        c186bBuilder.LJ(k, v);
        c186bBuilder.LJ(k2, v2);
        c186bBuilder.LJ(k3, v3);
        c186bBuilder.LJ(k4, v4);
        c186bBuilder.LJ(k5, v5);
        return c186bBuilder.LIZLLL();
    }
}
