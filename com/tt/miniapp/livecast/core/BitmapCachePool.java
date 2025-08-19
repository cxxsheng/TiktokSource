package com.tt.miniapp.livecast.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.Image;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BitmapCachePool {
    public static final BitmapCachePool INSTANCE = new BitmapCachePool();
    public static final HashMap<String, LinkedList<Bitmap>> bitmapRecyclePool = new HashMap<>();
    public static final Object mLock = new Object();

    public final void cleanBitmapCachePool() {
        synchronized (mLock) {
            Set<String> setKeySet = bitmapRecyclePool.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "bitmapRecyclePool.keys");
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                LinkedList<Bitmap> linkedList = bitmapRecyclePool.get(it.next());
                if (linkedList != null) {
                    Iterator<Bitmap> it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        Bitmap next = it2.next();
                        if (!next.isRecycled()) {
                            next.recycle();
                        }
                    }
                }
            }
            bitmapRecyclePool.clear();
        }
    }

    public final void recycleBitmap(Bitmap bitmap) {
        Bitmap bitmapPollLast;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            BdpLogger.d("BitmapCachePool", "recycleBitmap isRecycled");
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        Intrinsics.checkNotNullExpressionValue(config, "bitmap.config");
        String strCreateCacheKey = createCacheKey(width, height, config);
        synchronized (mLock) {
            HashMap<String, LinkedList<Bitmap>> map = bitmapRecyclePool;
            LinkedList<Bitmap> linkedList = map.get(strCreateCacheKey);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                map.put(strCreateCacheKey, linkedList);
            }
            if (linkedList.size() > 10) {
                bitmapPollLast = linkedList.pollLast();
                BdpLogger.d("BitmapCachePool", "recycleBitmap by bitmapPoll");
            } else {
                bitmapPollLast = null;
            }
            linkedList.offerFirst(bitmap);
        }
        Bitmap bitmap2 = bitmapPollLast;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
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

    private final Bitmap takeBitmap(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapPollLast;
        String strCreateCacheKey = createCacheKey(i, i2, config);
        synchronized (mLock) {
            LinkedList<Bitmap> linkedList = bitmapRecyclePool.get(strCreateCacheKey);
            if (linkedList != null) {
                bitmapPollLast = linkedList.pollLast();
            } else {
                bitmapPollLast = null;
            }
            if (bitmapPollLast != null) {
                if (!bitmapPollLast.isRecycled()) {
                    return bitmapPollLast;
                }
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …         config\n        )");
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
    }

    public final Bitmap decodeImage(Image image, Bitmap.Config defaultBitmapConfig, Bitmap.Config config) {
        boolean z;
        Image.Plane plane;
        ByteBuffer buffer;
        Bitmap bitmapConvertToPreferredFormat;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(defaultBitmapConfig, "defaultBitmapConfig");
        try {
            try {
                int width = image.getWidth();
                int height = image.getHeight();
                Image.Plane[] planes = image.getPlanes();
                Intrinsics.checkNotNullExpressionValue(planes, "planes");
                if (planes.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((!z) && (buffer = (plane = planes[0]).getBuffer()) != null) {
                    int pixelStride = plane.getPixelStride();
                    int rowStride = ((plane.getRowStride() - (pixelStride * width)) / pixelStride) + width;
                    if (config == null) {
                        bitmapConvertToPreferredFormat = takeBitmap(rowStride, height, defaultBitmapConfig);
                        bitmapConvertToPreferredFormat.copyPixelsFromBuffer(buffer);
                    } else {
                        bitmapConvertToPreferredFormat = convertToPreferredFormat(rowStride, height, defaultBitmapConfig, config, buffer);
                    }
                    try {
                        image.close();
                        return bitmapConvertToPreferredFormat;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.tt.m.liv7.co.bit2", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpLogger.e("BitmapCachePool", "close Image error:", th);
                        return bitmapConvertToPreferredFormat;
                    }
                }
                try {
                    image.close();
                    return null;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.tt.m.liv7.co.bit2", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("BitmapCachePool", "close Image error:", th2);
                    return null;
                }
            } catch (Throwable th3) {
                try {
                    image.close();
                    throw th3;
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.tt.m.liv7.co.bit2", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("BitmapCachePool", "close Image error:", th4);
                    throw th3;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.bit2", "decim", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BitmapCachePool", "decodeImage error:", e);
            try {
                image.close();
                return null;
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.tt.m.liv7.co.bit2", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("BitmapCachePool", "close Image error:", th5);
                return null;
            }
        }
    }

    private final Bitmap convertToPreferredFormat(int i, int i2, Bitmap.Config config, Bitmap.Config config2, ByteBuffer byteBuffer) {
        try {
            Bitmap bitmapTakeBitmap = takeBitmap(i, i2, config);
            bitmapTakeBitmap.copyPixelsFromBuffer(byteBuffer);
            Bitmap bitmapTakeBitmap2 = takeBitmap(i, i2, config2);
            Canvas canvas = new Canvas();
            canvas.setBitmap(bitmapTakeBitmap2);
            canvas.drawBitmap(bitmapTakeBitmap, 0.0f, 0.0f, new Paint());
            recycleBitmap(bitmapTakeBitmap);
            return bitmapTakeBitmap2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.bit2", "con1tpre19for", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BitmapCachePool", "convertToPreferredFormat fail:", e);
            return null;
        }
    }
}
