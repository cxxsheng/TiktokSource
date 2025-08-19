package com.bytedance.ies.abmock.datacenter.storage;

import X.C02F1;
import X.C02F2;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.AbstractMutableMap;

/* loaded from: classes.dex */
public final class ConfigCacheManager {
    public static final Object LIZ = new Object();
    public static final ConfigCacheManager$configCache$1 LIZIZ = new ConfigCacheManager$configCache$1();
    public static final Map<String, Object> LIZJ;

    static {
        final int iLIZLLL = C02F1.LIZLLL();
        C02F2.INSTANCE.buildNewMap(new AbstractMutableMap<String, Object>() { // from class: X.02F3
            @Override // kotlin.collections.AbstractMutableMap
            public final Set<Map.Entry<String, Object>> getEntries() {
                return ConfigCacheManager.LIZIZ.entrySet();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object get(Object obj) {
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public final /* bridge */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            }

            @Override // java.util.Map
            public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            }

            @Override // java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (obj instanceof String) {
                    return super.remove(obj, obj2);
                }
                return false;
            }

            @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
            public final Object put(Object obj, Object obj2) {
                if (iLIZLLL >= 0 && (obj2 instanceof String) && ((String) obj2).length() > iLIZLLL) {
                    return ConfigCacheManager.LIZIZ.put(obj, C02EL.LIZ);
                }
                return ConfigCacheManager.LIZIZ.put(obj, obj2);
            }
        });
        LIZJ = new ConcurrentHashMap();
    }

    public static Object LIZIZ(String str) {
        return LIZIZ.get((Object) str);
    }

    public static void LIZJ(String str) {
        LIZIZ.remove((Object) str);
    }

    public static void LIZ(String str) {
        ((ConcurrentHashMap) LIZJ).put(str, LIZ);
    }

    public static void LIZLLL(Object obj, String str) {
        LIZIZ.put((Object) str, obj);
    }
}
