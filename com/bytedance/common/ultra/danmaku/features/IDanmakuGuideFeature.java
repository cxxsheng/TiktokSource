package com.bytedance.common.ultra.danmaku.features;

import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.List;

/* loaded from: classes14.dex */
public interface IDanmakuGuideFeature extends IDanmakuFeature {

    public interface Generator {
        int generateGuideDanmakus(long j, long j2, List<IDanmakuItem> list);
    }

    void bindGuideDanmakusGenerator(Generator generator);
}
