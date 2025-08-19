package com.ss.android.ugc.aweme.local_test.services.openplatform;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class DefaultMiniGameReflectImpl implements IMiniGameReflectService {
    @Override // com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameReflectService
    public void initCoverage() {
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniGameReflectService
    public Pair<Integer, String> reflect(JSONObject model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new Pair<>(0, "default reflect impl");
    }
}
