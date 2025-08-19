package com.bytedance.jedi.arch;

import X.C693630R2o;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class JediPairEvent<A, B> extends C693630R2o<Pair<? extends A, ? extends B>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JediPairEvent(Pair<? extends A, ? extends B> value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
