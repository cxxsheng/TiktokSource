package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import X.AnonymousClass1818;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* loaded from: classes39.dex */
public class MutableMapProxy<A, K, V> extends AbstractMutableMap<K, V> implements Serializable {
    public final transient Map<K, V> cachedElements;
    public final Set<Map.Entry<K, V>> entries;
    public final Map<K, A> map;
    public final transient Function1<A, V> mapElement;
    public final transient Function1<V, A> unmapElement;

    public static final class EntryImpl<K, V> implements Map.Entry<K, V>, Serializable, KMutableMap.Entry {
        public final K key;
        public V value;

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            K key = getKey();
            int iHashCode2 = 0;
            if (key != null) {
                iHashCode = key.hashCode();
            } else {
                iHashCode = 0;
            }
            int i = iHashCode * 31;
            V value = getValue();
            if (value != null) {
                iHashCode2 = value.hashCode();
            }
            return i + iHashCode2;
        }

        @Override // java.util.Map.Entry
        public void setValue(V v) {
            this.value = v;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V value = getValue();
            setValue((EntryImpl<K, V>) v);
            return value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!TypeIntrinsics.isMutableMapEntry(obj)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!Intrinsics.areEqual(getKey(), entry.getKey()) || !Intrinsics.areEqual(getValue(), entry.getValue())) {
                return false;
            }
            return true;
        }

        public EntryImpl(K k, V v) {
            this.key = k;
            this.value = v;
        }
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<Map.Entry<K, V>> getEntries() {
        return this.entries;
    }

    public final Map<K, A> getMap() {
        return this.map;
    }

    public final class a extends AbstractMutableSet<Map.Entry<K, V>> {
        public final Set<Map.Entry<K, A>> a;
        public final Set<Map.Entry<K, V>> b;
        public final /* synthetic */ MutableMapProxy<A, K, V> c;

        /* renamed from: com.bytedance.tools.kcp.modelx.runtime.internal.util.MutableMapProxy$a$a, reason: collision with other inner class name */
        public final class C0134a implements Iterator<Map.Entry<K, V>>, KMutableIterator {
            public final Iterator<Map.Entry<K, A>> a;
            public final /* synthetic */ MutableMapProxy<A, K, V>.a b;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.a.remove();
            }

            @Override // java.util.Iterator
            public final Object next() {
                return new AnonymousClass1818(this, this.a.next());
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0134a(a aVar, Iterator<? extends Map.Entry<K, A>> iterator) {
                Intrinsics.checkNotNullParameter(iterator, "iterator");
                this.b = aVar;
                this.a = iterator;
            }
        }

        @Override // kotlin.collections.AbstractMutableSet
        public final int getSize() {
            return this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            this.a.clear();
            this.c.cachedElements.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new C0134a(this, this.a.iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object element) {
            if (!TypeIntrinsics.isMutableMapEntry(element)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(element, "element");
            return this.b.contains(element);
        }

        @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            Map.Entry<K, V> element = (Map.Entry) obj;
            Intrinsics.checkNotNullParameter(element, "element");
            if (this.b.add(element)) {
                this.a.add(new EntryImpl(element.getKey(), this.c.unmapElement.invoke(element.getValue())));
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (!TypeIntrinsics.isMutableMapEntry(obj)) {
                return false;
            }
            Map.Entry element = (Map.Entry) obj;
            Intrinsics.checkNotNullParameter(element, "element");
            if (!this.b.remove(element)) {
                return false;
            }
            this.a.remove(new EntryImpl(element.getKey(), this.c.unmapElement.invoke(element.getValue())));
            return true;
        }

        public a(MutableMapProxy mutableMapProxy, Set<Map.Entry<K, A>> entries, Set<Map.Entry<K, V>> cacheEntries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(cacheEntries, "cacheEntries");
            this.c = mutableMapProxy;
            this.a = entries;
            this.b = cacheEntries;
        }
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<K> getKeys() {
        return this.map.keySet();
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int getSize() {
        return this.map.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.map.clear();
        this.cachedElements.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.map.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.cachedElements.containsValue(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        A aRemove = this.map.remove(obj);
        V vRemove = this.cachedElements.remove(obj);
        if (vRemove == null) {
            if (aRemove == null) {
                return null;
            }
            return this.mapElement.invoke(aRemove);
        }
        return vRemove;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        V v = this.cachedElements.get(obj);
        if (v != null) {
            return v;
        }
        A a2 = this.map.get(obj);
        if (a2 == null) {
            return null;
        }
        V vInvoke = this.mapElement.invoke(a2);
        this.cachedElements.put(obj, vInvoke);
        return vInvoke;
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Object objPut = this.map.put(key, this.unmapElement.invoke(value));
        V vPut = this.cachedElements.put(key, value);
        if (vPut == null) {
            if (objPut != null) {
                return (V) this.mapElement.invoke(objPut);
            }
            return null;
        }
        return vPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MutableMapProxy(Map<K, A> map, Function1<? super A, ? extends V> mapElement, Function1<? super V, ? extends A> unmapElement) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mapElement, "mapElement");
        Intrinsics.checkNotNullParameter(unmapElement, "unmapElement");
        this.map = map;
        this.mapElement = mapElement;
        this.unmapElement = unmapElement;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.cachedElements = linkedHashMap;
        this.entries = new a(this, map.entrySet(), linkedHashMap.entrySet());
    }
}
