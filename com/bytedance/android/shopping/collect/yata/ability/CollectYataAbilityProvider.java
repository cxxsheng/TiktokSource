package com.bytedance.android.shopping.collect.yata.ability;

import X.AbstractC352270Dkk;
import X.AnonymousClass0563;
import X.C0E61;
import X.C352300Dkn;
import X.C352830Dle;
import X.C353110Dm6;
import X.C356990DsM;
import X.C357090DsW;
import X.C357160Dsd;
import X.C990080blL;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363440E6p;
import X.InterfaceC363520E6x;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataAbilityProvider extends AbstractC352270Dkk {
    public final Context LIZ;
    public final CollectYataFragment LIZIZ;
    public final YataSliceRenderInfo LIZJ;
    public final Lazy LIZLLL;
    public final String LJ;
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
        return this.LIZ;
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (C990080blL) this.LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (C356990DsM) this.LJIIL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (YataNetworkAbility) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return (C357090DsW) this.LJIIJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return (C353110Dm6) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C357160Dsd) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (C352300Dkn) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C352830Dle) this.LJIIJJI.getValue();
    }

    public CollectYataAbilityProvider(Context context, CollectYataFragment fragment, YataSliceRenderInfo sliceRenderInfo) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sliceRenderInfo, "sliceRenderInfo");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = sliceRenderInfo;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 539));
        if (ECAppInfoService.INSTANCE.isNightMode()) {
            str = "dark";
        } else {
            str = "light";
        }
        this.LJ = str;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 538));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(363));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 542));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 543));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 537));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 544));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(362));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 540));
    }
}
