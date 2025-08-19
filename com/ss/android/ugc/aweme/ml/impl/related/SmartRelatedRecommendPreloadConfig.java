package com.ss.android.ugc.aweme.ml.impl.related;

import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartRelatedRecommendPreloadConfig extends SmartSceneConfig {
    public SmartRelatedRecommendPreloadConfig() {
        setScene("smart_related_rec_preload");
        this.outType = "regression";
        this.nextRealCnt = 2;
        setRealUnique(true);
    }
}
