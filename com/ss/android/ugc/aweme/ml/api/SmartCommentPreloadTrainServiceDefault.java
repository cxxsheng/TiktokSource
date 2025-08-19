package com.ss.android.ugc.aweme.ml.api;

import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartCommentPreloadTrainServiceDefault implements SmartCommentPreloadTrainService {
    public final boolean enabled;

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public void collectTrainInput(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public void collectTrainLabel(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadTrainService
    public void setup(SmartSceneConfig model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public boolean getEnabled() {
        return this.enabled;
    }
}
