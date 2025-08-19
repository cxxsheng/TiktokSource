package com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils;

import android.view.View;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes12.dex */
public final class JobDisperser$taskQueue$1 extends LinkedHashMap<View, Function0<? extends Unit>> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<View, Function0<Unit>>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<View, Function0<Unit>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<View> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Function0<Unit>> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<View> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Function0<Unit>> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(View view) {
        return super.containsKey((Object) view);
    }

    public /* bridge */ boolean containsValue(Function0<Unit> function0) {
        return super.containsValue((Object) function0);
    }

    public /* bridge */ Function0<Unit> get(View view) {
        return (Function0) super.get((Object) view);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof View)) {
            return false;
        }
        return containsKey((View) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!TypeIntrinsics.isFunctionOfArity(obj, 0)) {
            return false;
        }
        return containsValue((Function0<Unit>) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Function0<Unit> get(Object obj) {
        if (!(obj instanceof View)) {
            return null;
        }
        return get((View) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof View)) {
            return null;
        }
        return remove((View) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof View)) {
            return null;
        }
        return get((View) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Function0<Unit> remove(Object obj) {
        if (!(obj instanceof View)) {
            return null;
        }
        return remove((View) obj);
    }

    public /* bridge */ Function0<Unit> remove(View view) {
        return (Function0) super.remove((Object) view);
    }

    public /* bridge */ Function0<Unit> getOrDefault(View view, Function0<Unit> function0) {
        return (Function0) super.getOrDefault((Object) view, (View) function0);
    }

    public /* bridge */ boolean remove(View view, Function0<Unit> function0) {
        return super.remove((Object) view, (Object) function0);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof View)) {
            return obj2;
        }
        return getOrDefault((View) obj, (Function0<Unit>) obj2);
    }

    public final /* bridge */ Function0 getOrDefault(Object obj, Function0 function0) {
        if (!(obj instanceof View)) {
            return function0;
        }
        return getOrDefault((View) obj, (Function0<Unit>) function0);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Function0<Unit> put(View key, Function0<Unit> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (containsKey((Object) key)) {
            remove((Object) key);
        }
        return (Function0) super.put((JobDisperser$taskQueue$1) key, (View) value);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof View) || !TypeIntrinsics.isFunctionOfArity(obj2, 0)) {
            return false;
        }
        return remove((View) obj, (Function0<Unit>) obj2);
    }
}
