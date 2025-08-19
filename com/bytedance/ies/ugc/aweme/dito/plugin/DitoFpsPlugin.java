package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1917160zsd;
import X.C2401111IsM;
import X.C506390Jmk;
import android.view.Window;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class DitoFpsPlugin extends AbsDitoLifeCyclePlugin {
    public static final /* synthetic */ int f = 0;
    public C1917160zsd d;
    public String e;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_fps_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJIII().observeForever(new C506390Jmk(new ALambdaS921S0100000_37(this, 186)));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Integer.MIN_VALUE;
        LIZ().LJJJIL().observeForever(new C506390Jmk(new ALambdaS510S0200000_37(intRef, this, 25)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (C2401111IsM.LIZIZ.LLLFFI()) {
            C1917160zsd c1917160zsd = this.d;
            if (c1917160zsd != null) {
                c1917160zsd.LIZ.getViewTreeObserver().removeOnWindowAttachListener(c1917160zsd.LIZLLL);
                c1917160zsd.LIZ.getViewTreeObserver().removeOnWindowAttachListener(c1917160zsd.LJ);
            }
            this.d = null;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        DitoFragment ditoFragmentLIZIZ;
        C1917160zsd c1917160zsdLIZ;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String str = this.e;
        if (str != null && (ditoFragmentLIZIZ = LIZIZ()) != null) {
            Window window = ditoFragmentLIZIZ.getWindow();
            if (window != null) {
                FpsKit.INSTANCE.getClass();
                c1917160zsdLIZ = FpsKit.LIZ(ditoFragmentLIZIZ, window, str);
            } else {
                c1917160zsdLIZ = null;
            }
            this.d = c1917160zsdLIZ;
            LIZ().LJJJJZ(1, "dito_fps_update_property").observeForever(new C506390Jmk(new ALambdaS921S0100000_37(this, 185)));
        }
    }
}
