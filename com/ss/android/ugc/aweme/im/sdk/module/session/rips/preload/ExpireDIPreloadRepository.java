package com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload;

import X.C1865900yXx;
import X.InterfaceC1866910yZa;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ExpireDIPreloadRepository<T> extends C1865900yXx<T> {
    public boolean e;

    @Override // X.C1865900yXx
    public final void LIZ(InterfaceC1866910yZa container) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.e) {
            container.LJII(this.b, this.c, new Function0<T>(this) { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ExpireDIPreloadRepository$bind$1
                public final Lazy a;

                @Override // kotlin.jvm.functions.Function0
                public final T invoke() {
                    return (T) this.a.getValue();
                }

                {
                    this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 625));
                }
            });
        } else {
            this.e = true;
            super.LIZ(container);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpireDIPreloadRepository(Class clazz, Function0 delegate) {
        super(clazz, null, delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
    }
}
