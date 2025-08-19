package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C506330Jme;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsDitoLifeCyclePlugin extends AbsDitoPlugin {
    public void LJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIIZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
    }

    public void LJIILJJIL(boolean z) {
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public void LJFF() {
        super.LJFF();
        LJ().g.LJJJZ().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 150)));
        LJ().g.LJJL().observeForever(new C506330Jme(new ALambdaS915S0100000_31(this, 101)));
        LJ().g.LJJLIIJ().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 151)));
        LJ().g.LJJJLIIL().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 152)));
        LJ().g.LJJLIIIJLJLI().observeForever(new C506330Jme(new ALambdaS915S0100000_31(this, 102)));
        LJ().g.LJJLIIIJL().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 153)));
        LJ().g.LJJLIIIJJIZ().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 154)));
        LJ().g.LJJLIIIJLLLLLLLZ().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 155)));
        LJ().g.LJJLIIIIJ().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 156)));
        LJ().g.LJJLI().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 148)));
        LJ().g.LJJLIIIJ().observeForever(new C506330Jme(new ALambdaS915S0100000_31(this, 100)));
        LJ().g.LJJLIIIJJI().observeForever(new C506330Jme(new ALambdaS921S0100000_37(this, 149)));
    }
}
