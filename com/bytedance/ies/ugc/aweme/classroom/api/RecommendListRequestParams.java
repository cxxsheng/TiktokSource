package com.bytedance.ies.ugc.aweme.classroom.api;

import X.C780730UdA;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecommendListRequestParams extends HashMap<String, Object> {
    public static final C780730UdA Companion = new Object() { // from class: X.0UdA
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RecommendScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RecommendScene[] $VALUES;
        public static final RecommendScene COURSE_PAGE;
        public final int scene = 1;

        public static EnumEntries<RecommendScene> getEntries() {
            return $ENTRIES;
        }

        public final int getScene() {
            return this.scene;
        }

        public static RecommendScene[] values() {
            return (RecommendScene[]) $VALUES.clone();
        }

        static {
            RecommendScene recommendScene = new RecommendScene();
            COURSE_PAGE = recommendScene;
            RecommendScene[] recommendSceneArr = {recommendScene};
            $VALUES = recommendSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(recommendSceneArr);
        }

        public static RecommendScene valueOf(String str) {
            return (RecommendScene) Enum.valueOf(RecommendScene.class, str);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Object> getValues() {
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
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    public final RecommendListRequestParams count(int i) {
        put("count", Integer.valueOf(i));
        return this;
    }

    public final RecommendListRequestParams courseId(Long l) {
        if (l != null) {
            put("course_id", Long.valueOf(l.longValue()));
        }
        return this;
    }

    public final RecommendListRequestParams cursor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        put("cursor", value);
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final RecommendListRequestParams sourcePage(String sourcePage) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        put("source_page", sourcePage);
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public final RecommendListRequestParams scenes(RecommendScene recommendScene) {
        if (recommendScene == null) {
            return this;
        }
        put("scenes", Integer.valueOf(recommendScene.getScene()));
        return this;
    }

    public final RecommendListRequestParams scenes(List<? extends RecommendScene> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((RecommendScene) it.next()).getScene()));
            }
            put("scenes", arrayList);
            return this;
        }
        return this;
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, (String) obj);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return false;
        }
        return remove((String) obj, obj2);
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }
}
