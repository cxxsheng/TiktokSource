package com.ss.android.ugc.aweme.rewarded_ad.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class LightBuilder<T> {
    public final T LIZ;

    public final T build() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightBuilder(AdInfo adInfo) {
        this.LIZ = adInfo;
    }

    public final LightBuilder<T> fill(Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LIZ);
        return this;
    }
}
