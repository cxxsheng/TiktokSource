package com.ss.android.ugc.aweme.socialrelation.relation.mate.operate;

import X.C19311410a5;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ApplyMateEvent {
    public final List<C19311410a5> LIZ;
    public final Lazy LIZIZ;

    public final List<C19311410a5> LIZ() {
        return (List) this.LIZIZ.getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApplyMateEvent:%s", this.LIZ);
    }

    public ApplyMateEvent(List<C19311410a5> mateCommitResults) {
        Intrinsics.checkNotNullParameter(mateCommitResults, "mateCommitResults");
        this.LIZ = mateCommitResults;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 735));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplyMateEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ApplyMateEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
