package com.ss.android.ugc.aweme.localize.common.utils;

import X.C376950EjS;
import X.InterfaceC377150Ejm;
import X.InterfaceC377340Ek5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeLog {
    public static final ConcurrentHashMap<String, InterfaceC377340Ek5> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(267));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(268));

    public static C376950EjS LIZ() {
        return (C376950EjS) LIZIZ.getValue();
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        OutAbilityKt.LIZ().LIZIZ(msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC377150Ejm interfaceC377150EjmLIZ = OutAbilityKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report, ");
        sb.append(msg);
        interfaceC377150EjmLIZ.LIZIZ(StringBuilderCache.release(sb));
    }

    public static InterfaceC377340Ek5 LIZLLL(String table) {
        InterfaceC377340Ek5 interfaceC377340Ek5PutIfAbsent;
        Intrinsics.checkNotNullParameter(table, "table");
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LIZ;
        InterfaceC377340Ek5 c376950EjS = concurrentHashMap.get(table);
        if (c376950EjS == null && (interfaceC377340Ek5PutIfAbsent = concurrentHashMap.putIfAbsent(table, (c376950EjS = new C376950EjS(table)))) != null) {
            c376950EjS = interfaceC377340Ek5PutIfAbsent;
        }
        return c376950EjS;
    }
}
