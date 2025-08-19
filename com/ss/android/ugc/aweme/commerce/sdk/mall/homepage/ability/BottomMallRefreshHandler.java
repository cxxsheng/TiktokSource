package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability;

import X.C0NE6;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.defaultimpl.BottomMallRefreshAbilityDefaultImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl.LegouMallServiceDefaultImpl;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;

/* loaded from: classes44.dex */
public final class BottomMallRefreshHandler implements C0NE6 {
    public boolean a;

    @Override // X.C0NE6
    public final boolean yd1() {
        return this.a;
    }

    @Override // X.C0NE6
    public final void Ft0() {
        BottomMallRefreshAbilityDefaultImpl.LJ().LIZIZ(new ALambdaS879S0100000_48(this, 78));
    }

    @Override // X.C0NE6
    public final void Kp() {
        BottomMallRefreshAbilityDefaultImpl.LJ().LIZJ(new ALambdaS879S0100000_48(this, 79));
        LegouMallServiceDefaultImpl.LIZ().LJIIJ();
    }

    @Override // X.C0NE6
    public final void NR0() {
        LegouMallServiceDefaultImpl.LIZ().LJIIJ();
        BottomMallRefreshAbilityDefaultImpl.LJ().LIZ(new ALambdaS879S0100000_48(this, 80));
    }

    @Override // X.C0NE6
    public final void vK0(int i) {
        BottomMallRefreshAbilityDefaultImpl.LJ().LIZLLL(AFLambdaS346S0000000_48.get$arr$(80));
    }
}
