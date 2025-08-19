package com.ss.android.ugc.aweme.pad_impl.feed.seekbar;

import X.C1682000tlL;
import X.C1682010tlM;
import X.C1682020tlN;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadSeekbarBaselineCalculator$Companion$CACHE$1 extends LinkedHashMap<C1682010tlM, C1682000tlL> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<C1682010tlM, C1682000tlL>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<C1682010tlM, C1682000tlL>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<C1682010tlM> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<C1682000tlL> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<C1682010tlM> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<C1682000tlL> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(C1682010tlM c1682010tlM) {
        return super.containsKey((Object) c1682010tlM);
    }

    public /* bridge */ boolean containsValue(C1682000tlL c1682000tlL) {
        return super.containsValue((Object) c1682000tlL);
    }

    public /* bridge */ C1682000tlL remove(C1682010tlM c1682010tlM) {
        return (C1682000tlL) super.remove((Object) c1682010tlM);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof C1682010tlM)) {
            return false;
        }
        return containsKey((C1682010tlM) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C1682000tlL)) {
            return false;
        }
        return containsValue((C1682000tlL) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof C1682010tlM)) {
            return null;
        }
        return get((C1682010tlM) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1682000tlL remove(Object obj) {
        if (!(obj instanceof C1682010tlM)) {
            return null;
        }
        return remove((C1682010tlM) obj);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<C1682010tlM, C1682000tlL> entry) {
        if (size() > 3) {
            return true;
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ C1682000tlL get(Object obj) {
        if (!(obj instanceof C1682010tlM)) {
            return null;
        }
        return get((C1682010tlM) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof C1682010tlM)) {
            return null;
        }
        return remove((C1682010tlM) obj);
    }

    public C1682000tlL get(C1682010tlM key) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.LIZJ == null) {
            Set<C1682010tlM> setKeySet = keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1682010tlM) next).LIZIZ, key.LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1682010tlM c1682010tlM = (C1682010tlM) next;
            if (c1682010tlM == null || (str = c1682010tlM.LIZJ) == null) {
                return null;
            }
            return (C1682000tlL) get((Object) new C1682010tlM(key.LIZ, key.LIZIZ, str));
        }
        C1682000tlL c1682000tlL = (C1682000tlL) super.get((Object) key);
        if (c1682000tlL == null) {
            int i = key.LIZ;
            if (i != 0) {
                if (i == 1) {
                    C1682000tlL c1682000tlL2 = (C1682000tlL) super.get((Object) new C1682010tlM(0, key.LIZIZ, key.LIZJ));
                    if (c1682000tlL2 == null) {
                        return null;
                    }
                    Boolean bool = c1682000tlL2.LIZ;
                    Boolean bool2 = c1682000tlL2.LIZIZ;
                    PadSeekbarBaselineCalculator.e.getClass();
                    return new C1682000tlL(bool, C1682020tlN.LIZ(bool, 1, bool2), bool2);
                }
                return c1682000tlL;
            }
            C1682000tlL c1682000tlL3 = (C1682000tlL) super.get((Object) new C1682010tlM(1, key.LIZIZ, key.LIZJ));
            if (c1682000tlL3 == null) {
                return null;
            }
            Boolean bool3 = c1682000tlL3.LIZ;
            Boolean bool4 = c1682000tlL3.LIZIZ;
            PadSeekbarBaselineCalculator.e.getClass();
            return new C1682000tlL(bool3, C1682020tlN.LIZ(bool3, 0, bool4), bool4);
        }
        return c1682000tlL;
    }

    public /* bridge */ C1682000tlL getOrDefault(C1682010tlM c1682010tlM, C1682000tlL c1682000tlL) {
        return (C1682000tlL) super.getOrDefault((Object) c1682010tlM, (C1682010tlM) c1682000tlL);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof C1682010tlM)) {
            return obj2;
        }
        return getOrDefault((C1682010tlM) obj, (C1682000tlL) obj2);
    }

    public final /* bridge */ C1682000tlL getOrDefault(Object obj, C1682000tlL c1682000tlL) {
        if (!(obj instanceof C1682010tlM)) {
            return c1682000tlL;
        }
        return getOrDefault((C1682010tlM) obj, c1682000tlL);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof C1682010tlM) || !(obj2 instanceof C1682000tlL)) {
            return false;
        }
        return remove((C1682010tlM) obj, (C1682000tlL) obj2);
    }

    public /* bridge */ boolean remove(C1682010tlM c1682010tlM, C1682000tlL c1682000tlL) {
        return super.remove((Object) c1682010tlM, (Object) c1682000tlL);
    }
}
