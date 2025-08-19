package com.bytedance.android.shopping.sku.inner.yata.abilities;

import X.AbstractC352270Dkk;
import X.AnonymousClass0563;
import X.C0E61;
import X.C351600Djf;
import X.C351670Djm;
import X.C351800Djz;
import X.C352280Dkl;
import X.C352300Dkn;
import X.C352820Dld;
import X.C990080blL;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363440E6p;
import X.InterfaceC363520E6x;
import android.content.Context;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataAbilityProvider extends AbstractC352270Dkk {
    public final Context LIZ;
    public final SkuYataFragment LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (C990080blL) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (C352280Dkl) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (YataNetworkAbility) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return (C351800Djz) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (C351600Djf) this.LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C351670Djm) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (C352300Dkn) this.LJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C352820Dld) this.LJIIIIZZ.getValue();
    }

    public SkuYataAbilityProvider(Context context, SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 994));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(694));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 997));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 998));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 993));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 999));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(693));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 995));
    }
}
