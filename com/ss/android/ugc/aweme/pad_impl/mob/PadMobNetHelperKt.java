package com.ss.android.ugc.aweme.pad_impl.mob;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class PadMobNetHelperKt {
    public static final <T> Object LIZ(String str, String str2, String str3, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return CoroutineScopeKt.coroutineScope(new PadMobNetHelperKt$executeRpc$2(str, str2, str3, System.currentTimeMillis(), function1, null), continuation);
    }
}
