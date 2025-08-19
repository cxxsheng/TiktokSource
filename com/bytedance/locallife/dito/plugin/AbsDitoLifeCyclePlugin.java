package com.bytedance.locallife.dito.plugin;

import X.C1906380zbF;
import X.C1916040zqp;
import Y.AObserverS261S0100000_31;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsDitoLifeCyclePlugin extends AbsDitoPlugin {
    public void LJIIIIZZ(C1916040zqp fmpData) {
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
    }

    public void LJIIIZ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIJJI(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILLIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIZILJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public void LJII() {
        super.LJII();
        LJI().g.LJJL().observeForever(new AObserverS261S0100000_31(this, 5));
        LJI().g.LJJLI().observeForever(new AObserverS261S0100000_31(this, 6));
        LJI().g.LJJLIL().observeForever(new AObserverS261S0100000_31(this, 7));
        LJI().g.LJJJLL().observeForever(new AObserverS261S0100000_31(this, 8));
        LJI().g.LJJLIIIJLLLLLLLZ().observeForever(new AObserverS261S0100000_31(this, 9));
        LJI().g.LJJLIIIJLJLI().observeForever(new AObserverS261S0100000_31(this, 10));
        LJI().g.LJJLIIIJL().observeForever(new AObserverS261S0100000_31(this, 11));
        LJI().g.LJJLIIJ().observeForever(new AObserverS261S0100000_31(this, 12));
        LJI().g.LJJLIIIJ().observeForever(new AObserverS261S0100000_31(this, 13));
        LJI().g.LJJLIIIIJ().observeForever(new AObserverS261S0100000_31(this, 1));
        LJI().g.LJJLIIIJILLIZJL().observeForever(new AObserverS261S0100000_31(this, 2));
        LJI().g.LJJLIIIJJIZ().observeForever(new AObserverS261S0100000_31(this, 3));
        LJI().g.LJJLIIIJJI().observeForever(new AObserverS261S0100000_31(this, 4));
    }
}
