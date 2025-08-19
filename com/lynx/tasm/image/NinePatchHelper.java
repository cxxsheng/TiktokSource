package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.ScalingUtils;
import com.lynx.tasm.utils.PixelUtils;

/* loaded from: classes30.dex */
public class NinePatchHelper {
    public static float getCapInsetsScale(String str) {
        float f = 1.0f;
        if (str != null && !str.equalsIgnoreCase("")) {
            try {
                f = Float.parseFloat(str);
                return f;
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initCapInsetsScale error ");
                sb.append(th.getMessage());
                LLog.w("BaseRoundedCornerPostprocessor", StringBuilderCache.release(sb));
            }
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] getCapInsetsArr(java.lang.String r10) {
        /*
            r9 = 0
            if (r10 == 0) goto L7e
            java.lang.String r0 = ""
            boolean r0 = r10.equalsIgnoreCase(r0)
            if (r0 != 0) goto L7e
            java.lang.String r0 = " "
            java.lang.String[] r7 = r10.split(r0)
            int r0 = r7.length
            r6 = 4
            if (r0 > r6) goto L7e
            r5 = 1
            r4 = 0
            r8 = 1
            r3 = 0
        L19:
            int r0 = r7.length
            int r0 = java.lang.Math.min(r0, r6)
            if (r3 >= r0) goto L7b
            r0 = r7[r3]
            java.lang.String r2 = "px"
            boolean r0 = r0.endsWith(r2)
            java.lang.String r1 = "%"
            if (r0 != 0) goto L38
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r1)
            if (r0 != 0) goto L38
        L34:
            r8 = 0
        L35:
            int r3 = r3 + 1
            goto L19
        L38:
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r2)
            java.lang.String r2 = "[+]?[0-9]*\\.?[0-9]+"
            if (r0 == 0) goto L5b
            r0 = r7[r3]
            int r0 = r0.length()
            r8 = 2
            if (r0 <= r8) goto L34
            r1 = r7[r3]
            int r0 = r1.length()
            int r0 = r0 - r8
            java.lang.String r0 = r1.substring(r4, r0)
            boolean r8 = r0.matches(r2)
            goto L35
        L5b:
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r1)
            if (r0 == 0) goto L35
            r0 = r7[r3]
            int r0 = r0.length()
            if (r0 <= r5) goto L34
            r1 = r7[r3]
            int r0 = r1.length()
            int r0 = r0 - r5
            java.lang.String r0 = r1.substring(r4, r0)
            boolean r8 = r0.matches(r2)
            goto L35
        L7b:
            if (r8 == 0) goto L7e
            return r7
        L7e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.NinePatchHelper.getCapInsetsArr(java.lang.String):java.lang.String[]");
    }

    public static float[] getFloatCapInsetsArr(String[] strArr, int i, int i2) {
        if (strArr != null && strArr.length <= 4) {
            float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if (strArr[i3].endsWith("px")) {
                    String str = strArr[i3];
                    fArr[i3] = Float.parseFloat(str.substring(0, str.length() - 2));
                } else if (strArr[i3].endsWith("%")) {
                    if (i3 != 0 && i3 != 2) {
                        String str2 = strArr[i3];
                        fArr[i3] = Float.parseFloat(str2.substring(0, str2.length() - 2)) * i;
                    } else {
                        String str3 = strArr[i3];
                        fArr[i3] = Float.parseFloat(str3.substring(0, str3.length() - 2)) * i2;
                    }
                }
            }
            return fArr;
        }
        return null;
    }

    public static Matrix getMatrix(int i, int i2, int i3, int i4, ScalingUtils.ScaleType scaleType) {
        TraceEvent.beginSection("image.NinePatchHelper.getMatrix");
        Matrix matrix = new Matrix();
        float f = i;
        float f2 = i3;
        float f3 = (f * 1.0f) / f2;
        float f4 = i2;
        float f5 = i4;
        float f6 = (f4 * 1.0f) / f5;
        if (scaleType == ScalingUtils.ScaleType.FIT_XY) {
            matrix.preScale(f3, f6);
        } else if (scaleType == ScalingUtils.ScaleType.FIT_CENTER) {
            if (f3 > f6) {
                matrix.setScale(f6, f6);
                matrix.postTranslate((f - (f2 * f6)) / 2.0f, 0.0f);
            } else {
                matrix.setScale(f3, f3);
                matrix.postTranslate(0.0f, (f4 - (f5 * f3)) / 2.0f);
            }
        } else if (scaleType == ScalingUtils.ScaleType.CENTER_CROP) {
            if (f3 > f6) {
                matrix.setScale(f3, f3);
                matrix.postTranslate(0.0f, (f4 - (f5 * f3)) / 2.0f);
            } else {
                matrix.setScale(f6, f6);
                matrix.postTranslate((f - (f2 * f6)) / 2.0f, 0.0f);
            }
        } else {
            float fDipToPx = PixelUtils.dipToPx(1.0f);
            float fRound = Math.round((f - (f2 * fDipToPx)) * 0.5f);
            float fRound2 = Math.round((f4 - (f5 * fDipToPx)) * 0.5f);
            matrix.setScale(fDipToPx, fDipToPx);
            matrix.postTranslate(fRound, fRound2);
        }
        TraceEvent.endSection("image.NinePatchHelper.getMatrix");
        return matrix;
    }

    public static boolean drawNinePatch(int i, int i2, int i3, int i4, ScalingUtils.ScaleType scaleType, String str, String str2, Canvas canvas, Bitmap bitmap) {
        TraceEvent.beginSection("image.NinePatchHelper.drawNinePatch");
        boolean z = false;
        try {
            float[] floatCapInsetsArr = getFloatCapInsetsArr(getCapInsetsArr(str), i3, i4);
            float capInsetsScale = getCapInsetsScale(str2);
            if (floatCapInsetsArr == null || floatCapInsetsArr.length != 4 || (floatCapInsetsArr[0] == 0.0f && floatCapInsetsArr[1] == 0.0f && floatCapInsetsArr[2] == 0.0f && floatCapInsetsArr[3] == 0.0f)) {
                canvas.drawBitmap(bitmap, getMatrix(i, i2, i3, i4, scaleType), null);
            } else {
                drawWithCapInsets(i, i2, i3, i4, scaleType, floatCapInsetsArr, capInsetsScale, canvas, bitmap);
            }
            z = true;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("process customDraw warn ");
            sb.append(th.getMessage());
            LLog.w("BaseRoundedCornerPostprocessor", StringBuilderCache.release(sb));
        }
        TraceEvent.endSection("image.NinePatchHelper.drawNinePatch");
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void drawWithCapInsets(int r30, int r31, int r32, int r33, com.lynx.tasm.image.ScalingUtils.ScaleType r34, float[] r35, float r36, android.graphics.Canvas r37, android.graphics.Bitmap r38) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.NinePatchHelper.drawWithCapInsets(int, int, int, int, com.lynx.tasm.image.ScalingUtils$ScaleType, float[], float, android.graphics.Canvas, android.graphics.Bitmap):void");
    }
}
