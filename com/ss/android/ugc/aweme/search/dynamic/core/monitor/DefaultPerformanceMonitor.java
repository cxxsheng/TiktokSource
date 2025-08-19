package com.ss.android.ugc.aweme.search.dynamic.core.monitor;

import X.AbstractC894190Yvm;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DefaultPerformanceMonitor {
    public final DynamicCardContext LIZ;
    public final Lazy LIZIZ;

    public final AbstractC894190Yvm LIZIZ() {
        return (AbstractC894190Yvm) this.LIZIZ.getValue();
    }

    public DefaultPerformanceMonitor(DynamicCardContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 974));
    }

    public final void LIZ(String hashCode, String searchResultId, String str) {
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        AbstractC894190Yvm abstractC894190YvmLIZIZ = LIZIZ();
        if (abstractC894190YvmLIZIZ != null) {
            abstractC894190YvmLIZIZ.LJIILL(hashCode, searchResultId, str);
        }
    }
}
