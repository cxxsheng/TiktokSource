package com.bytedance.android.shopping.new_cart.container;

import X.AbstractC360950Dyk;
import X.C357620DtN;
import X.C358220DuL;
import X.C360930Dyi;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartSliceCustomWidgetAdapterComponent extends AbstractC360950Dyk {
    public final C360930Dyi LIZIZ;
    public WeakReference<C358220DuL> LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final C357620DtN LJI;

    @Override // X.AbstractC360950Dyk
    public final void LJIIIZ() {
        CartTemplateMgr.INSTANCE.updateCurrentAdapter(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartSliceCustomWidgetAdapterComponent(C360930Dyi objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = new WeakReference<>(null);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 686));
        this.LJI = new C357620DtN(new ALambdaS838S0100000_7(this, 685), new ALambdaS891S0100000_7(this, 417), new ALambdaS891S0100000_7(this, 418), new ALambdaS891S0100000_7(this, 419), new ALambdaS891S0100000_7(this, 420));
        CartTemplateMgr.INSTANCE.updateCurrentAdapter(this);
    }
}
