package com.bytedance.android.shopping.buynow.starter;

import X.InterfaceC352450Dl2;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class BuyNowStarterWeakReferenceHolder extends HashMap<String, WeakReference<InterfaceC352450Dl2>> {
    public static final BuyNowStarterWeakReferenceHolder INSTANCE = new BuyNowStarterWeakReferenceHolder();

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, WeakReference<InterfaceC352450Dl2>>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, WeakReference<InterfaceC352450Dl2>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<WeakReference<InterfaceC352450Dl2>> getValues() {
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
    public final /* bridge */ Collection<WeakReference<InterfaceC352450Dl2>> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(WeakReference<InterfaceC352450Dl2> weakReference) {
        return super.containsValue((Object) weakReference);
    }

    public /* bridge */ WeakReference<InterfaceC352450Dl2> get(String str) {
        return (WeakReference) super.get((Object) str);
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
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        return containsValue((WeakReference<InterfaceC352450Dl2>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ WeakReference<InterfaceC352450Dl2> get(Object obj) {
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

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ WeakReference<InterfaceC352450Dl2> remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ WeakReference<InterfaceC352450Dl2> remove(String str) {
        return (WeakReference) super.remove((Object) str);
    }

    public /* bridge */ WeakReference<InterfaceC352450Dl2> getOrDefault(String str, WeakReference<InterfaceC352450Dl2> weakReference) {
        return (WeakReference) super.getOrDefault((Object) str, (String) weakReference);
    }

    public /* bridge */ boolean remove(String str, WeakReference<InterfaceC352450Dl2> weakReference) {
        return super.remove((Object) str, (Object) weakReference);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (WeakReference<InterfaceC352450Dl2>) obj2);
    }

    public final /* bridge */ WeakReference getOrDefault(Object obj, WeakReference weakReference) {
        if (!(obj instanceof String)) {
            return weakReference;
        }
        return getOrDefault((String) obj, (WeakReference<InterfaceC352450Dl2>) weakReference);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof WeakReference)) {
            return false;
        }
        return remove((String) obj, (WeakReference<InterfaceC352450Dl2>) obj2);
    }
}
