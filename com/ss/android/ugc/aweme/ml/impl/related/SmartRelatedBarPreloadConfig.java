package com.ss.android.ugc.aweme.ml.impl.related;

import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartRelatedBarPreloadConfig extends SmartSceneConfig {
    public SmartRelatedBarPreloadConfig() {
        setScene("smart_related_bar_preload");
        this.outType = "regression";
        this.nextRealCnt = 2;
        setRealUnique(true);
    }
}
