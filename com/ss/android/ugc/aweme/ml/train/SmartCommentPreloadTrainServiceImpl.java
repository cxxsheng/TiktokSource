package com.ss.android.ugc.aweme.ml.train;

import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartCommentPreloadTrainServiceImpl extends SmartCommonPreloadTrainServiceImpl implements SmartCommentPreloadTrainService {
    public static volatile SmartCommentPreloadTrainServiceImpl LJIIJ;

    public static SmartCommentPreloadTrainServiceImpl LJ() {
        if (LJIIJ == null) {
            synchronized (SmartCommentPreloadTrainServiceImpl.class) {
                if (LJIIJ == null) {
                    LJIIJ = new SmartCommentPreloadTrainServiceImpl();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public final void collectTrainInput(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZ(aid);
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public final void setup(SmartSceneConfig model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LIZLLL(model, "comment_preload_ml");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public final void collectTrainLabel(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZIZ(i, aid);
    }
}
