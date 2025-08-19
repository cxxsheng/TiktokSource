package com.bytedance.timonbase.scene;

import X.C1242880iL5;
import X.C1242890iL6;
import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class PageDataManager {
    public final LinkedList<C1242880iL5> LIZ = new LinkedList<>();
    public static final C1242890iL6 LJ = new C1242890iL6();
    public static String LIZIZ = "null";
    public static int LIZJ = -1;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(363));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public final synchronized List<C1242880iL5> LIZ() {
        ArrayList arrayListSubList;
        ArrayList arrayList = new ArrayList(this.LIZ);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((C1242880iL5) next).LIZ().get("status"), "onResumed")) {
                arrayList2.add(next);
            }
        }
        boolean z = !arrayList2.isEmpty();
        arrayListSubList = arrayList2;
        if (z) {
            CollectionsKt___CollectionsKt.reversed(arrayList2);
            arrayListSubList = arrayList2.subList(0, RangesKt___RangesKt.coerceAtMost(arrayList2.size(), 20));
        }
        return arrayListSubList;
    }

    public static void LIZIZ(Activity activity) {
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
        LIZIZ = name;
        LIZJ = activity.hashCode();
        Intrinsics.checkExpressionValueIsNotNull(activity.getClass().getName(), "activity.javaClass.name");
    }
}
