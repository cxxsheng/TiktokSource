package com.ss.android.ugc.aweme.poi.ugc;

import X.C16KL;
import X.C1906430zbK;
import X.C1918040zu3;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class UgcRateListLynxOptimizePlugin extends AbsDitoLifeCyclePlugin {
    public CubeConfig d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "poi_rate_lynx_optimize_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        CubeConfig cubeConfig = this.d;
        if (cubeConfig != null) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Cube.LJIIJ(cubeConfig);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        FragmentActivity activity;
        PoiSetting poiSettingLIZ;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (activity = ditoFragmentLIZIZ.getActivity()) != null && (poiSettingLIZ = C16KL.LIZ()) != null && (poiSettingLIZ.LJIIZILJ() & 8) != 0) {
            if (this.d == null) {
                this.d = C1918040zu3.LIZJ(activity, "cube_poi_ugc");
            }
            CubeConfig cubeConfig = this.d;
            if (cubeConfig != null) {
                ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                CubeCreateThreadStrategy createThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
                CubeDelegateManager.LIZ.LIZJ(cubeConfig, 3, null, createThreadStrategy, createThreadStrategy, null, false);
            }
        }
    }
}
