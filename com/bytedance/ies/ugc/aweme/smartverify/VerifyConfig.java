package com.bytedance.ies.ugc.aweme.smartverify;

import X.C410100Fvp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class VerifyConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(40));
    public static final ConcurrentHashMap<String, C410100Fvp> LIZIZ = new ConcurrentHashMap<>();

    public static List LIZ(List list, Function1 function1) {
        List listFilterNotNull;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) function1.invoke(it.next());
            if (list2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null) {
                arrayList.add(listFilterNotNull);
            }
        }
        return CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(arrayList)));
    }
}
