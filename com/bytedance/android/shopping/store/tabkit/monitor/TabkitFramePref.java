package com.bytedance.android.shopping.store.tabkit.monitor;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class TabkitFramePref extends HashMap<String, Long> {
    public final Timer timer;

    public final Timer getTimer() {
        return this.timer;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Long> getValues() {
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
    public final /* bridge */ Collection<Long> values() {
        return getValues();
    }

    public TabkitFramePref() {
        this.timer = new PthreadTimer("TabkitFramePref");
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(Long l) {
        return super.containsValue((Object) l);
    }

    public /* bridge */ Long get(String str) {
        return (Long) super.get((Object) str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabkitFramePref(Map<String, Long> map) {
        this();
        Intrinsics.checkNotNullParameter(map, "map");
        putAll(map);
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
        if (!(obj instanceof Long)) {
            return false;
        }
        return containsValue((Long) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Long get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public /* bridge */ Long remove(String str) {
        return (Long) super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Long remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public /* bridge */ Long getOrDefault(String str, Long l) {
        return (Long) super.getOrDefault((Object) str, (String) l);
    }

    public /* bridge */ boolean remove(String str, Long l) {
        return super.remove((Object) str, (Object) l);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (Long) obj2);
    }

    public final /* bridge */ Long getOrDefault(Object obj, Long l) {
        if (!(obj instanceof String)) {
            return l;
        }
        return getOrDefault((String) obj, l);
    }

    public void recordEvent(String key, Long l) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(key, "key");
        if (containsKey((Object) key)) {
            return;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        put(key, Long.valueOf(jLongValue));
    }

    public void recordTime(String key, Long l) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(key, "key");
        if (containsKey((Object) key)) {
            return;
        }
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        put(key, Long.valueOf(jCurrentTimeMillis));
    }

    public void recordEvent(String key, Boolean bool) {
        long j;
        Intrinsics.checkNotNullParameter(key, "key");
        if (containsKey((Object) key)) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            j = 1;
        } else {
            j = 0;
        }
        put(key, Long.valueOf(j));
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof Long)) {
            return false;
        }
        return remove((String) obj, (Long) obj2);
    }

    public static /* synthetic */ void recordTime$default(TabkitFramePref tabkitFramePref, String str, Long l, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                l = null;
            }
            tabkitFramePref.recordTime(str, l);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordTime");
    }
}
