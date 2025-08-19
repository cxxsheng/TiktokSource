package com.ss.android.ugc.aweme.backflow.command;

import X.C409780FvJ;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShareCommandUtils$longUrlCache$1 extends LinkedHashMap<C409780FvJ, String> {
    public ShareCommandUtils$longUrlCache$1() {
        super(2, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<C409780FvJ, String>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<C409780FvJ, String>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<C409780FvJ> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<String> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<C409780FvJ> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<String> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(C409780FvJ c409780FvJ) {
        return super.containsKey((Object) c409780FvJ);
    }

    public /* bridge */ boolean containsValue(String str) {
        return super.containsValue((Object) str);
    }

    public /* bridge */ String get(C409780FvJ c409780FvJ) {
        return (String) super.get((Object) c409780FvJ);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof C409780FvJ)) {
            return false;
        }
        return containsKey((C409780FvJ) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsValue((String) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ String get(Object obj) {
        if (!(obj instanceof C409780FvJ)) {
            return null;
        }
        return get((C409780FvJ) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ String remove(Object obj) {
        if (!(obj instanceof C409780FvJ)) {
            return null;
        }
        return remove((C409780FvJ) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<C409780FvJ, String> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        if (size() > 2) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof C409780FvJ)) {
            return null;
        }
        return get((C409780FvJ) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof C409780FvJ)) {
            return null;
        }
        return remove((C409780FvJ) obj);
    }

    public /* bridge */ String remove(C409780FvJ c409780FvJ) {
        return (String) super.remove((Object) c409780FvJ);
    }

    public /* bridge */ String getOrDefault(C409780FvJ c409780FvJ, String str) {
        return (String) super.getOrDefault((Object) c409780FvJ, (C409780FvJ) str);
    }

    public /* bridge */ boolean remove(C409780FvJ c409780FvJ, String str) {
        return super.remove((Object) c409780FvJ, (Object) str);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof C409780FvJ)) {
            return obj2;
        }
        return getOrDefault((C409780FvJ) obj, (String) obj2);
    }

    public final /* bridge */ String getOrDefault(Object obj, String str) {
        if (!(obj instanceof C409780FvJ)) {
            return str;
        }
        return getOrDefault((C409780FvJ) obj, str);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof C409780FvJ) || !(obj2 instanceof String)) {
            return false;
        }
        return remove((C409780FvJ) obj, (String) obj2);
    }
}
