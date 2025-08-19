package com.ss.android.ugc.aweme.services.share_story.cloud;

import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;

/* loaded from: classes11.dex */
public interface ICloudCompileManager {
    CloudCacheKey cloudCacheKey();

    DynamicLayout getLayout();

    boolean isSupportCloudCompile();
}
