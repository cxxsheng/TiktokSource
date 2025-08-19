package com.ss.android.ugc.aweme.filter.repository.api.util;

import X.C1368260lbJ;
import X.C413780G4f;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class DataFunctionsKt {
    public static final C1368260lbJ LIZ = new C1368260lbJ(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(307));
    public static final EffectCategoryResponse LIZJ = C413780G4f.LJ;

    public static final FilterBean LJ() {
        FilterBean filterBean = new FilterBean();
        filterBean.setFilterFolder("");
        filterBean.setEnName(LiveAudienceAvatarConfig.DEFAULT);
        filterBean.setName("");
        return filterBean;
    }

    public static final String LIZJ(FilterBean filterBean) {
        String filterFolder;
        if (filterBean == null || (filterFolder = filterBean.getFilterFolder()) == null) {
            return "";
        }
        return filterFolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, List<V>> LIZ(List<? extends Pair<? extends K, ? extends List<? extends V>>> list) {
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final <K, V> List<K> LIZLLL(List<? extends Pair<? extends K, ? extends List<? extends V>>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        return arrayList;
    }

    public static final <K, V> List<V> LJFF(List<? extends Pair<? extends K, ? extends List<? extends V>>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) ((Pair) it.next()).getSecond());
        }
        return arrayList;
    }

    public static final List LIZIZ(Object obj, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(obj, 466);
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Boolean) aLambdaS903S0100000_19.invoke(((Pair) next).getFirst())).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return null;
        }
        return (List) pair.getSecond();
    }
}
