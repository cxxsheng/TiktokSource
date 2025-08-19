package com.ss.android.ugc.aweme.im.security.privicy;

import X.InterfaceC1633530sVA;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes27.dex */
public final class ExpireLinkList<T, U> extends LinkedHashMap<T, U> {
    public final InterfaceC1633530sVA<T, U> expireHandler;

    public ExpireLinkList() {
        this(null);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<T, U>> entrySet() {
        return (Set<Map.Entry<T, U>>) getEntries();
    }

    public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Object> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<T> keySet() {
        return (Set<T>) getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<U> values() {
        return (Collection<U>) getValues();
    }

    public ExpireLinkList(InterfaceC1633530sVA<T, U> interfaceC1633530sVA) {
        this.expireHandler = interfaceC1633530sVA;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<T, U> entry) {
        if (entry != null && size() > 50) {
            InterfaceC1633530sVA<T, U> interfaceC1633530sVA = this.expireHandler;
            if (interfaceC1633530sVA != null) {
                interfaceC1633530sVA.LIZ(entry);
            } else {
                remove(entry.getKey());
                return false;
            }
        }
        return false;
    }
}
