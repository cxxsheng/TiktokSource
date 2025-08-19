package com.ss.android.ugc.aweme.c2page.common.config;

import X.InterfaceC21284918Bg;
import X.InterfaceC21285018Bh;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class C2FeedCommonConfigFactoryAdapter implements InterfaceC21284918Bg {
    public final InterfaceC21284918Bg LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C18BV
    public final String getId() {
        return this.LIZIZ.getId();
    }

    @Override // X.InterfaceC21284918Bg
    public final InterfaceC21285018Bh LIZ() {
        return (InterfaceC21285018Bh) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC21284918Bg
    public final String getEventType() {
        return (String) this.LIZJ.getValue();
    }

    public C2FeedCommonConfigFactoryAdapter(InterfaceC21284918Bg realFactory) {
        Intrinsics.checkNotNullParameter(realFactory, "realFactory");
        this.LIZIZ = realFactory;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 157));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 156));
    }
}
