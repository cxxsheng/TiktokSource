package com.ss.android.ugc.aweme.im.contactpicker.utils;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes45.dex */
public final class CommonExtKt {
    public static final <T> void LIZIZ(MutableSharedFlow<T> mutableSharedFlow, CoroutineScope scope, T t2) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new CommonExtKt$emitIn$1(mutableSharedFlow, t2, null), 3, null);
    }

    public static final <T> void LIZ(Flow<? extends T> flow, LifecycleOwner lifecycleOwner, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(action, "action");
        LifecycleCoroutineScope scope = LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle());
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new CommonExtKt$collectWithCoroutineScope$1(flow, action, null), 3, null);
    }
}
