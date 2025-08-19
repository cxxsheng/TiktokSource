package com.ss.android.ugc.aweme.account.saas;

import X.C0V2S;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class IESAccountSaasKit$rootComponentProvider$1 implements C0V2S {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(319));

    @Override // X.C0V2S
    public final DIContainer BH() {
        return (DIContainer) this.a.getValue();
    }
}
