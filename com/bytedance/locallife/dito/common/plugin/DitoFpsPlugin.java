package com.bytedance.locallife.dito.common.plugin;

import X.C1906380zbF;
import X.C1908150ze6;
import X.C1912680zlP;
import X.C1917310zss;
import X.InterfaceC1908160ze7;
import X.InterfaceC1912690zlQ;
import Y.AObserverS267S0100000_37;
import Y.AObserverS398S0200000_37;
import android.view.Window;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class DitoFpsPlugin extends AbsDitoLifeCyclePlugin {
    public static final /* synthetic */ int f = 0;
    public InterfaceC1908160ze7 d;
    public String e;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "dito_fps_plugin";
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 21));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Integer.MIN_VALUE;
        LJ().LJJJJ().observeForever(new AObserverS398S0200000_37(intRef, this, 0));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        DitoFragment ditoFragmentLJFF;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String str = this.e;
        if (str != null && (ditoFragmentLJFF = LJFF()) != null) {
            Window window = ditoFragmentLJFF.getWindow();
            C1917310zss c1917310zssLIZ = null;
            if (window != null) {
                Dito dito = Dito.LIZ;
                Intrinsics.checkNotNullParameter(dito, "<this>");
                InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(dito);
                if (interfaceC1912690zlQLIZLLL != null) {
                    interfaceC1912690zlQLIZLLL.LJIIIIZZ();
                    C1908150ze6 c1908150ze6 = C1908150ze6.LIZ;
                    if (c1908150ze6 != null) {
                        c1917310zssLIZ = c1908150ze6.LIZ(ditoFragmentLJFF, window, str);
                    }
                }
            }
            this.d = c1917310zssLIZ;
            LJ().LJJJJZI(1, "dito_fps_update_property").observeForever(new AObserverS267S0100000_37(this, 20));
        }
    }
}
