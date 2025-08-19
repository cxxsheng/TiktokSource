package com.bytedance.android.livesdkapi.test;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TestActionHandlerKt {
    public static final void error(Function1<? super HandleResult, Unit> function1, Throwable th) {
        Intrinsics.checkNotNullParameter(function1, "<this>");
        function1.invoke(HandleResult.Companion.error(th));
    }

    public static final void success(Function1<? super HandleResult, Unit> function1, String str) {
        Intrinsics.checkNotNullParameter(function1, "<this>");
        function1.invoke(HandleResult.Companion.success(str));
    }

    public static void error$default(Function1 function1, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function1, "<this>");
        function1.invoke(HandleResult.Companion.error(str, th));
    }
}
