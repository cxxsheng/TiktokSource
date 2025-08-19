package com.ss.android.ugc.aweme.ml.train;

import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartVirtualPreloadTrainServiceImpl extends SmartCommonPreloadTrainServiceImpl implements SmartVirtualPreloadTrainService {
    public static volatile SmartVirtualPreloadTrainServiceImpl LJIIJ;

    public static SmartVirtualPreloadTrainServiceImpl LJ() {
        if (LJIIJ == null) {
            synchronized (SmartVirtualPreloadTrainServiceImpl.class) {
                if (LJIIJ == null) {
                    LJIIJ = new SmartVirtualPreloadTrainServiceImpl();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService
    public final void collectTrainInput(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZ(aid);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService
    public final void setup(SmartSceneConfig model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LIZLLL(model, "virtual_preload_ml");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadTrainService
    public final void collectTrainLabel(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZIZ(i, aid);
    }
}
