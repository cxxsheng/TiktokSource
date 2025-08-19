package com.bytedance.common.ultra.danmaku.cache;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SimpleBitmapProviderImpl implements BitmapProvider {
    public static final int $stable = 0;
    public static final SimpleBitmapProviderImpl INSTANCE = new SimpleBitmapProviderImpl();

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public void clearCache() {
    }

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public Bitmap obtainReuse(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public Bitmap obtainSame(ICacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public void recycle(ICacheKey key, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public void saveSame(ICacheKey key, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.bytedance.common.ultra.danmaku.cache.BitmapProvider
    public Bitmap obtainNew(int i, int i2, Bitmap.Config config) {
        IDanmakuALog errorALog;
        Intrinsics.checkNotNullParameter(config, "config");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 6 && (errorALog = danmakuLogInstanceHolder.getErrorALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("obtainNew, ");
            sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            sb.append(" w = ");
            sb.append(i);
            sb.append(", h = ");
            sb.append(i2);
            sb.append(", config = ");
            sb.append(config);
            IDanmakuALog.DefaultImpls.log$default(errorALog, "simple_bitmap_provider", StringBuilderCache.release(sb), null, 4, null);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
