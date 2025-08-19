package com.ss.android.ugc.aweme.localize.core.access;

import X.C376760Ej9;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TableConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(649));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(269));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(270));

    public static List LIZIZ() {
        return (List) LIZ.getValue();
    }

    public static List LIZJ() {
        Map map = (Map) LIZIZ.getValue();
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public static C376760Ej9 LIZLLL(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        C376760Ej9 c376760Ej9LJ = LJ(tableName);
        if (c376760Ej9LJ == null) {
            return (C376760Ej9) LIZJ.getValue();
        }
        return c376760Ej9LJ;
    }

    public static C376760Ej9 LJ(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return (C376760Ej9) ((Map) LIZIZ.getValue()).get(tableName);
    }

    public static ILocalizeTableDefineService LIZ(String tableName) {
        Object next;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Iterator it = LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ILocalizeTableDefineService) next).getConfig().LIZ, tableName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (ILocalizeTableDefineService) next;
    }
}
