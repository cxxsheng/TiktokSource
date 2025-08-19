package com.facebook.imagepipeline.cache;

import X.C1888460z8L;
import X.C1888470z8M;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.common.ResizeOptions;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes32.dex */
public final class BitmapCacheUtil extends C1888470z8M {
    public static boolean LIZJ = false;
    public static int LIZLLL = 10485760;
    public static int LJ = 4194304;

    public static int getOptAnimSingleLimit() {
        return LJ;
    }

    public static int getOptAnimTotalLimit() {
        return LIZLLL;
    }

    public static boolean isOptAnim() {
        return LIZJ;
    }

    public static void setOptAnim(boolean z) {
        LIZJ = z;
    }

    public static void setOptAnimSingleLimit(int i) {
        LJ = i;
    }

    public static void setOptAnimTotalLimit(int i) {
        LIZLLL = i;
    }

    public static ResizeOptions getOptReuseResizeOption(CacheKey cacheKey) {
        ResizeOptions resizeOptions;
        String uriString;
        String[] strArrSplit;
        try {
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getOptReuseResizeOption: 111 Throwable = ");
            sb.append(th);
            FLog.d("BitmapCacheUtil", StringBuilderCache.release(sb));
        }
        if (!C1888470z8M.LIZ || !(cacheKey instanceof C1888460z8L) || (resizeOptions = ((C1888460z8L) cacheKey).getResizeOptions()) == null) {
            return null;
        }
        try {
            uriString = cacheKey.toString().substring(0, cacheKey.toString().indexOf("resizeOption:"));
        } catch (Exception unused) {
            uriString = cacheKey.getUriString();
        }
        String str = C1888470z8M.LIZIZ.get(uriString);
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("x")) != null && strArrSplit.length == 2) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i >= resizeOptions.width && i2 >= resizeOptions.height) {
                return new ResizeOptions(i, i2);
            }
        }
        return null;
    }

    public static void insertReuseBitmapCacheMap(CacheKey cacheKey) {
        String uriString;
        if (C1888470z8M.LIZ && cacheKey != null && (cacheKey instanceof C1888460z8L) && !TextUtils.isEmpty(cacheKey.toString()) && cacheKey.toString().contains("resizeOption:")) {
            try {
                ConcurrentHashMap<String, String> concurrentHashMap = C1888470z8M.LIZIZ;
                if (concurrentHashMap.size() > 1000) {
                    concurrentHashMap.clear();
                }
                ResizeOptions resizeOptions = ((C1888460z8L) cacheKey).getResizeOptions();
                if (resizeOptions == null) {
                    return;
                }
                try {
                    uriString = cacheKey.toString().substring(0, cacheKey.toString().indexOf("resizeOption:"));
                } catch (Exception unused) {
                    uriString = cacheKey.getUriString();
                }
                C1888470z8M.LIZIZ.put(uriString, resizeOptions.toString());
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("newDiskCacheVisitCount: Throwable = ");
                sb.append(th);
                FLog.d("BitmapCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }
}
