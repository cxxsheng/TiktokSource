package com.bytedance.android.livesdk.livecommerce.utils;

import android.content.Context;
import android.graphics.Point;

/* loaded from: classes7.dex */
public final class ECDisplayUtils {
    public static ScreenType LIZ = ScreenType.UNKNOWN;
    public static volatile Point[] LIZIZ = new Point[2];

    public enum ScreenType {
        FULL_SCREEN,
        NORMAL_SCREEN,
        UNKNOWN
    }

    public static int LIZIZ(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().heightPixels;
        }
        return 0;
    }

    public static boolean LIZJ(Context context) {
        if (context == null || context.getResources().getConfiguration().orientation != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ[r5] != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r0 = (android.view.WindowManager) r7.getSystemService("window");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ == com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
    
        r0 = r0.getDefaultDisplay();
        r1 = new android.graphics.Point();
        r0.getRealSize(r1);
        com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ[r5] = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ[r5].y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ == com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r7 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r7).getConfiguration().orientation == 1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r5 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r7) {
        /*
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r6 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.UNKNOWN
            java.lang.String r4 = "window"
            r5 = 0
            r3 = 1
            if (r0 == r6) goto L32
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r1 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L8d
        L10:
            if (r7 == 0) goto L88
            android.content.res.Resources r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginResources(r7)
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            if (r0 == r3) goto L1f
            r5 = 1
        L1f:
            android.graphics.Point[] r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ
            r0 = r0[r5]
            if (r0 != 0) goto L81
            java.lang.Object r0 = r7.getSystemService(r4)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L71
            int r0 = LIZIZ(r7)
            return r0
        L32:
            if (r7 == 0) goto L5c
            java.lang.Object r0 = r7.getSystemService(r4)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 == 0) goto L5c
            android.view.Display r1 = r0.getDefaultDisplay()
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            r1.getRealSize(r0)
            int r2 = r0.x
            int r1 = r0.y
            if (r2 >= r1) goto L6e
            float r0 = (float) r2
            float r1 = (float) r1
        L50:
            float r1 = r1 / r0
            r0 = 1073490166(0x3ffc28f6, float:1.97)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L6b
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.FULL_SCREEN
        L5a:
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ = r0
        L5c:
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ
            if (r0 != r6) goto L64
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.NORMAL_SCREEN
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ = r0
        L64:
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r1 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L8d
            goto L10
        L6b:
            com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils$ScreenType r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.ScreenType.NORMAL_SCREEN
            goto L5a
        L6e:
            float r0 = (float) r1
            float r1 = (float) r2
            goto L50
        L71:
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            r0.getRealSize(r1)
            android.graphics.Point[] r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ
            r0[r5] = r1
        L81:
            android.graphics.Point[] r0 = com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZIZ
            r0 = r0[r5]
            int r0 = r0.y
            return r0
        L88:
            int r0 = LIZIZ(r7)
            return r0
        L8d:
            int r0 = LIZIZ(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils.LIZ(android.content.Context):int");
    }
}
