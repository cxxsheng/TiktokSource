package com.bytedance.locallife.dito.common.plugin;

import X.C1276160jCl;
import X.C1912220zkf;
import Y.AObserverS259S0100000_29;
import android.view.View;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoCubeListenerPlugin extends AbsDitoPlugin implements ICubeGlobalListener {
    @Override // com.bytedance.locallife.cube.api.i.ICubeGlobalListener
    public final void onFirstScreen(IPoiLynxKitDelegate cubeInstance) {
        Intrinsics.checkNotNullParameter(cubeInstance, "cubeInstance");
        C1912220zkf.LJIILJJIL(LJI(), 0L, new ALambdaS562S0200000_37(this, cubeInstance, 63));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeGlobalListener
    public final void onLoadStart(IPoiLynxKitDelegate cubeInstance) {
        Intrinsics.checkNotNullParameter(cubeInstance, "cubeInstance");
        C1912220zkf.LJIILJJIL(LJI(), 0L, new ALambdaS562S0200000_37(this, cubeInstance, 64));
    }

    public static BaseDitoView LJIIIIZZ(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof BaseDitoView) {
            return (BaseDitoView) view;
        }
        if (view.getParent() == null) {
            return null;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return LJIIIIZZ(view2);
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        super.LIZJ(ditoViewModel);
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LIZ.add(this);
        LJI().g.LJJLIIIIJ().observeForever(new AObserverS259S0100000_29(this, 5));
    }
}
