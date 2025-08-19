package com.ss.android.ugc.aweme.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.experiment.ImageFileCacheOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes32.dex */
public class ImageCacheLancet {
    public static ConcurrentHashMap<String, Boolean> cacheMap = new ConcurrentHashMap<>();

    public DataSource<Void> prefetchToDiskCache(ImageRequest imageRequest, Object obj) {
        if (!Lego.INSTANCE.isBootFinish()) {
            ConcurrentHashMap<String, Boolean> concurrentHashMap = cacheMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(imageRequest.getSourceUri().getScheme());
            sb.append("://");
            sb.append(imageRequest.getSourceUri().getPath());
            concurrentHashMap.put(StringBuilderCache.release(sb), Boolean.TRUE);
        }
        return (DataSource) Origin.call();
    }

    public void put(CacheKey cacheKey, EncodedImage encodedImage) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
        } else {
            if (((Boolean) ImageFileCacheOpt.LIZ.getValue()).booleanValue() && !Lego.INSTANCE.isBootFinish() && cacheMap.get(cacheKey.getUriString()) != Boolean.TRUE) {
                return;
            }
            Origin.callVoid();
        }
    }
}
