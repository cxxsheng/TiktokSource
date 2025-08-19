package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event;

import X.C337880D6h;
import Y.ACallableS0S2200000_7;
import com.bytedance.android.btm.api.model.PageFinder;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes53.dex */
public final class ECEventActionImpl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(737));
    public Map<String, String> LIZIZ;

    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map map = (Map) this.LIZ.getValue();
        Set setEntrySet = ((LinkedHashMap) paramsMap).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((Map.Entry) obj).getValue() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList2.add(TuplesKt.to(entry.getKey(), C337880D6h.LIZ(entry.getValue())));
        }
        MapsKt__MapsKt.putAll(map, arrayList2);
    }

    public final void LIZIZ(String str, PageFinder pageFinder, Pair[] params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, SequencesKt___SequencesKt.filterNotNull(ArraysKt___ArraysKt.asSequence(params)));
        LIZJ("loginguide_page_show", str, pageFinder, linkedHashMap);
    }

    public final void LIZJ(String actionName, String str, PageFinder pageFinder, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.LIZ.getValue());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : params.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            arrayList.add(TuplesKt.to(entry2.getKey(), C337880D6h.LIZ(entry2.getValue())));
        }
        MapsKt__MapsKt.putAll(linkedHashMap, arrayList);
        Single.fromCallable(new ACallableS0S2200000_7(str, actionName, pageFinder, linkedHashMap, 0)).subscribeOn(Schedulers.io()).subscribe();
    }
}
