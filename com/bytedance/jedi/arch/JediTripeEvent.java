package com.bytedance.jedi.arch;

import X.C693630R2o;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class JediTripeEvent<A, B, C> extends C693630R2o<Triple<? extends A, ? extends B, ? extends C>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JediTripeEvent(Triple<? extends A, ? extends B, ? extends C> value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
