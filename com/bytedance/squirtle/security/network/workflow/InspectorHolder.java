package com.bytedance.squirtle.security.network.workflow;

import X.C1242290iK8;
import X.C1242330iKC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS105S0400000_27;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes21.dex */
public final class InspectorHolder {
    public static C1242330iKC LIZ;
    public static C1242330iKC LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final InspectorHolder LJ = new InspectorHolder();

    public static C1242330iKC LIZ(String str, Map map) {
        Collection<? extends C1242330iKC> linkedHashSet;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        C1242330iKC c1242330iKC = new C1242330iKC(new C1242290iK8(null, null, null, null, null, null, null, null, null), str, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<C1242330iKC> mutableList = SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(map), AFLambdaS385S0000000_27.get$arr$(10)), new ALambdaS500S0200000_27(c1242330iKC, linkedHashMap, 5)));
        while (!mutableList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (C1242330iKC c1242330iKC2 : mutableList) {
                List<String> listLIZLLL = c1242330iKC2.LIZIZ.LIZLLL();
                if (listLIZLLL == null || (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(listLIZLLL)) == null || (sequenceMapNotNull = SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, new ALambdaS105S0400000_27(c1242330iKC2, linkedHashMap, map, arrayList, 3))) == null || (linkedHashSet = SequencesKt___SequencesKt.toMutableSet(sequenceMapNotNull)) == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                c1242330iKC2.LIZ.addAll(linkedHashSet);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : linkedHashSet) {
                    if (!linkedHashMap.containsKey(((C1242330iKC) obj).LIZJ)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
                for (C1242330iKC c1242330iKC3 : linkedHashSet) {
                    arrayList3.add(TuplesKt.to(c1242330iKC3.LIZJ, c1242330iKC3));
                }
                MapsKt__MapsKt.putAll(linkedHashMap, arrayList3);
            }
            mutableList = arrayList;
        }
        return c1242330iKC;
    }
}
