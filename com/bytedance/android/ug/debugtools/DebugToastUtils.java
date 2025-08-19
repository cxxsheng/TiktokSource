package com.bytedance.android.ug.debugtools;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DebugToastUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(26));

    public static void LIZ(String str, String supportKey) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(supportKey, "supportKey");
    }

    public static void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
    }

    public static void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LIZ(str, "uninstall");
    }
}
