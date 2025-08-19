package com.bytedance.common.ultra.danmaku.cache;

import android.graphics.Bitmap;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;

/* loaded from: classes14.dex */
public interface BitmapProvider {
    void clearCache();

    Bitmap obtainNew(int i, int i2, Bitmap.Config config);

    Bitmap obtainReuse(int i, int i2, Bitmap.Config config);

    Bitmap obtainSame(ICacheKey iCacheKey);

    void recycle(ICacheKey iCacheKey, Bitmap bitmap);

    void saveSame(ICacheKey iCacheKey, Bitmap bitmap);
}
