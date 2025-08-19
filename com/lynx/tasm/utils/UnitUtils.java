package com.lynx.tasm.utils;

import android.util.DisplayMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.utils.Value;

/* loaded from: classes32.dex */
public class UnitUtils {
    public static boolean isPercentage(String str) {
        return str.endsWith("%");
    }

    public static float toPx(String str) {
        return toPx(str, 0.0f);
    }

    public static Value parserValue(String str, LynxBaseUI lynxBaseUI) {
        if (android.text.TextUtils.isEmpty(str) || lynxBaseUI == null) {
            return null;
        }
        float pxWithDisplayMetrics = toPxWithDisplayMetrics(str, lynxBaseUI.getLynxContext().getUIBody().getFontSize(), lynxBaseUI.getFontSize(), r1.getWidth(), r1.getHeight(), 1.0E21f, lynxBaseUI.getLynxContext().getScreenMetrics());
        if (MeasureUtils.isUndefined(pxWithDisplayMetrics)) {
            return null;
        }
        if (str.endsWith("%")) {
            return new Value(pxWithDisplayMetrics, Value.Unit.PERCENTAGE);
        }
        return new Value(pxWithDisplayMetrics, Value.Unit.PX);
    }

    public static float toPx(String str, float f) {
        return toPx(str, 0.0f, 0.0f, 0.0f, 0.0f, f);
    }

    public static <T extends Comparable<T>> T clamp(T t2, T t3, T t4) {
        if (t2.compareTo(t3) < 0) {
            return t3;
        }
        if (t2.compareTo(t4) > 0) {
            return t4;
        }
        return t2;
    }

    public static float toPx(String str, float f, float f2) {
        return toPxWithDisplayMetrics(str, f, f2, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    public static float toPxWithDisplayMetrics(String str, float f, float f2, DisplayMetrics displayMetrics) {
        int length;
        if (!android.text.TextUtils.isEmpty(str) && (length = str.length()) > 1) {
            try {
                if (str.endsWith("%")) {
                    return (Float.parseFloat(str.substring(0, length - 1)) * f) / 100.0f;
                }
            } catch (Throwable unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Number parse error from value = ");
                sb.append(str);
                sb.append(" to px!");
                LLog.w("lynx", StringBuilderCache.release(sb));
                return f2;
            }
        }
        return toPxWithDisplayMetrics(str, 0.0f, 0.0f, 0.0f, 0.0f, f2, displayMetrics);
    }

    public static float toPx(String str, float f, float f2, float f3, float f4) {
        return toPxWithDisplayMetrics(str, f, f2, f3, f4, 0.0f, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    public static float toPxWithDisplayMetrics(String str, float f, float f2, float f3, float f4, DisplayMetrics displayMetrics) {
        return toPxWithDisplayMetrics(str, f, f2, f3, f4, 0.0f, displayMetrics);
    }

    public static float toPx(String str, float f, float f2, float f3, float f4, float f5) {
        return toPxWithDisplayMetrics(str, f, f2, f3, f4, f5, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    public static float toPx(String str, float f, float f2, float f3, float f4, float f5, float f6) {
        return toPxWithDisplayMetrics(str, f, f2, f3, f4, f5, f6, DisplayMetricsHolder.getScreenDisplayMetrics());
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c2, code lost:
    
        if (r1 <= 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:6:0x000e, B:8:0x0016, B:10:0x0029, B:12:0x0031, B:16:0x003e, B:18:0x0046, B:22:0x0059, B:24:0x0061, B:27:0x006e, B:29:0x0076, B:32:0x0084, B:34:0x008c, B:36:0x0098, B:38:0x00a0, B:40:0x00ad, B:42:0x00b5, B:45:0x00c4), top: B:49:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float toPxWithDisplayMetrics(java.lang.String r7, float r8, float r9, float r10, float r11, float r12, android.util.DisplayMetrics r13) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r2 = 0
            if (r0 != 0) goto Le3
            int r1 = r7.length()
            r5 = 3
            if (r1 <= r5) goto L3b
            java.lang.String r0 = "rpx"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L29
            int r1 = r1 - r5
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r12 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            int r0 = r13.widthPixels     // Catch: java.lang.Throwable -> Lc9
            float r1 = (float) r0     // Catch: java.lang.Throwable -> Lc9
            float r1 = r1 * r12
            r0 = 1144750080(0x443b8000, float:750.0)
            float r12 = r1 / r0
            return r12
        L29:
            java.lang.String r0 = "ppx"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L3b
            int r1 = r1 - r5
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r12 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            return r12
        L3b:
            r3 = 2
            if (r1 <= r3) goto L54
            java.lang.String r0 = "px"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L54
            int r1 = r1 - r3
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r12 = com.lynx.tasm.utils.PixelUtils.dipToPx(r0)     // Catch: java.lang.Throwable -> Lc9
            return r12
        L54:
            r6 = 1
            r4 = 1120403456(0x42c80000, float:100.0)
            if (r1 <= r6) goto Lc2
            java.lang.String r0 = "%"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L6c
            int r1 = r1 - r6
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r12 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r12 = r12 / r4
            return r12
        L6c:
            if (r1 <= r5) goto L82
            java.lang.String r0 = "rem"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L84
            int r1 = r1 - r5
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r12 = r8 * r0
            return r12
        L82:
            if (r1 <= r3) goto Lc2
        L84:
            java.lang.String r0 = "em"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto L98
            int r1 = r1 - r3
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r12 = r9 * r0
            return r12
        L98:
            java.lang.String r0 = "vw"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto Lad
            int r1 = r1 - r3
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r10 = r10 * r0
            float r12 = r10 / r4
            return r12
        Lad:
            java.lang.String r0 = "vh"
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto Lc4
            int r1 = r1 - r3
            java.lang.String r0 = r7.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc9
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> Lc9
            float r11 = r11 * r0
            float r12 = r11 / r4
            return r12
        Lc2:
            if (r1 <= 0) goto Le3
        Lc4:
            float r12 = java.lang.Float.parseFloat(r7)     // Catch: java.lang.Throwable -> Lc9
            return r12
        Lc9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Number parse error from value = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " to px!"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "lynx"
            com.lynx.tasm.base.LLog.w(r0, r1)
        Le3:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.utils.UnitUtils.toPxWithDisplayMetrics(java.lang.String, float, float, float, float, float, android.util.DisplayMetrics):float");
    }

    public static float toPxWithDisplayMetrics(String str, float f, float f2, float f3, float f4, float f5, float f6, DisplayMetrics displayMetrics) {
        int length;
        if (!android.text.TextUtils.isEmpty(str) && (length = str.length()) > 1) {
            try {
                if (str.endsWith("%")) {
                    return (Float.parseFloat(str.substring(0, length - 1)) * f5) / 100.0f;
                }
            } catch (Throwable unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Number parse error from value = ");
                sb.append(str);
                sb.append(" to px!");
                LLog.w("lynx", StringBuilderCache.release(sb));
                return f6;
            }
        }
        return toPxWithDisplayMetrics(str, f, f2, f3, f4, f6, displayMetrics);
    }
}
