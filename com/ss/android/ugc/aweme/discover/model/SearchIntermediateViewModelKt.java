package com.ss.android.ugc.aweme.discover.model;

import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SearchIntermediateViewModelKt {
    @Deprecated(message = "此处的 lazy 已废弃, unsafe !!!")
    public static final <T> Lazy<T> LIZ(Function0<? extends T> function0) {
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) function0);
    }
}
