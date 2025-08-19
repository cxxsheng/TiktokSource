package com.ss.android.ugc.aweme.ml.api;

import X.C13A5;
import X.C500510JdG;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartTrainServiceDefault implements SmartTrainService {
    public final boolean enabled;

    @Override // com.ss.android.ugc.aweme.ml.api.SmartTrainService
    public void addTrainTask(String scene, List<C500510JdG> trainSets, List<C500510JdG> valSets, C13A5 trainInfo) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(trainSets, "trainSets");
        Intrinsics.checkNotNullParameter(valSets, "valSets");
        Intrinsics.checkNotNullParameter(trainInfo, "trainInfo");
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartTrainService
    public boolean getEnabled() {
        return this.enabled;
    }
}
