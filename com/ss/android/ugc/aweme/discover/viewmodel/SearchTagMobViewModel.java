package com.ss.android.ugc.aweme.discover.viewmodel;

import X.C0ZDV;
import X.C1175940gb7;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.mob.SearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchTabTagClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchTabTagShowMobEvent;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchTagMobViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final Map<String, C1175940gb7> a = Collections.synchronizedMap(new SearchTagMap());
    public final Map<String, C0ZDV> b = Collections.synchronizedMap(new SearchTagMap());
    public final Map<String, C1175940gb7> c = Collections.synchronizedMap(new SearchTagMap());

    /* loaded from: classes.dex */
    public final class SearchTagMap<K, V> extends LinkedHashMap<K, V> {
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

        public SearchTagMap() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() > 128) {
                return true;
            }
            return false;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        super.onCleared();
    }

    public static void Yk1(C0ZDV c0zdv, C1175940gb7 c1175940gb7) {
        SearchTabTagShowMobEvent searchTabTagShowMobEvent = new SearchTabTagShowMobEvent();
        searchTabTagShowMobEvent.LJJI("search_id", c1175940gb7.LIZIZ);
        searchTabTagShowMobEvent.LJJI("search_keyword", c0zdv.LIZJ);
        searchTabTagShowMobEvent.LJJI("enter_method", c0zdv.LIZ(new SearchMobEvent("search")));
        searchTabTagShowMobEvent.LJJI("search_type", c1175940gb7.LIZJ);
        searchTabTagShowMobEvent.LJJI("tag_name", c1175940gb7.LIZ);
        searchTabTagShowMobEvent.LJJI("tag_tab_name", c1175940gb7.LIZLLL);
        searchTabTagShowMobEvent.post();
    }

    public final void onMobTabTagEvent(String lastSearchId, C0ZDV param) {
        C1175940gb7 c1175940gb7;
        Intrinsics.checkNotNullParameter(lastSearchId, "lastSearchId");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = param.LJFF;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            C1175940gb7 c1175940gb72 = this.c.get(str);
            if (c1175940gb72 != null) {
                this.c.remove(str);
                Yk1(param, c1175940gb72);
            } else {
                Map<String, C0ZDV> showParamMap = this.b;
                Intrinsics.checkNotNullExpressionValue(showParamMap, "showParamMap");
                showParamMap.put(param.LJFF, param);
            }
        }
        if (!StringsKt__StringsKt.isBlank(lastSearchId) && !this.a.isEmpty() && (c1175940gb7 = this.a.get(lastSearchId)) != null) {
            this.a.remove(lastSearchId);
            SearchTabTagClickMobEvent searchTabTagClickMobEvent = new SearchTabTagClickMobEvent();
            searchTabTagClickMobEvent.LJJI("search_id", c1175940gb7.LIZIZ);
            searchTabTagClickMobEvent.LJJI("search_keyword", param.LIZJ);
            searchTabTagClickMobEvent.LJJI("enter_method", param.LIZ(new SearchMobEvent("search")));
            searchTabTagClickMobEvent.LJJI("search_type", c1175940gb7.LIZLLL);
            searchTabTagClickMobEvent.LJJI("tag_name", c1175940gb7.LIZ);
            searchTabTagClickMobEvent.LJJI("tag_tab_name", c1175940gb7.LIZLLL);
            searchTabTagClickMobEvent.LJJI("next_search_id", param.LJFF);
            searchTabTagClickMobEvent.post();
        }
    }
}
