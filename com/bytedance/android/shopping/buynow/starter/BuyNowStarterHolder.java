package com.bytedance.android.shopping.buynow.starter;

import X.InterfaceC352450Dl2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class BuyNowStarterHolder extends HashMap<String, InterfaceC352450Dl2> {
    public static final BuyNowStarterHolder INSTANCE = new BuyNowStarterHolder();

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, InterfaceC352450Dl2>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, InterfaceC352450Dl2>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<InterfaceC352450Dl2> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<InterfaceC352450Dl2> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(InterfaceC352450Dl2 interfaceC352450Dl2) {
        return super.containsValue((Object) interfaceC352450Dl2);
    }

    public /* bridge */ InterfaceC352450Dl2 get(String str) {
        return (InterfaceC352450Dl2) super.get((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof InterfaceC352450Dl2)) {
            return false;
        }
        return containsValue((InterfaceC352450Dl2) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ InterfaceC352450Dl2 remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ InterfaceC352450Dl2 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ InterfaceC352450Dl2 remove(String str) {
        return (InterfaceC352450Dl2) super.remove((Object) str);
    }

    public /* bridge */ InterfaceC352450Dl2 getOrDefault(String str, InterfaceC352450Dl2 interfaceC352450Dl2) {
        return (InterfaceC352450Dl2) super.getOrDefault((Object) str, (String) interfaceC352450Dl2);
    }

    public /* bridge */ boolean remove(String str, InterfaceC352450Dl2 interfaceC352450Dl2) {
        return super.remove((Object) str, (Object) interfaceC352450Dl2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (InterfaceC352450Dl2) obj2);
    }

    public final /* bridge */ InterfaceC352450Dl2 getOrDefault(Object obj, InterfaceC352450Dl2 interfaceC352450Dl2) {
        if (!(obj instanceof String)) {
            return interfaceC352450Dl2;
        }
        return getOrDefault((String) obj, interfaceC352450Dl2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof InterfaceC352450Dl2)) {
            return false;
        }
        return remove((String) obj, (InterfaceC352450Dl2) obj2);
    }
}
