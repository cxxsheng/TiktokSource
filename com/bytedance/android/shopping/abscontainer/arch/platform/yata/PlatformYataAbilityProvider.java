package com.bytedance.android.shopping.abscontainer.arch.platform.yata;

import X.AbstractC352270Dkk;
import X.AbstractC355830DqU;
import X.AnonymousClass0563;
import X.C0E61;
import X.C352300Dkn;
import X.C352800Dlb;
import X.C355600Dq7;
import X.C355810DqS;
import X.C355840DqV;
import X.C356200Dr5;
import X.C356360DrL;
import X.C356580Drh;
import X.C990080blL;
import X.InterfaceC354840Dot;
import X.InterfaceC355980Dqj;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363440E6p;
import X.InterfaceC363520E6x;
import android.content.Context;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlatformYataAbilityProvider<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbstractC352270Dkk {
    public final C355810DqS LIZ;
    public final AbstractC355830DqU<STATE, PROPS> LIZIZ;
    public final InterfaceC355980Dqj LIZJ;
    public final C356200Dr5 LIZLLL;
    public C356580Drh<STATE, PROPS> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZJ.getContainerContext();
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (C990080blL) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (PlatformYataPageCallbackImpl) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (YataNetworkAbility) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return (C355600Dq7) this.LJIIL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (C356360DrL) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C355840DqV) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (C352300Dkn) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C352800Dlb) this.LJFF.getValue();
    }

    public PlatformYataAbilityProvider(C355810DqS props, AbstractC355830DqU<STATE, PROPS> uplinkApiProtocol, InterfaceC355980Dqj platformContainerDelegate, C356200Dr5 tracker) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(uplinkApiProtocol, "uplinkApiProtocol");
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.LIZ = props;
        this.LIZIZ = uplinkApiProtocol;
        this.LIZJ = platformContainerDelegate;
        this.LIZLLL = tracker;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(252));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((PlatformYataAbilityProvider) this, 145));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((PlatformYataAbilityProvider) this, 146));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(253));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((PlatformYataAbilityProvider) this, 148));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((PlatformYataAbilityProvider) this, 149));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(254));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((PlatformYataAbilityProvider) this, 150));
    }
}
