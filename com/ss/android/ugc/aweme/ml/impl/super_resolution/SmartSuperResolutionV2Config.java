package com.ss.android.ugc.aweme.ml.impl.super_resolution;

import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartSuperResolutionV2Config extends SmartSceneConfig {
    public SmartSuperResolutionV2Config() {
        setScene("smart_super_resolution_predict_v2");
        this.outType = "regression";
        this.nextRealCnt = 1;
    }
}
