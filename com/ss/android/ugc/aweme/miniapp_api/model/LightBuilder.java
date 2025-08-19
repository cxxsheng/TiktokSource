package com.ss.android.ugc.aweme.miniapp_api.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class LightBuilder<T> {
    public final T inst;

    public final T build() {
        return this.inst;
    }

    public LightBuilder(T t2) {
        this.inst = t2;
    }

    public final LightBuilder<T> fill(Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.inst);
        return this;
    }
}
