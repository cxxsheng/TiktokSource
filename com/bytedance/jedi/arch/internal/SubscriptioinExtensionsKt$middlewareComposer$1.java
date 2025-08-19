package com.bytedance.jedi.arch.internal;

import com.bytedance.jedi.arch.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public final class SubscriptioinExtensionsKt$middlewareComposer$1 extends Lambda implements Function1<State, State> {
    public final /* synthetic */ KProperty1<State, State> $subprop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscriptioinExtensionsKt$middlewareComposer$1(KProperty1<State, State> kProperty1) {
        super(1);
        this.$subprop = kProperty1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ State invoke(State state) {
        State it = state;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.$subprop.invoke(it);
    }
}
