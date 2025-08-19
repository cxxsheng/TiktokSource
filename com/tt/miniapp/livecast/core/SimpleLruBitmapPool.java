package com.tt.miniapp.livecast.core;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SimpleLruBitmapPool {
    public long currentSize;
    public final LinkedHashMap<String, LinkedList<Bitmap>> map = new LinkedHashMap<>(0, 0.75f, true);
    public final long maxSize;

    public final synchronized void clearMemory() {
        trimToSize(0L);
    }

    private final long getBitmapSize(Bitmap bitmap) {
        return bitmap.getByteCount();
    }

    public SimpleLruBitmapPool(long j) {
        this.maxSize = j;
    }

    private final Bitmap getFormCache(String str) {
        LinkedList<Bitmap> linkedList = this.map.get(str);
        if (linkedList == null) {
            return null;
        }
        Bitmap bitmapPollLast = linkedList.pollLast();
        if (bitmapPollLast != null) {
            this.currentSize -= getBitmapSize(bitmapPollLast);
        }
        return bitmapPollLast;
    }

    private final boolean isReusable(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled() || !bitmap.isMutable()) {
            return false;
        }
        return true;
    }

    private final String createCacheKey(Bitmap bitmap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmap:");
        sb.append(bitmap.getWidth());
        sb.append('-');
        sb.append(bitmap.getHeight());
        sb.append('-');
        sb.append(bitmap.getConfig());
        return StringBuilderCache.release(sb);
    }

    private final void safeRecycle(Bitmap bitmap) {
        try {
            bitmap.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.sim66", "safrec14", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SimpleLruBitmapPool", "recycle bitmap with exception", e);
        }
    }

    public final synchronized void put(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!isReusable(bitmap)) {
            BdpLogger.i("SimpleLruBitmapPool", "bitmap is not reusable");
            safeRecycle(bitmap);
        } else {
            putInCache(createCacheKey(bitmap), bitmap);
            this.currentSize += getBitmapSize(bitmap);
            trimToSize(this.maxSize);
        }
    }

    private final void trimToSize(long j) {
        while (this.currentSize > j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trimToSize maxSize:");
            long j2 = 1024;
            sb.append((j / j2) / j2);
            BdpLogger.i("SimpleLruBitmapPool", StringBuilderCache.release(sb));
            if (this.map.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, LinkedList<Bitmap>>> it = this.map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Bitmap bitmapPollFirst = it.next().getValue().pollFirst();
                if (bitmapPollFirst == null) {
                    it.remove();
                } else {
                    this.currentSize -= getBitmapSize(bitmapPollFirst);
                    safeRecycle(bitmapPollFirst);
                    break;
                }
            }
        }
    }

    private final void putInCache(String str, Bitmap bitmap) {
        LinkedList<Bitmap> linkedList = this.map.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.map.put(str, linkedList);
        }
        linkedList.offerLast(bitmap);
    }

    private final Bitmap createBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …         config\n        )");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    private final String createCacheKey(int i, int i2, Bitmap.Config config) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bitmap:");
        sb.append(i);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(config);
        return StringBuilderCache.release(sb);
    }

    public final synchronized Bitmap get(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strCreateCacheKey = createCacheKey(i, i2, config);
        Bitmap formCache = getFormCache(strCreateCacheKey);
        if (formCache != null) {
            return formCache;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create bitmap cacheKey:");
        sb.append(strCreateCacheKey);
        BdpLogger.i("SimpleLruBitmapPool", StringBuilderCache.release(sb));
        return createBitmap(i, i2, config);
    }
}
