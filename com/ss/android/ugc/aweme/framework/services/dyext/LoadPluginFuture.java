package com.ss.android.ugc.aweme.framework.services.dyext;

import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use Hive.getPlugin")
/* loaded from: classes45.dex */
public class LoadPluginFuture {
    public final Lazy scope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(433));

    public LoadPluginFuture onFailure(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this;
    }

    private final LoadPluginScope getScope() {
        return (LoadPluginScope) this.scope$delegate.getValue();
    }

    public LoadPluginFuture then(Function1<? super LoadPluginScope, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getScope());
        return this;
    }
}
