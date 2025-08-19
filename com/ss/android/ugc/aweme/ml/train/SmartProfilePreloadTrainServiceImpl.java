package com.ss.android.ugc.aweme.ml.train;

import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartProfilePreloadTrainServiceImpl extends SmartCommonPreloadTrainServiceImpl implements SmartProfilePreloadTrainService {
    public static volatile SmartProfilePreloadTrainServiceImpl LJIIJ;

    public static SmartProfilePreloadTrainServiceImpl LJ() {
        if (LJIIJ == null) {
            synchronized (SmartProfilePreloadTrainServiceImpl.class) {
                if (LJIIJ == null) {
                    LJIIJ = new SmartProfilePreloadTrainServiceImpl();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService
    public final void collectTrainInput(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZ(aid);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService
    public final void setup(SmartSceneConfig model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LIZLLL(model, "profile_preload_ml");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadTrainService
    public final void collectTrainLabel(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZIZ(i, aid);
    }
}
