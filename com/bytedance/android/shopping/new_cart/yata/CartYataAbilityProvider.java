package com.bytedance.android.shopping.new_cart.yata;

import X.AbstractC352270Dkk;
import X.AnonymousClass0563;
import X.C0E61;
import X.C352250Dki;
import X.C352300Dkn;
import X.C358370Dua;
import X.C358380Dub;
import X.C359770Dwq;
import X.C360930Dyi;
import X.C990080blL;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363440E6p;
import X.InterfaceC363520E6x;
import android.content.Context;
import com.bytedance.android.shopping.new_cart.yata.abilities.CartYataPageCallbackImpl;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartYataAbilityProvider extends AbstractC352270Dkk {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (C990080blL) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (CartYataPageCallbackImpl) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (YataNetworkAbility) this.LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return (C352250Dki) this.LJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (C358380Dub) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C359770Dwq) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (C352300Dkn) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        Context contextLIZJ = this.LIZ.LIZJ();
        Intrinsics.checkNotNull(contextLIZJ);
        return contextLIZJ;
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C358370Dua) this.LIZJ.getValue();
    }

    public CartYataAbilityProvider(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 749));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 751));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 752));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 755));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(453));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 748));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 754));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(454));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 750));
    }
}
