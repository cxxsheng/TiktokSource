package com.ss.android.ugc.aweme.cache.pipeline;

import X.C1GES;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PipelineContext<R> {
    public final R LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Map<Class<?>, Object> LIZLLL;

    public final C1GES LIZ() {
        return (C1GES) this.LIZJ.getValue();
    }

    public PipelineContext(R r, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = r;
        this.LIZIZ = tag;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((PipelineContext) this, 124));
        this.LIZLLL = new LinkedHashMap();
    }
}
