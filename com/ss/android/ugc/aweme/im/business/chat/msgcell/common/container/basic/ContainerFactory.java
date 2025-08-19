package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic;

import X.AbstractC632180Ok9;
import X.C632170Ok8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ContainerFactory {
    public static final ConcurrentHashMap<Integer, List<Function1<Integer, AbstractC632180Ok9>>> LIZ = new ConcurrentHashMap<>();

    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static Function1 LIZIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new ALambdaS899S0100000_15(clazz, (Class<?>) 783);
    }

    public static List LIZ(int i) {
        List<Function1<Integer, AbstractC632180Ok9>> list = LIZ.get(Integer.valueOf(i));
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = ((Function1) it.next()).invoke(0);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.Result1.Instance");
                arrayList.add(((C632170Ok8) objInvoke).LIZ);
            }
            return arrayList;
        }
        return new ArrayList();
    }
}
