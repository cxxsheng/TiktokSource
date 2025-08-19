package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import X.AnonymousClass1817;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractMap;
import kotlin.collections.AbstractSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes39.dex */
public class MapProxy<A, K, V> extends AbstractMap<K, V> implements Serializable {
    public final transient Map<K, V> a;
    public final Set<Map.Entry<K, V>> entries;
    public final Map<K, A> map;
    public final transient Function1<A, V> mapElement;

    @Override // kotlin.collections.AbstractMap
    public Set<Map.Entry<K, V>> getEntries() {
        return this.entries;
    }

    public final Map<K, A> getMap() {
        return this.map;
    }

    public final class a extends AbstractSet<Map.Entry<? extends K, ? extends V>> {
        public final Set<Map.Entry<K, A>> a;
        public final Set<Map.Entry<K, V>> b;
        public final /* synthetic */ MapProxy<A, K, V> c;

        /* renamed from: com.bytedance.tools.kcp.modelx.runtime.internal.util.MapProxy$a$a, reason: collision with other inner class name */
        public final class C0133a implements Iterator<Map.Entry<? extends K, ? extends V>>, KMappedMarker {
            public final Iterator<Map.Entry<K, A>> a;
            public final /* synthetic */ MapProxy<A, K, V>.a b;

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                return new AnonymousClass1817(this, this.a.next());
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0133a(a aVar, Iterator<? extends Map.Entry<? extends K, ? extends A>> iterator) {
                Intrinsics.checkNotNullParameter(iterator, "iterator");
                this.b = aVar;
                this.a = iterator;
            }
        }

        @Override // kotlin.collections.AbstractCollection
        public final int getSize() {
            return this.a.size();
        }

        @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new C0133a(this, this.a.iterator());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object element) {
            if (!(element instanceof Map.Entry)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(element, "element");
            return this.b.contains(element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(MapProxy mapProxy, Set<? extends Map.Entry<? extends K, ? extends A>> entries, Set<? extends Map.Entry<? extends K, ? extends V>> cacheEntries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(cacheEntries, "cacheEntries");
            this.c = mapProxy;
            this.a = entries;
            this.b = cacheEntries;
        }
    }

    @Override // kotlin.collections.AbstractMap
    public Set<K> getKeys() {
        return this.map.keySet();
    }

    @Override // kotlin.collections.AbstractMap
    public int getSize() {
        return this.map.size();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.map.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((LinkedHashMap) this.a).containsValue(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        V v = (V) ((LinkedHashMap) this.a).get(obj);
        if (v != null) {
            return v;
        }
        A a2 = this.map.get(obj);
        if (a2 == null) {
            return null;
        }
        V vInvoke = this.mapElement.invoke(a2);
        this.a.put(obj, vInvoke);
        return vInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapProxy(Map<K, ? extends A> map, Function1<? super A, ? extends V> mapElement) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mapElement, "mapElement");
        this.map = map;
        this.mapElement = mapElement;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.entries = new a(this, map.entrySet(), linkedHashMap.entrySet());
    }
}
