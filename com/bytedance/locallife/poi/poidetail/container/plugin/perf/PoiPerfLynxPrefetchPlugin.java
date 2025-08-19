package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C1902850zVY;
import X.C1905160zZH;
import X.C1906380zbF;
import Y.AObserverS267S0100000_37;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.ApplicableScene;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfLynxPrefetchPlugin extends PoiDetailBizContainerPlugin {
    public PoiCardPreloadManager d;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiCardPreloadManager poiCardPreloadManager = this.d;
        if (poiCardPreloadManager != null) {
            poiCardPreloadManager.LJI();
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_delay_preload", 0) == 0) {
            ApplicableScene applicableScene = ApplicableScene.INPAGE_PRELOAD;
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str = poiBundleLJIJJLI.sessionId;
            } else {
                str = null;
            }
            this.d = new PoiCardPreloadManager(applicableScene, str);
            LJ().LJJIII().observeForever(new AObserverS267S0100000_37(this, 172));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        boolean z;
        String str;
        DitoFragment ditoFragmentLJFF;
        FragmentActivity activity;
        PoiCardPreloadManager poiCardPreloadManager;
        String str2;
        String str3;
        String str4;
        DitoFragment ditoFragmentLJFF2;
        FragmentActivity activity2;
        PoiCardPreloadManager poiCardPreloadManager2;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        int i = 0;
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_delay_preload", 0) == 2) {
            z = true;
        } else {
            z = false;
        }
        String str7 = null;
        if (z) {
            ApplicableScene applicableScene = ApplicableScene.INPAGE_PRELOAD;
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str4 = poiBundleLJIJJLI.sessionId;
            } else {
                str4 = null;
            }
            this.d = new PoiCardPreloadManager(applicableScene, str4);
            if (LJ().LJJIII().getValue() != null && (ditoFragmentLJFF2 = LJFF()) != null && (activity2 = ditoFragmentLJFF2.getActivity()) != null && (poiCardPreloadManager2 = this.d) != null) {
                PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
                if (poiBundleLJIJJLI2 != null) {
                    str5 = poiBundleLJIJJLI2.bizCode;
                } else {
                    str5 = null;
                }
                PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
                if (poiBundleLJIJJLI3 != null && (str6 = poiBundleLJIJJLI3.backendType) != null) {
                    str7 = str6;
                } else {
                    PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
                    if (poiBundleLJIJJLI4 != null) {
                        str7 = poiBundleLJIJJLI4.poiBackendTypeCode;
                    }
                }
                ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 216);
                if (!HostServiceUtilsKt.LJJIZ().LIZLLL()) {
                    Pair<C1902850zVY, List<C1905160zZH>> pairLIZ = poiCardPreloadManager2.LIZ(str5, str7);
                    int i2 = pairLIZ.getFirst().LIZ;
                    for (C1905160zZH c1905160zZH : pairLIZ.getSecond()) {
                        if (!((Boolean) aLambdaS868S0100000_37.invoke()).booleanValue()) {
                            CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                            if (c1905160zZH.LIZJ) {
                                cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
                            }
                            if (poiCardPreloadManager2.LJFF(activity2, str5, c1905160zZH, cubeCreateThreadStrategy, cubeCreateThreadStrategy)) {
                                i++;
                            }
                        } else {
                            return;
                        }
                    }
                    CubeCreateThreadStrategy cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                    if (pairLIZ.getFirst().LIZIZ) {
                        cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_IO_THREAD;
                    }
                    if (!((Boolean) aLambdaS868S0100000_37.invoke()).booleanValue()) {
                        poiCardPreloadManager2.LIZJ(activity2, str5, i2 - i, cubeCreateThreadStrategy2, aLambdaS868S0100000_37);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_delay_preload", 0) == 1) {
            ApplicableScene applicableScene2 = ApplicableScene.INPAGE_PRELOAD;
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if (poiBundleLJIJJLI5 != null) {
                str = poiBundleLJIJJLI5.sessionId;
            } else {
                str = null;
            }
            this.d = new PoiCardPreloadManager(applicableScene2, str);
            if (LJ().LJJIII().getValue() != null && (ditoFragmentLJFF = LJFF()) != null && (activity = ditoFragmentLJFF.getActivity()) != null && (poiCardPreloadManager = this.d) != null) {
                PoiBundle poiBundleLJIJJLI6 = LJIJJLI();
                if (poiBundleLJIJJLI6 != null) {
                    str2 = poiBundleLJIJJLI6.bizCode;
                } else {
                    str2 = null;
                }
                PoiBundle poiBundleLJIJJLI7 = LJIJJLI();
                if (poiBundleLJIJJLI7 != null && (str3 = poiBundleLJIJJLI7.backendType) != null) {
                    str7 = str3;
                } else {
                    PoiBundle poiBundleLJIJJLI8 = LJIJJLI();
                    if (poiBundleLJIJJLI8 != null) {
                        str7 = poiBundleLJIJJLI8.poiBackendTypeCode;
                    }
                }
                poiCardPreloadManager.LJ(activity, str2, str7);
            }
        }
    }
}
