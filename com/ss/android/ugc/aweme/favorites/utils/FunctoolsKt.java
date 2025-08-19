package com.ss.android.ugc.aweme.favorites.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FunctoolsKt {
    public static final <T, R> Function1<T, R> LIZ(Function1<? super T, ? extends R> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return new ALambdaS923S0100000_39(f, (Function1<? super String, Unit>) 473);
    }
}
