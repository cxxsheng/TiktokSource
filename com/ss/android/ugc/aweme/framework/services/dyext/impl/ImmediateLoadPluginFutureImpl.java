package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImmediateLoadPluginFutureImpl extends LoadPluginFuture {
    public final Lazy scope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(434));

    private final LoadPluginScope getScope() {
        return (LoadPluginScope) this.scope$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginFuture
    public LoadPluginFuture then(Function1<? super LoadPluginScope, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getScope());
        return this;
    }
}
