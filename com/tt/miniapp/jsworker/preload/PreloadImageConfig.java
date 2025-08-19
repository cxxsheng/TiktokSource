package com.tt.miniapp.jsworker.preload;

import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PreloadImageConfig {
    public final String cacheUrl;
    public final String url;

    public PreloadImageConfig(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.cacheUrl = WorkerPrefetchSetting.getImgCacheIgnoreQuery() ? WebImageCachePool.getUrlClearQuery(url) : url;
    }
}
