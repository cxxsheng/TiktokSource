package com.ss.android.ad.applinksdk.core;

import X.C1634570sWq;
import com.ss.android.ad.applinksdk.utils.LruCache;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes27.dex */
public final class AppLinkDataManager {
    public static final AppLinkDataCache LIZ = new AppLinkDataCache();

    public static final class AppLinkDataCache extends LruCache<Long, C1634570sWq> {
        public AppLinkDataCache() {
            super(8, 8);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Long, C1634570sWq>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Long, C1634570sWq>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Long> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<C1634570sWq> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Long> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<C1634570sWq> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(Long l) {
            return super.containsKey((Object) l);
        }

        public /* bridge */ boolean containsValue(C1634570sWq c1634570sWq) {
            return super.containsValue((Object) c1634570sWq);
        }

        public /* bridge */ C1634570sWq get(Long l) {
            return (C1634570sWq) super.get((Object) l);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj != null && !(obj instanceof Long)) {
                return false;
            }
            return containsKey((Long) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj != null && !(obj instanceof C1634570sWq)) {
                return false;
            }
            return containsValue((C1634570sWq) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj != null && !(obj instanceof Long)) {
                return null;
            }
            return get((Long) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj != null && !(obj instanceof Long)) {
                return null;
            }
            return remove((Long) obj);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C1634570sWq get(Object obj) {
            if (obj != null && !(obj instanceof Long)) {
                return null;
            }
            return get((Long) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C1634570sWq remove(Object obj) {
            if (obj != null && !(obj instanceof Long)) {
                return null;
            }
            return remove((Long) obj);
        }

        public /* bridge */ C1634570sWq remove(Long l) {
            return (C1634570sWq) super.remove((Object) l);
        }

        public /* bridge */ C1634570sWq getOrDefault(Long l, C1634570sWq c1634570sWq) {
            return (C1634570sWq) super.getOrDefault((Object) l, (Long) c1634570sWq);
        }

        public /* bridge */ boolean remove(Long l, C1634570sWq c1634570sWq) {
            return super.remove((Object) l, (Object) c1634570sWq);
        }

        public final /* bridge */ C1634570sWq getOrDefault(Object obj, C1634570sWq c1634570sWq) {
            if (obj != null && !(obj instanceof Long)) {
                return c1634570sWq;
            }
            return getOrDefault((Long) obj, c1634570sWq);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (obj != null && !(obj instanceof Long)) {
                return obj2;
            }
            return getOrDefault((Long) obj, (C1634570sWq) obj2);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            boolean z;
            if (obj == null) {
                z = true;
            } else {
                z = obj instanceof Long;
            }
            if (!z) {
                return false;
            }
            if (obj2 != null && !(obj2 instanceof C1634570sWq)) {
                return false;
            }
            return remove((Long) obj, (C1634570sWq) obj2);
        }
    }
}
