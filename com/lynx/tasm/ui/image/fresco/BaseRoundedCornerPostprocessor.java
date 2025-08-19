package com.lynx.tasm.ui.image.fresco;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.image.NinePatchHelper;
import com.lynx.tasm.image.ScalingUtils;

/* loaded from: classes30.dex */
public class BaseRoundedCornerPostprocessor extends BasePostprocessor {
    public Bitmap.Config mBitmapConfig;
    public float[] mBorderRadii;
    public SimpleCacheKey mCacheKey;
    public String[] mCapInsets;
    public float mCapInsetsScale;
    public int mHeight;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public ScalingUtils.ScaleType mScaleType;
    public int mWidth;

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public CacheKey getPostprocessorCacheKey() {
        return this.mCacheKey;
    }

    private void adjustPaddings() {
        int i = this.mPaddingLeft;
        int i2 = this.mPaddingRight;
        int i3 = i + i2;
        int i4 = this.mWidth;
        if (i3 > i4 && i4 > 0) {
            float f = i4 / (i + i2);
            this.mPaddingLeft = (int) (i * f);
            this.mPaddingRight = (int) (i2 * f);
        }
        int i5 = this.mPaddingTop;
        int i6 = this.mPaddingBottom;
        int i7 = i5 + i6;
        int i8 = this.mHeight;
        if (i7 > i8 && i8 > 0) {
            float f2 = i8 / (i5 + i6);
            this.mPaddingTop = (int) (i5 * f2);
            this.mPaddingBottom = (int) (i6 * f2);
        }
    }

    private float ceil(float f) {
        return (float) Math.ceil(f);
    }

    private void initCapInsets(String str) {
        this.mCapInsets = getCapInsetsArr(str);
    }

    private void initCapInsetsScale(String str) {
        this.mCapInsetsScale = getCapInsetsScale(str);
    }

    public static ScalingUtils.ScaleType getScaleType(ScalingUtils.ScaleType scaleType) {
        ScalingUtils.ScaleType scaleType2 = ScalingUtils.ScaleType.FIT_XY;
        if (scaleType != ScalingUtils.ScaleType.FIT_XY) {
            if (scaleType == ScalingUtils.ScaleType.FIT_CENTER) {
                return ScalingUtils.ScaleType.FIT_CENTER;
            }
            if (scaleType == ScalingUtils.ScaleType.CENTER_CROP) {
                return ScalingUtils.ScaleType.CENTER_CROP;
            }
            if (scaleType != ScalingUtils.ScaleType.CENTER) {
                return scaleType2;
            }
            return ScalingUtils.ScaleType.CENTER;
        }
        return scaleType2;
    }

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
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor.getCapInsetsArr(java.lang.String):java.lang.String[]");
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal;
        Bitmap.Config config = this.mBitmapConfig;
        if (config == null) {
            config = bitmap.getConfig();
        }
        try {
            int i = this.mWidth;
            int i2 = this.mHeight;
            if (config == null) {
                config = BasePostprocessor.FALLBACK_BITMAP_CONFIGURATION;
            }
            closeableReferenceCreateBitmapInternal = platformBitmapFactory.createBitmapInternal(i, i2, config);
            try {
                if (this.mCapInsets == null) {
                    LLog.i("Lynx Image Processor", "process image from Fresco without cap-insets");
                    transform(closeableReferenceCreateBitmapInternal.get(), bitmap);
                } else {
                    LLog.i("Lynx Image Processor", "process image from Fresco with cap-insets");
                    transformWithCapInsets(closeableReferenceCreateBitmapInternal.get(), bitmap);
                }
                CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                return closeableReferenceCloneOrNull;
            } catch (Throwable th) {
                th = th;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("process image error ");
                    sb.append(th.getMessage());
                    LLog.e("BaseRoundedCornerPostprocessor", StringBuilderCache.release(sb));
                    return null;
                } finally {
                    if (closeableReferenceCreateBitmapInternal != null) {
                        CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            closeableReferenceCreateBitmapInternal = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void transform(android.graphics.Bitmap r25, android.graphics.Bitmap r26) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor.transform(android.graphics.Bitmap, android.graphics.Bitmap):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x013d, code lost:
    
        r14 = r14 * r17;
        r13 = r13 + ((r10 - r14) / 2.0f);
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x026a, code lost:
    
        if (r18 > r17) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x026c, code lost:
    
        r12 = r12 * r18;
        r11 = r11 + ((r9 - r12) / 2.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x013b, code lost:
    
        if (r18 > r17) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void transformWithCapInsets(android.graphics.Bitmap r36, android.graphics.Bitmap r37) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.fresco.BaseRoundedCornerPostprocessor.transformWithCapInsets(android.graphics.Bitmap, android.graphics.Bitmap):void");
    }

    private Canvas getInitCanvas(Bitmap bitmap, int i, int i2) {
        Canvas canvas = new Canvas(bitmap);
        canvas.clipRect(this.mPaddingLeft, this.mPaddingTop, i - this.mPaddingRight, i2 - this.mPaddingBottom);
        canvas.drawARGB(0, 0, 0, 0);
        return canvas;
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

    public void updateCacheKey(String str, float[] fArr, ScalingUtils.ScaleType scaleType, boolean z) {
        StringBuilder sb = new StringBuilder("");
        if (!z) {
            sb.append(str);
        }
        sb.append(scaleType);
        if (fArr != null) {
            for (float f : fArr) {
                sb.append(f);
            }
        }
        sb.append(this.mPaddingBottom);
        sb.append(this.mPaddingTop);
        sb.append(this.mPaddingLeft);
        sb.append(this.mPaddingRight);
        sb.append(this.mScaleType);
        String[] strArr = this.mCapInsets;
        if (strArr != null) {
            sb.append(strArr);
            sb.append(this.mCapInsetsScale);
        }
        sb.append(this.mBitmapConfig);
        this.mCacheKey = new SimpleCacheKey(sb.toString());
    }

    public static Matrix getMatrix(int i, int i2, int i3, int i4, ScalingUtils.ScaleType scaleType) {
        return NinePatchHelper.getMatrix(i, i2, i3, i4, getScaleType(scaleType));
    }

    public static boolean customDraw(int i, int i2, int i3, int i4, ScalingUtils.ScaleType scaleType, String str, String str2, Canvas canvas, Bitmap bitmap) {
        return NinePatchHelper.drawNinePatch(i, i2, i3, i4, getScaleType(scaleType), str, str2, canvas, bitmap);
    }

    public BaseRoundedCornerPostprocessor(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, String str2, String str3, Bitmap.Config config) {
        this(str, i, i2, i3, i4, i5, i6, fArr, scaleType, str2, str3, config, false);
    }

    public BaseRoundedCornerPostprocessor(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, ScalingUtils.ScaleType scaleType, String str2, String str3, Bitmap.Config config, boolean z) {
        this.mScaleType = scaleType;
        this.mWidth = i;
        this.mHeight = i2;
        this.mPaddingLeft = i3;
        this.mPaddingTop = i4;
        this.mPaddingRight = i5;
        this.mPaddingBottom = i6;
        this.mBorderRadii = fArr;
        initCapInsets(str2);
        initCapInsetsScale(str3);
        this.mBitmapConfig = config;
        updateCacheKey(str, fArr, scaleType, z);
        adjustPaddings();
    }
}
