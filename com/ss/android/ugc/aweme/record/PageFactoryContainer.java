package com.ss.android.ugc.aweme.record;

import X.InterfaceC689670Qug;
import X.InterfaceC689690Qui;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class PageFactoryContainer implements InterfaceC689690Qui {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(423));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(424));

    @Override // X.InterfaceC689690Qui
    public final InterfaceC689670Qug LIZIZ() {
        return (InterfaceC689670Qug) this.LIZ.getValue();
    }

    @Override // X.InterfaceC689690Qui
    public final InterfaceC689670Qug LIZJ() {
        return (InterfaceC689670Qug) this.LIZIZ.getValue();
    }
}
