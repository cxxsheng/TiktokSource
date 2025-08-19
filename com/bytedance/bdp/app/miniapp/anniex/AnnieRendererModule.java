package com.bytedance.bdp.app.miniapp.anniex;

import X.AbstractC472750IZa;
import X.C484380IsL;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class AnnieRendererModule extends AbstractC472750IZa {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // X.AbstractC472750IZa
    public final C484380IsL LIZ() {
        return (C484380IsL) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return (AbsContextServiceFetcher) this.LIZ.getValue();
    }

    public AnnieRendererModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(37));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(38));
    }
}
