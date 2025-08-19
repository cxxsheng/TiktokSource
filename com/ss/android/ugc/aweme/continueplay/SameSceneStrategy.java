package com.ss.android.ugc.aweme.continueplay;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class SameSceneStrategy {
    public static final Map<String, RecordMap<String, Long>> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "";

    public static final class RecordMap<K, V> extends LinkedHashMap<K, V> {
        public final int capacity;

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return (Set<Map.Entry<K, V>>) getEntries();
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
        public final /* bridge */ Set<K> keySet() {
            return (Set<K>) getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<V> values() {
            return (Collection<V>) getValues();
        }

        public RecordMap(int i) {
            super(i, 0.75f, true);
            this.capacity = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() > this.capacity) {
                return true;
            }
            return false;
        }
    }

    public static long LIZ(Aweme aweme, String str) {
        long jLongValue;
        Long l;
        if (!TextUtils.isEmpty(LIZJ) && !TextUtils.equals(LIZJ, str)) {
            ((LinkedHashMap) LIZIZ).clear();
        }
        if (aweme == null || str == null) {
            return 0L;
        }
        LIZJ = str;
        String aid = aweme.getAid();
        if (aid == null) {
            return 0L;
        }
        Map<String, RecordMap<String, Long>> map = LIZ;
        if (map.containsKey(str)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) ((LinkedHashMap) map).get(str);
            if (linkedHashMap != null && (l = (Long) linkedHashMap.get(aid)) != null) {
                jLongValue = l.longValue();
            } else {
                return 0L;
            }
        } else {
            Long l2 = (Long) ((LinkedHashMap) LIZIZ).get(aid);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                return 0L;
            }
        }
        if (jLongValue != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("上下滑动续播, time: ");
            sb.append(jLongValue);
            ALog.i("ContinuePlayHelper", StringBuilderCache.release(sb));
        }
        return jLongValue;
    }
}
