package com.ss.android.ugc.aweme.localize.service.storage.read.query;

import X.C376900EjN;
import X.C377370Ek8;
import X.C377390EkA;
import X.C377400EkB;
import X.C377410EkC;
import X.C377420EkD;
import X.C377430EkE;
import X.C377440EkF;
import X.C378090ElI;
import X.InterfaceC377530EkO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class MultiTableJoinQueryTask {
    public final C377440EkF LIZ;
    public final List<C377410EkC> LIZIZ;

    public final C378090ElI<List<C377430EkE>> LIZIZ() {
        C377440EkF tableInfo = this.LIZ;
        Intrinsics.checkNotNullParameter(tableInfo, "tableInfo");
        C378090ElI c378090ElILIZ = C377420EkD.LIZ(C376900EjN.LIZ(tableInfo.LIZ).LIZLLL().LJIIIIZZ(tableInfo.LIZIZ, C377390EkA.LIZ(tableInfo.LIZJ)));
        if (!c378090ElILIZ.LIZIZ()) {
            return C377370Ek8.LIZ(new LocalizeException(c378090ElILIZ.LIZ(), -1));
        }
        Collection collection = (Collection) c378090ElILIZ.LIZ;
        if (collection != null && !collection.isEmpty()) {
            List<InterfaceC377530EkO> listEmptyList = (List) c378090ElILIZ.LIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC377530EkO interfaceC377530EkO : listEmptyList) {
                String primaryKey = interfaceC377530EkO.getPrimaryKey();
                arrayList.add(primaryKey);
                C377430EkE c377430EkE = new C377430EkE();
                Intrinsics.checkNotNullParameter(primaryKey, "<set-?>");
                c377430EkE.LIZ = primaryKey;
                Class<? extends InterfaceC377530EkO> tableEntity = this.LIZ.LIZ;
                Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
                c377430EkE.LIZIZ.put(tableEntity, interfaceC377530EkO);
                arrayList2.add(c377430EkE);
            }
            return C377370Ek8.LIZIZ(arrayList2);
        }
        return C377370Ek8.LIZIZ(new ArrayList());
    }

    public final C378090ElI<List<C377430EkE>> LIZLLL() {
        C378090ElI<List<C377430EkE>> c378090ElILIZIZ = LIZIZ();
        if (!c378090ElILIZIZ.LIZIZ()) {
            return c378090ElILIZIZ.LIZJ(AFLambdaS360S0000000_8.get$arr$(258));
        }
        List<C377430EkE> arrayList = c378090ElILIZIZ.LIZ;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C377430EkE) it.next()).LIZ);
        }
        for (C377410EkC c377410EkC : this.LIZIZ) {
            C378090ElI c378090ElILIZ = C377400EkB.LIZ(c377410EkC, arrayList2, this.LIZ.LIZJ);
            if (c378090ElILIZ.LIZIZ()) {
                LIZ(c377410EkC, c378090ElILIZ, arrayList);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("join table read failed, ");
                sb.append(c377410EkC.LIZ());
                return C377370Ek8.LIZ(new LocalizeException(StringBuilderCache.release(sb), -1));
            }
        }
        if ((!arrayList2.isEmpty()) && arrayList.isEmpty()) {
            return C377370Ek8.LIZ(new LocalizeException("all row be filter", -1));
        }
        return C377370Ek8.LIZIZ(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2  */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006a -> B:11:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super X.C378090ElI<java.util.List<X.C377430EkE>>> r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public MultiTableJoinQueryTask(C377440EkF primaryTableInfo, List<C377410EkC> joinTableParamExt) {
        Intrinsics.checkNotNullParameter(primaryTableInfo, "primaryTableInfo");
        Intrinsics.checkNotNullParameter(joinTableParamExt, "joinTableParamExt");
        this.LIZ = primaryTableInfo;
        this.LIZIZ = joinTableParamExt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static void LIZ(C377410EkC c377410EkC, C378090ElI c378090ElI, List list) {
        ?? EmptyMap;
        List list2 = (List) c378090ElI.LIZ;
        if (list2 != null) {
            EmptyMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Object obj : list2) {
                EmptyMap.put(((InterfaceC377530EkO) obj).getPrimaryKey(), obj);
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C377430EkE c377430EkE = (C377430EkE) it.next();
            Object obj2 = EmptyMap.get(c377430EkE.LIZ);
            if (obj2 != null) {
                Class<? extends InterfaceC377530EkO> tableEntity = c377410EkC.LIZ;
                Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
                c377430EkE.LIZIZ.put(tableEntity, obj2);
            } else {
                linkedHashSet.add(c377430EkE.LIZ);
            }
        }
        if (c377410EkC.LIZJ) {
            CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new ALambdaS892S0100000_8(linkedHashSet, (Set<String>) 308));
        }
    }
}
