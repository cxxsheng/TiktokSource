package com.google.common.collect;

import X.AbstractC212711185y;
import X.C185A;
import X.C185B;
import X.C185H;
import X.C185I;
import X.C185J;
import X.C185K;
import X.C185L;
import X.C185M;
import X.C185Q;
import X.C212686184z;
import X.InterfaceC212708185v;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.ImmutableEntry;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes39.dex */
public abstract class AbstractMapBasedMultimap<K, V> extends C185M<K, V> implements Serializable {
    public static final long serialVersionUID = 2447537837011683357L;
    public transient Map<K, Collection<V>> map;
    public transient int totalSize;

    public abstract Collection<V> createCollection();

    public Map<K, Collection<V>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.totalSize;
    }

    public class c extends C185B<K, Collection<V>> {
        public final transient Map<K, Collection<V>> c;

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.c.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.c.toString();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            Map<K, Collection<V>> map = this.c;
            AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
            if (map == abstractMapBasedMultimap.map) {
                abstractMapBasedMultimap.clear();
            } else {
                Iterators.LIZIZ(new C185A(this));
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            Map<K, Collection<V>> map = this.c;
            Preconditions.checkNotNull(map);
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(Object obj) {
            if (this != obj && !this.c.equals(obj)) {
                return false;
            }
            return true;
        }

        public final Map.Entry<K, Collection<V>> LIZ(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return new ImmutableEntry(key, AbstractMapBasedMultimap.this.wrapCollection(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            Collection<V> collection = (Collection) Maps.LIZIZ(obj, this.c);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.wrapCollection(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            Collection<V> collectionRemove = this.c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionCreateCollection = AbstractMapBasedMultimap.this.createCollection();
            collectionCreateCollection.addAll(collectionRemove);
            AbstractMapBasedMultimap.this.totalSize -= collectionRemove.size();
            collectionRemove.clear();
            return collectionCreateCollection;
        }

        public c(Map<K, Collection<V>> map) {
            this.c = map;
        }
    }

    public class e extends C212686184z<K, Collection<V>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Iterators.LIZIZ(iterator());
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.a.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            final Iterator<Map.Entry<K, V>> it = this.a.entrySet().iterator();
            return new Iterator<K>() { // from class: X.184y
                public Map.Entry<K, Collection<V>> a;

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public final K next() {
                    Map.Entry<K, Collection<V>> entry = (Map.Entry) it.next();
                    this.a = entry;
                    return entry.getKey();
                }

                @Override // java.util.Iterator
                public final void remove() {
                    boolean z;
                    if (this.a != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C185E.LIZJ(z);
                    Collection collection = (Collection) this.a.getValue();
                    it.remove();
                    AbstractMapBasedMultimap.this.totalSize -= collection.size();
                    collection.clear();
                    this.a = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return this.a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            if (this != obj && !this.a.keySet().equals(obj)) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Collection collection = (Collection) this.a.remove(obj);
            if (collection == null) {
                return false;
            }
            int size = collection.size();
            collection.clear();
            AbstractMapBasedMultimap.this.totalSize -= size;
            if (size <= 0) {
                return false;
            }
            return true;
        }

        public e(Map<K, Collection<V>> map) {
            super(map);
        }
    }

    public class i extends AbstractMapBasedMultimap<K, V>.c implements SortedMap<K, Collection<V>> {
        public SortedSet<K> e;

        public SortedMap<K, Collection<V>> LIZLLL() {
            return (SortedMap) this.c;
        }

        public SortedSet<K> LIZIZ() {
            return new j(LIZLLL());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.c, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.e;
            if (sortedSet == null) {
                SortedSet<K> sortedSetLIZIZ = LIZIZ();
                this.e = sortedSetLIZIZ;
                return sortedSetLIZIZ;
            }
            return sortedSet;
        }

        @Override // java.util.SortedMap
        public final Comparator<? super K> comparator() {
            return LIZLLL().comparator();
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return LIZLLL().firstKey();
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return LIZLLL().lastKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new i(LIZLLL().headMap(k));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new i(LIZLLL().tailMap(k));
        }

        public i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new i(LIZLLL().subMap(k, k2));
        }
    }

    public class j extends AbstractMapBasedMultimap<K, V>.e implements SortedSet<K> {
        public SortedMap<K, Collection<V>> LIZ() {
            return (SortedMap) this.a;
        }

        @Override // java.util.SortedSet
        public final Comparator<? super K> comparator() {
            return LIZ().comparator();
        }

        @Override // java.util.SortedSet
        public final K first() {
            return LIZ().firstKey();
        }

        @Override // java.util.SortedSet
        public final K last() {
            return LIZ().lastKey();
        }

        public SortedSet<K> headSet(K k) {
            return new j(LIZ().headMap(k));
        }

        public SortedSet<K> tailSet(K k) {
            return new j(LIZ().tailMap(k));
        }

        public j(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new j(LIZ().subMap(k, k2));
        }
    }

    @Override // X.C185M
    public Map<K, Collection<V>> createAsMap() {
        return new c(this.map);
    }

    @Override // X.C185M
    public Set<K> createKeySet() {
        return new e(this.map);
    }

    @Override // X.C185M
    public InterfaceC212708185v<K> createKeys() {
        return new AbstractC212711185y<K>(this) { // from class: X.185N
            public final Multimap<K, V> c;

            @Override // X.AbstractC212711185y, java.util.AbstractCollection, java.util.Collection
            public final void clear() {
                this.c.clear();
            }

            @Override // X.AbstractC212711185y
            public final Iterator<K> elementIterator() {
                throw new AssertionError("should never be called");
            }

            @Override // X.AbstractC212711185y, X.InterfaceC212708185v
            public final Set<K> elementSet() {
                return this.c.keySet();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
            public final int size() {
                return this.c.size();
            }

            @Override // X.AbstractC212711185y
            public final int distinctElements() {
                return this.c.asMap().size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public final Iterator<K> iterator() {
                return new C185S(this.c.entries().iterator());
            }

            @Override // X.AbstractC212711185y
            public final Iterator<InterfaceC212706185t<K>> entryIterator() {
                final Iterator<Map.Entry<K, Collection<V>>> it = this.c.asMap().entrySet().iterator();
                return new AbstractC212693185g<Map.Entry<K, Collection<V>>, InterfaceC212706185t<K>>(it) { // from class: X.185T
                    @Override // X.AbstractC212693185g
                    public final Object LIZ(Object obj) {
                        final Map.Entry entry = (Map.Entry) obj;
                        return new AbstractC212705185s<Object>() { // from class: X.185V
                            @Override // X.InterfaceC212706185t
                            public final Object getElement() {
                                return entry.getKey();
                            }

                            @Override // X.InterfaceC212706185t
                            public final int getCount() {
                                return ((Collection) entry.getValue()).size();
                            }
                        };
                    }
                };
            }

            {
                this.c = this;
            }

            @Override // X.AbstractC212711185y, java.util.AbstractCollection, java.util.Collection, X.InterfaceC212708185v
            public final boolean contains(Object obj) {
                return this.c.containsKey(obj);
            }

            @Override // X.InterfaceC212708185v
            public final int count(Object obj) {
                Collection collection = (Collection) Maps.LIZIZ(obj, this.c.asMap());
                if (collection == null) {
                    return 0;
                }
                return collection.size();
            }

            @Override // X.AbstractC212711185y, X.InterfaceC212708185v
            public final int remove(Object obj, int i2) {
                C185E.LIZIZ(i2, "occurrences");
                if (i2 == 0) {
                    return count(obj);
                }
                Collection collection = (Collection) Maps.LIZIZ(obj, this.c.asMap());
                if (collection == null) {
                    return 0;
                }
                int size = collection.size();
                if (i2 >= size) {
                    collection.clear();
                } else {
                    Iterator it = collection.iterator();
                    for (int i3 = 0; i3 < i2; i3++) {
                        it.next();
                        it.remove();
                    }
                }
                return size;
            }
        };
    }

    @Override // X.C185M
    public Collection<V> createValues() {
        return new AbstractCollection<V>() { // from class: X.185P
            @Override // java.util.AbstractCollection, java.util.Collection
            public final void clear() {
                this.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public final Iterator<V> iterator() {
                return this.valueIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public final int size() {
                return this.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public final boolean contains(Object obj) {
                return this.containsValue(obj);
            }
        };
    }

    @Override // X.C185M, com.google.common.collect.Multimap
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // X.C185M
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new AbstractMapBasedMultimap<K, V>.d<Map.Entry<K, V>>(this) { // from class: X.185C
            {
                super();
            }

            @Override // com.google.common.collect.AbstractMapBasedMultimap.d
            public final Object LIZ(Object obj, Object obj2) {
                return new ImmutableEntry(obj, obj2);
            }
        };
    }

    @Override // X.C185M
    public Iterator<V> valueIterator() {
        return new AbstractMapBasedMultimap<K, V>.d<V>(this) { // from class: X.185D
            @Override // com.google.common.collect.AbstractMapBasedMultimap.d
            public final V LIZ(K k2, V v) {
                return v;
            }

            {
                super();
            }
        };
    }

    @Override // X.C185M, com.google.common.collect.Multimap
    public Collection<V> values() {
        return super.values();
    }

    public class k extends AbstractCollection<V> {
        public final K a;
        public Collection<V> b;
        public final AbstractMapBasedMultimap<K, V>.k c;
        public final Collection<V> d;

        public class a implements Iterator<V> {
            public final Iterator<V> a;
            public final Collection<V> b;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                LIZ();
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public final V next() {
                LIZ();
                return this.a.next();
            }

            public final void LIZ() {
                k.this.LIZLLL();
                if (k.this.b == this.b) {
                } else {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.a.remove();
                k kVar = k.this;
                AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
                abstractMapBasedMultimap.totalSize--;
                kVar.LJ();
            }

            public a() {
                Collection<V> collection = k.this.b;
                this.b = collection;
                this.a = AbstractMapBasedMultimap.iteratorOrListIterator(collection);
            }

            public a(Iterator<V> it) {
                this.b = k.this.b;
                this.a = it;
            }
        }

        @Override // java.util.Collection
        public final int hashCode() {
            LIZLLL();
            return this.b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            LIZLLL();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            LIZLLL();
            return this.b.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            LIZLLL();
            return this.b.toString();
        }

        public final void LIZ() {
            AbstractMapBasedMultimap<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.LIZ();
            } else {
                AbstractMapBasedMultimap.this.map.put(this.a, this.b);
            }
        }

        public final void LJ() {
            AbstractMapBasedMultimap<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.LJ();
            } else {
                if (!this.b.isEmpty()) {
                    return;
                }
                AbstractMapBasedMultimap.this.map.remove(this.a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.b.clear();
            AbstractMapBasedMultimap.this.totalSize -= size;
            LJ();
        }

        public final void LIZLLL() {
            Collection<V> collection;
            AbstractMapBasedMultimap<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.LIZLLL();
                if (this.c.b != this.d) {
                    throw new ConcurrentModificationException();
                }
            } else if (this.b.isEmpty() && (collection = AbstractMapBasedMultimap.this.map.get(this.a)) != null) {
                this.b = collection;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            LIZLLL();
            return this.b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            LIZLLL();
            return this.b.containsAll(collection);
        }

        @Override // java.util.Collection
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            LIZLLL();
            return this.b.equals(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v) {
            LIZLLL();
            boolean zIsEmpty = this.b.isEmpty();
            boolean zAdd = this.b.add(v);
            if (zAdd) {
                AbstractMapBasedMultimap.this.totalSize++;
                if (zIsEmpty) {
                    LIZ();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            LIZLLL();
            boolean zRemove = this.b.remove(obj);
            if (zRemove) {
                AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
                abstractMapBasedMultimap.totalSize--;
                LJ();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.b.addAll(collection);
            if (zAddAll) {
                int size2 = this.b.size();
                AbstractMapBasedMultimap.this.totalSize += size2 - size;
                if (size == 0) {
                    LIZ();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.b.removeAll(collection);
            if (zRemoveAll) {
                int size2 = this.b.size();
                AbstractMapBasedMultimap.this.totalSize += size2 - size;
                LJ();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            Preconditions.checkNotNull(collection);
            int size = size();
            boolean zRetainAll = this.b.retainAll(collection);
            if (zRetainAll) {
                int size2 = this.b.size();
                AbstractMapBasedMultimap.this.totalSize += size2 - size;
                LJ();
            }
            return zRetainAll;
        }

        public k(K k, Collection<V> collection, AbstractMapBasedMultimap<K, V>.k kVar) {
            Collection<V> collection2;
            this.a = k;
            this.b = collection;
            this.c = kVar;
            if (kVar == null) {
                collection2 = null;
            } else {
                collection2 = kVar.b;
            }
            this.d = collection2;
        }
    }

    @Override // X.C185M
    public Collection<Map.Entry<K, V>> createEntries() {
        if (this instanceof C185Q) {
            return new C185L(this);
        }
        return new C185M.a();
    }

    public Collection<V> createUnmodifiableEmptyCollection() {
        return (Collection<V>) unmodifiableCollectionSubclass(createCollection());
    }

    public abstract class d<T> implements Iterator<T> {
        public final Iterator<Map.Entry<K, Collection<V>>> a;
        public K b = null;
        public Collection<V> c = null;
        public Iterator<V> d = Iterators.EmptyModifiableIterator.INSTANCE;

        public abstract T LIZ(K k, V v);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (!this.a.hasNext() && !this.d.hasNext()) {
                return false;
            }
            return true;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.d.remove();
            if (this.c.isEmpty()) {
                this.a.remove();
            }
            AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
            abstractMapBasedMultimap.totalSize--;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getKey();
                Collection<V> value = next.getValue();
                this.c = value;
                this.d = value.iterator();
            }
            return LIZ(this.b, this.d.next());
        }

        public d() {
            this.a = AbstractMapBasedMultimap.this.map.entrySet().iterator();
        }
    }

    public class l extends AbstractMapBasedMultimap<K, V>.k implements List<V> {
        @Override // java.util.List
        public final ListIterator<V> listIterator() {
            LIZLLL();
            return new C185H(this);
        }

        @Override // java.util.List
        public final V get(int i) {
            LIZLLL();
            return (V) ((List) this.b).get(i);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            LIZLLL();
            return ((List) this.b).indexOf(obj);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            LIZLLL();
            return ((List) this.b).lastIndexOf(obj);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator(int i) {
            LIZLLL();
            return new C185H(this, i);
        }

        @Override // java.util.List
        public final V remove(int i) {
            LIZLLL();
            V v = (V) ((List) this.b).remove(i);
            AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
            abstractMapBasedMultimap.totalSize--;
            LJ();
            return v;
        }

        @Override // java.util.List
        public final V set(int i, V v) {
            LIZLLL();
            return (V) ((List) this.b).set(i, v);
        }

        @Override // java.util.List
        public final void add(int i, V v) {
            LIZLLL();
            boolean zIsEmpty = this.b.isEmpty();
            ((List) this.b).add(i, v);
            AbstractMapBasedMultimap.this.totalSize++;
            if (zIsEmpty) {
                LIZ();
            }
        }

        @Override // java.util.List
        public final List<V> subList(int i, int i2) {
            LIZLLL();
            AbstractMapBasedMultimap abstractMapBasedMultimap = AbstractMapBasedMultimap.this;
            K k = this.a;
            List<V> listSubList = ((List) this.b).subList(i, i2);
            AbstractMapBasedMultimap<K, V>.k kVar = this.c;
            if (kVar == null) {
                kVar = this;
            }
            return abstractMapBasedMultimap.wrapList(k, listSubList, kVar);
        }

        @Override // java.util.List
        public final boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = ((List) this.b).addAll(i, collection);
            if (zAddAll) {
                int size2 = this.b.size();
                AbstractMapBasedMultimap.this.totalSize += size2 - size;
                if (size == 0) {
                    LIZ();
                }
            }
            return zAddAll;
        }

        public l(K k, List<V> list, AbstractMapBasedMultimap<K, V>.k kVar) {
            super(k, list, kVar);
        }
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        Iterator<Collection<V>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    public final Map<K, Collection<V>> createMaybeNavigableAsMap() {
        Map<K, Collection<V>> map = this.map;
        if (map instanceof NavigableMap) {
            return new C185J(this, (NavigableMap) this.map);
        }
        if (map instanceof SortedMap) {
            return new i((SortedMap) this.map);
        }
        return new c(this.map);
    }

    public final Set<K> createMaybeNavigableKeySet() {
        Map<K, Collection<V>> map = this.map;
        if (map instanceof NavigableMap) {
            return new C185K(this, (NavigableMap) this.map);
        }
        if (map instanceof SortedMap) {
            return new j((SortedMap) this.map);
        }
        return new e(this.map);
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    public Collection<V> createCollection(K k2) {
        return createCollection();
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    public AbstractMapBasedMultimap(Map<K, Collection<V>> map) {
        Preconditions.checkArgument(map.isEmpty());
        this.map = map;
    }

    public static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        if (collection instanceof List) {
            return ((List) collection).listIterator();
        }
        return collection.iterator();
    }

    private Collection<V> getOrCreateCollection(K k2) {
        Collection<V> collection = this.map.get(k2);
        if (collection == null) {
            Collection<V> collectionCreateCollection = createCollection(k2);
            this.map.put(k2, collectionCreateCollection);
            return collectionCreateCollection;
        }
        return collection;
    }

    @Override // com.google.common.collect.Multimap
    public Collection<V> get(K k2) {
        Collection<V> collectionCreateCollection = this.map.get(k2);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(k2);
        }
        return wrapCollection(k2, collectionCreateCollection);
    }

    public void removeValuesForKey(Object obj) {
        Collection<V> collectionRemove;
        Map<K, Collection<V>> map = this.map;
        Preconditions.checkNotNull(map);
        try {
            collectionRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            collectionRemove = null;
        }
        Collection<V> collection = collectionRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    @Override // com.google.common.collect.Multimap
    public Collection<V> removeAll(Object obj) {
        Collection<V> collectionRemove = this.map.remove(obj);
        if (collectionRemove == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collectionRemove);
        this.totalSize -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final void setMap(Map<K, Collection<V>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<V> collection : map.values()) {
            Preconditions.checkArgument(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    public Collection<V> wrapCollection(K k2, Collection<V> collection) {
        return new k(k2, collection, null);
    }

    @Override // X.C185M, com.google.common.collect.Multimap
    public boolean put(K k2, V v) {
        Collection<V> collection = this.map.get(k2);
        if (collection == null) {
            Collection<V> collectionCreateCollection = createCollection(k2);
            if (collectionCreateCollection.add(v)) {
                this.totalSize++;
                this.map.put(k2, collectionCreateCollection);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        }
        if (collection.add(v)) {
            this.totalSize++;
            return true;
        }
        return false;
    }

    @Override // X.C185M, com.google.common.collect.Multimap
    public Collection<V> replaceValues(K k2, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k2);
        }
        Collection<V> orCreateCollection = getOrCreateCollection(k2);
        Collection<V> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(orCreateCollection);
        this.totalSize -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it.hasNext()) {
            if (orCreateCollection.add(it.next())) {
                this.totalSize++;
            }
        }
        return (Collection<V>) unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final List<V> wrapList(K k2, List<V> list, AbstractMapBasedMultimap<K, V>.k kVar) {
        if (list instanceof RandomAccess) {
            return new C185I(this, k2, list, kVar);
        }
        return new l(k2, list, kVar);
    }
}
