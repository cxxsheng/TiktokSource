package com.google.common.collect;

import X.AnonymousClass1869;
import X.C185F;
import X.C185R;
import X.C185X;
import X.C185Y;
import X.C186C;
import X.C186H;
import X.C212687185a;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes39.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements C185R<K, V> {
    public static final long serialVersionUID = 0;
    public transient ImmutableListMultimap<V, K> a;

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    public static <K, V> C186C<K, V> builder() {
        return new C186C<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.a;
        if (immutableListMultimap == null) {
            C186C c186cBuilder = builder();
            AnonymousClass1869 it = entries().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c186cBuilder.LJ(entry.getValue(), entry.getKey());
            }
            ImmutableListMultimap<V, K> immutableListMultimapLIZLLL = c186cBuilder.LIZLLL();
            immutableListMultimapLIZLLL.a = this;
            this.a = immutableListMultimapLIZLLL;
            return immutableListMultimapLIZLLL;
        }
        return immutableListMultimap;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        C185X.LIZIZ(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C186C c186c = new C186C();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            c186c.LIZJ(it.next());
        }
        return c186c.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> multimap) {
        if (multimap.isEmpty()) {
            return of();
        }
        if (multimap instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) multimap;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(multimap.asMap().entrySet(), null);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        if (immutableList == null) {
            return ImmutableList.of();
        }
        return immutableList;
    }

    private void readObject(ObjectInputStream objectInputStream) throws Throwable {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            C185F c185fBuilder = ImmutableMap.builder();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object object = objectInputStream.readObject();
                int i4 = objectInputStream.readInt();
                if (i4 > 0) {
                    C186H c186hBuilder = ImmutableList.builder();
                    int i5 = 0;
                    do {
                        c186hBuilder.LIZIZ(objectInputStream.readObject());
                        i5++;
                    } while (i5 < i4);
                    c185fBuilder.LIZIZ(object, c186hBuilder.LJ());
                    i2 += i4;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid value count ");
                    sb.append(i4);
                    throw new InvalidObjectException(StringBuilderCache.release(sb));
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
                        return;
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    }
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                }
            } catch (IllegalArgumentException e3) {
                throw new InvalidObjectException(e3.getMessage()).initCause(e3);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid key count ");
        sb2.append(i);
        throw new InvalidObjectException(StringBuilderCache.release(sb2));
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public ImmutableList<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ List replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, X.C185M, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListSortedCopyOf;
        if (collection.isEmpty()) {
            return of();
        }
        C185F c185f = new C185F(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            if (comparator == null) {
                immutableListSortedCopyOf = ImmutableList.copyOf((Collection) value);
            } else {
                immutableListSortedCopyOf = ImmutableList.sortedCopyOf(comparator, value);
            }
            if (!immutableListSortedCopyOf.isEmpty()) {
                c185f.LIZIZ(key, immutableListSortedCopyOf);
                size += immutableListSortedCopyOf.size();
            }
        }
        return new ImmutableListMultimap<>(c185f.LIZ(), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        C186C c186cBuilder = builder();
        c186cBuilder.LJ(k, v);
        return c186cBuilder.LIZLLL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        C186C c186cBuilder = builder();
        c186cBuilder.LJ(k, v);
        c186cBuilder.LJ(k2, v2);
        return c186cBuilder.LIZLLL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C186C c186cBuilder = builder();
        c186cBuilder.LJ(k, v);
        c186cBuilder.LJ(k2, v2);
        c186cBuilder.LJ(k3, v3);
        return c186cBuilder.LIZLLL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C186C c186cBuilder = builder();
        c186cBuilder.LJ(k, v);
        c186cBuilder.LJ(k2, v2);
        c186cBuilder.LJ(k3, v3);
        c186cBuilder.LJ(k4, v4);
        return c186cBuilder.LIZLLL();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C186C c186cBuilder = builder();
        c186cBuilder.LJ(k, v);
        c186cBuilder.LJ(k2, v2);
        c186cBuilder.LJ(k3, v3);
        c186cBuilder.LJ(k4, v4);
        c186cBuilder.LJ(k5, v5);
        return c186cBuilder.LIZLLL();
    }
}
