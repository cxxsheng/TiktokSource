package com.ss.android.ugc.aweme.feed.model.search;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SearchMergedLogData {
    public Map<String, Object> searchLogMap;

    public final boolean LIZ() {
        Map<String, Object> map = this.searchLogMap;
        if (map != null) {
            return map.containsKey("search_result_id");
        }
        return false;
    }

    public final boolean LIZLLL() {
        Map<String, Object> map = this.searchLogMap;
        if (map == null || map.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(Function1<? super Map.Entry<String, ? extends Object>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, Object> map = this.searchLogMap;
        if (map != null) {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
        }
    }

    public final Object LIZJ(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> map = this.searchLogMap;
        if (map == null || (obj = map.get(key)) == null) {
            return null;
        }
        return obj;
    }

    public final void LJFF(Map<String, ? extends Object> map) {
        Map<String, Object> map2;
        if (this.searchLogMap == null) {
            this.searchLogMap = new HashMap();
        }
        if (map != null && (map2 = this.searchLogMap) != null) {
            map2.putAll(map);
        }
    }

    public final void LJ(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.searchLogMap == null) {
            this.searchLogMap = new HashMap();
        }
        Map<String, Object> map = this.searchLogMap;
        if (map != null) {
            map.put(key, obj);
        }
    }
}
