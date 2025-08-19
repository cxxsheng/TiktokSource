package com.bytedance.android.scope.internal;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class SimpleScope<S extends InterfaceC1530005s7> implements InterfaceC1530005s7, InterfaceC21081417Uz<S> {
    public final S parentScope;

    @Override // X.InterfaceC21081417Uz
    public S getParentScope() {
        return this.parentScope;
    }

    public SimpleScope(S parentScope) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        this.parentScope = parentScope;
    }
}
