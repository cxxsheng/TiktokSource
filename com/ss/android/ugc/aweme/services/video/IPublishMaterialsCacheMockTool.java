package com.ss.android.ugc.aweme.services.video;

/* loaded from: classes5.dex */
public interface IPublishMaterialsCacheMockTool {
    boolean mockImageCacheFileBroke(String str);

    boolean mockImageClearCache();

    boolean mockVideoCacheFileBroke(String str);

    boolean mockVideoClearCache();

    boolean mockVideoUriNotMatch(String str);
}
