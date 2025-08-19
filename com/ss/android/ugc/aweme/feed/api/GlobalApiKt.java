package com.ss.android.ugc.aweme.feed.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GlobalApiKt {
    public static final <T1, T2> void ifNotNull(T1 t1, T2 t2, Function2<? super T1, ? super T2, Unit> bothNotNull) {
        Intrinsics.checkNotNullParameter(bothNotNull, "bothNotNull");
        if (t1 != null && t2 != null) {
            bothNotNull.invoke(t1, t2);
        }
    }

    public static final <T1, T2, T3> void LIZ(T1 t1, T2 t2, T3 t3, Function3<? super T1, ? super T2, ? super T3, Unit> allNotNull) {
        Intrinsics.checkNotNullParameter(allNotNull, "allNotNull");
        if (t1 != null && t2 != null && t3 != null) {
            allNotNull.invoke(t1, t2, t3);
        }
    }
}
