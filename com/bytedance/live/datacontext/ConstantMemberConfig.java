package com.bytedance.live.datacontext;

import X.C1606470rnW;
import X.InterfaceC1702506eq;
import io.reactivex.Completable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes27.dex */
public final class ConstantMemberConfig<T> extends C1606470rnW<InterfaceC1702506eq<T>> {
    public Function0<? extends T> LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public ConstantMemberConfig(Completable onCleared, Function0<? extends T> fallback) {
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        AnonymousClass1 valueGetter = new PropertyReference1Impl() { // from class: com.bytedance.live.datacontext.ConstantMemberConfig.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC1702506eq) obj).getValue();
            }
        };
        Intrinsics.checkNotNullParameter(valueGetter, "valueGetter");
        super(onCleared, new ALambdaS897S0100000_13(valueGetter, (Function1<Object, ? extends Object>) 57));
        this.LIZLLL = fallback;
    }
}
