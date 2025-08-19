package com.ss.android.ugc.aweme.search.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HotSearchAwemeListModel implements Serializable {
    public final HashMap<String, List<Aweme>> map = new HashMap<>();
    public HashMap<String, List<Aweme>> searchInitCacheMap = new HashMap<>();

    public final List<Aweme> getItemList(String str) {
        if (str == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Aweme> list = this.map.get(str);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final List<Aweme> getSearchInitCacheList(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        List<Aweme> list = this.searchInitCacheMap.get(sessionId);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final void setSearchInitCacheList(String sessionId, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.searchInitCacheMap.put(sessionId, list);
    }

    public final List<Aweme> getInitList(int i, List<HotSearchDataSource> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        ArrayList arrayList = new ArrayList();
        while (-1 < i) {
            List<Aweme> listEmptyList = this.map.get(dataSource.get(i).getKey());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(0, listEmptyList);
            i--;
        }
        return arrayList;
    }

    public final void setData(String str, List<? extends Aweme> list) {
        if (str == null || list == null) {
            return;
        }
        HashMap<String, List<Aweme>> map = this.map;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((Aweme) obj).getAid())) {
                arrayList.add(obj);
            }
        }
        map.put(str, arrayList);
    }

    public final void addHeadData(String str, List<? extends Aweme> list) {
        if (str == null || list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        List<Aweme> listEmptyList = this.map.get(str);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        HashMap<String, List<Aweme>> map = this.map;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((Aweme) next).getAid())) {
                arrayList2.add(next);
            }
        }
        map.put(str, arrayList2);
    }

    public final List<Aweme> getInitList(String str, List<HotSearchDataSource> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Iterator<HotSearchDataSource> it = dataSource.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().getKey(), str)) {
                if (i >= 0) {
                    return getInitList(i, dataSource);
                }
            } else {
                i++;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
