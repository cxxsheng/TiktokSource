package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuPlayer$guideDanmakusGenerator$1 implements IDanmakuGuideFeature.Generator {
    public IDanmakuGuideFeature.Generator customGuideGenerator;

    public final IDanmakuGuideFeature.Generator getCustomGuideGenerator() {
        return this.customGuideGenerator;
    }

    public final void setCustomGuideGenerator(IDanmakuGuideFeature.Generator generator) {
        this.customGuideGenerator = generator;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature.Generator
    public int generateGuideDanmakus(long j, long j2, List<IDanmakuItem> showTimeSortedData) {
        Intrinsics.checkNotNullParameter(showTimeSortedData, "showTimeSortedData");
        IDanmakuGuideFeature.Generator generator = this.customGuideGenerator;
        if (generator != null) {
            return generator.generateGuideDanmakus(j, j2, showTimeSortedData);
        }
        return 0;
    }
}
