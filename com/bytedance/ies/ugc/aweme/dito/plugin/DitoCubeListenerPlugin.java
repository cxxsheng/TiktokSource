package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C506350Jmg;
import android.view.View;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoCubeListenerPlugin extends AbsDitoPlugin implements ICubeGlobalListener {
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener
    public final void onFirstScreen(IPoiLynxKitDelegate cubeInstance) {
        Intrinsics.checkNotNullParameter(cubeInstance, "cubeInstance");
        DitoExtUtilsKt.LJIILJJIL(LJ(), 0L, new ALambdaS562S0200000_37(this, cubeInstance, 45));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener
    public final void onLoadStart(IPoiLynxKitDelegate cubeInstance) {
        Intrinsics.checkNotNullParameter(cubeInstance, "cubeInstance");
        DitoExtUtilsKt.LJIILJJIL(LJ(), 0L, new ALambdaS562S0200000_37(this, cubeInstance, 46));
    }

    public static BaseDitoView LJI(View view) {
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
        return LJI(view2);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        super.LIZJ(ditoViewModel);
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LIZ.add(this);
        LJ().g.LJJLI().observeForever(new C506350Jmg(new ALambdaS921S0100000_37(this, 172)));
    }
}
