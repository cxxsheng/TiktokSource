package com.bytedance.qss.module.move_event.data;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ViewListRecord {
    public static final List<View> LIZ;
    public static int LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;

    static {
        ArrayList arrayList = new ArrayList(15);
        int i = 0;
        do {
            arrayList.add(null);
            i++;
        } while (i < 15);
        LIZ = arrayList;
        LIZJ = "";
    }

    public static void LIZ() {
        ArrayList arrayList = new ArrayList(LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                String className = next.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(className, "className");
                linkedHashMap.put(className, Integer.valueOf(((Number) linkedHashMap.getOrDefault(className, 0)).intValue() + 1));
                Object obj = linkedHashMap.get(className);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                if (((Number) obj).intValue() >= 7) {
                    LIZLLL = true;
                    break;
                }
            }
        }
        LIZJ = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, AFLambdaS358S0000000_6.get$arr$(260), 30, null);
    }
}
