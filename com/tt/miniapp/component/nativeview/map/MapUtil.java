package com.tt.miniapp.component.nativeview.map;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.util.CoordinateTransformUtil;

/* loaded from: classes4.dex */
public class MapUtil {
    public static final LruCache<String, byte[]> iconCache = new LruCache<>(8);

    public static boolean isValidLat(double d) {
        return CoordinateTransformUtil.isValidLatLng(d, 0.0d);
    }

    public static boolean isValidLng(double d) {
        return CoordinateTransformUtil.isValidLatLng(0.0d, d);
    }

    public static Bitmap.Config getConfig(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            return Bitmap.Config.ARGB_8888;
        }
        return config;
    }

    public static boolean isValidLatLng(double d, double d2) {
        return CoordinateTransformUtil.isValidLatLng(d, d2);
    }

    public static Bitmap resizeBitmapByConfig(Bitmap bitmap, int i, int i2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            return bitmap;
        }
        if (i < 0) {
            i = width;
        }
        if (i2 < 0) {
            i2 = height;
        }
        Matrix matrix = new Matrix();
        matrix.postScale((i * 1.0f) / width, (i2 * 1.0f) / height);
        try {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.MapUtil", "resizeBitmapByConfig", "java/lang/Exception", ProfileManager.VERSION);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmap;
        }
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.equals(bitmap)) {
            bitmap.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Bitmap resizeBitmapByScale(Bitmap bitmap, float f, boolean z) {
        int iRound = Math.round(bitmap.getWidth() * f);
        int iRound2 = Math.round(bitmap.getHeight() * f);
        if (iRound == bitmap.getWidth() && iRound2 == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRound, iRound2, getConfig(bitmap));
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.scale(f, f);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(6));
        if (z) {
            bitmap.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[PHI: r0
      0x002c: PHI (r0v22 android.graphics.Bitmap) = (r0v10 android.graphics.Bitmap), (r0v15 android.graphics.Bitmap), (r0v28 android.graphics.Bitmap) binds: [B:35:0x009d, B:30:0x007b, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap parseMiniAppImagePath(com.bytedance.bdp.appbase.context.BdpAppContext r10, java.lang.String r11, android.graphics.Bitmap r12, int r13, int r14) {
        /*
            boolean r0 = android.webkit.URLUtil.isNetworkUrl(r11)
            r3 = 1
            r4 = 0
            r2 = 0
            if (r0 == 0) goto L65
            android.util.LruCache<java.lang.String, byte[]> r0 = com.tt.miniapp.component.nativeview.map.MapUtil.iconCache
            java.lang.Object r8 = r0.get(r11)
            byte[] r8 = (byte[]) r8
            java.lang.String r9 = "tma_MapUtil"
            if (r8 == 0) goto L46
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            if (r0 == 0) goto L22
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "map icon hit cache"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r9, r1)
        L22:
            if (r8 == 0) goto L2d
            int r0 = r8.length
            if (r0 <= 0) goto L2d
            int r0 = r8.length
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(r8, r4, r0)
        L2c:
            r2 = r0
        L2d:
            if (r13 > 0) goto La0
            if (r14 > 0) goto La0
            android.app.Application r0 = r10.getApplicationContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.scaledDensity
            if (r2 == 0) goto L45
            android.graphics.Bitmap r12 = resizeBitmapByScale(r2, r0, r3)
        L45:
            return r12
        L46:
            byte[] r8 = com.bytedance.bdp.bdpbase.util.ImageUtil.readImage(r11)     // Catch: java.lang.Exception -> L50
            r0.put(r11, r8)     // Catch: java.lang.Exception -> L4e
            goto L22
        L4e:
            r7 = move-exception
            goto L52
        L50:
            r7 = move-exception
            r8 = r2
        L52:
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "1"
            java.lang.String r1 = "c.tt.m.com3.na.map.MapUtil"
            java.lang.String r0 = "parseMiniAppImagePath"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r6, r5)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r4] = r7
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r9, r0)
            goto L22
        L65:
            boolean r0 = com.tt.miniapp.base.path.PathUtil.isLocalTTFileSchemePath(r11)
            if (r0 == 0) goto L7e
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.path.PathService> r0 = com.bytedance.bdp.appbase.service.protocol.path.PathService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r10.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.path.PathService r0 = (com.bytedance.bdp.appbase.service.protocol.path.PathService) r0
            java.lang.String r0 = r0.toRealPath(r11)
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0)
            if (r0 == 0) goto L2d
            goto L2c
        L7e:
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r10.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            byte[] r0 = r0.syncLoadPkgFileDao(r11)
            if (r0 == 0) goto L2d
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r10.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            byte[] r1 = r0.syncLoadPkgFileDao(r11)
            int r0 = r1.length
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(r1, r4, r0)
            if (r0 == 0) goto L2d
            goto L2c
        La0:
            if (r2 == 0) goto La7
            android.graphics.Bitmap r0 = resizeBitmapByConfig(r2, r13, r14)
            return r0
        La7:
            android.graphics.Bitmap r0 = resizeBitmapByConfig(r12, r13, r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.map.MapUtil.parseMiniAppImagePath(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String, android.graphics.Bitmap, int, int):android.graphics.Bitmap");
    }
}
