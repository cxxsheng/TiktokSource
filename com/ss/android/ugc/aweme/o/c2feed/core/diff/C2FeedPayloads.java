package com.ss.android.ugc.aweme.o.c2feed.core.diff;

import X.C1686720tsx;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class C2FeedPayloads {
    public final Set<C1686720tsx> LIZ = new LinkedHashSet();

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 0, null, AFLambdaS411S0000000_51.get$arr$(98), 31, null);
    }

    public final void LIZ(C1686720tsx target, Function1 onChange) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        if (this.LIZ.contains(target)) {
            onChange.invoke(target);
        }
    }
}
