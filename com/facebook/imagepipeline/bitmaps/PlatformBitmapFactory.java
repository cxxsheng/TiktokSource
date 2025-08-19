package com.facebook.imagepipeline.bitmaps;

import X.C1792710wdu;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.core.view.ViewCompat;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;

/* loaded from: classes30.dex */
public abstract class PlatformBitmapFactory {
    public abstract CloseableReference<Bitmap> createBitmapInternal(int i, int i2, Bitmap.Config config);

    public CloseableReference<Bitmap> createBitmap(Bitmap bitmap) {
        return createBitmap(bitmap, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return createBitmap(bitmap, i, i2, i3, i4, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.common.references.CloseableReference<android.graphics.Bitmap> createBitmap(android.graphics.Bitmap r17, int r18, int r19, int r20, int r21, android.graphics.Matrix r22, boolean r23, java.lang.Object r24) {
        /*
            r16 = this;
            java.lang.String r0 = "Source bitmap cannot be null"
            r5 = r17
            com.facebook.common.internal.Preconditions.checkNotNull(r5, r0)
            r2 = r19
            r3 = r18
            checkXYSign(r3, r2)
            r12 = r21
            r11 = r20
            checkWidthHeight(r11, r12)
            checkFinalImageBounds(r5, r3, r2, r11, r12)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r3 + r11
            int r0 = r2 + r12
            r4.<init>(r3, r2, r1, r0)
            android.graphics.RectF r3 = new android.graphics.RectF
            float r2 = (float) r11
            float r1 = (float) r12
            r0 = 0
            r3.<init>(r0, r0, r2, r1)
            android.graphics.Bitmap$Config r13 = getSuitableBitmapConfig(r5)
            r2 = 0
            r15 = r24
            r6 = r22
            r10 = r16
            if (r6 == 0) goto La2
            boolean r0 = r6.isIdentity()
            if (r0 != 0) goto La2
            boolean r0 = r6.rectStaysRect()
            r7 = 1
            r9 = r0 ^ 1
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>()
            r6.mapRect(r8, r3)
            float r0 = r8.width()
            int r11 = java.lang.Math.round(r0)
            float r0 = r8.height()
            int r12 = java.lang.Math.round(r0)
            if (r9 == 0) goto L9a
            android.graphics.Bitmap$Config r13 = android.graphics.Bitmap.Config.ARGB_8888
        L5f:
            r14 = 1
        L60:
            com.facebook.common.references.CloseableReference r11 = r10.createBitmap(r11, r12, r13, r14, r15)
            java.lang.Object r0 = r11.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            setPropertyFromSourceBitmap(r5, r0)
            android.graphics.Canvas r10 = new android.graphics.Canvas
            java.lang.Object r0 = r11.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r10.<init>(r0)
            float r0 = r8.left
            float r1 = -r0
            float r0 = r8.top
            float r0 = -r0
            r10.translate(r1, r0)
            r10.concat(r6)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1 = r23
            r0.setFilterBitmap(r1)
            if (r9 == 0) goto L93
            r0.setAntiAlias(r7)
        L93:
            r10.drawBitmap(r5, r4, r3, r0)
            r10.setBitmap(r2)
            return r11
        L9a:
            boolean r0 = r5.hasAlpha()
            if (r0 != 0) goto L5f
            r14 = 0
            goto L60
        La2:
            boolean r14 = r5.hasAlpha()
            com.facebook.common.references.CloseableReference r11 = r10.createBitmap(r11, r12, r13, r14, r15)
            java.lang.Object r0 = r11.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            setPropertyFromSourceBitmap(r5, r0)
            android.graphics.Canvas r10 = new android.graphics.Canvas
            java.lang.Object r0 = r11.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r10.<init>(r0)
            r0 = r2
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory.createBitmap(android.graphics.Bitmap, int, int, int, int, android.graphics.Matrix, boolean, java.lang.Object):com.facebook.common.references.CloseableReference");
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int i, int i2, Bitmap.Config config) {
        return createBitmap(displayMetrics, i, i2, config, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int i, int i2, Bitmap.Config config, Object obj) {
        return createBitmap(displayMetrics, i, i2, config, true, obj);
    }

    private CloseableReference<Bitmap> createBitmap(int i, int i2, Bitmap.Config config, boolean z) {
        return createBitmap(i, i2, config, z, (Object) null);
    }

    private CloseableReference<Bitmap> createBitmap(int i, int i2, Bitmap.Config config, boolean z, Object obj) {
        return createBitmap((DisplayMetrics) null, i, i2, config, z, obj);
    }

    private CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int i, int i2, Bitmap.Config config, boolean z) {
        return createBitmap(displayMetrics, i, i2, config, z, (Object) null);
    }

    private CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int i, int i2, Bitmap.Config config, boolean z, Object obj) {
        checkWidthHeight(i, i2);
        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal = createBitmapInternal(i, i2, config);
        Bitmap bitmap = closeableReferenceCreateBitmapInternal.get();
        if (displayMetrics != null) {
            bitmap.setDensity(displayMetrics.densityDpi);
        }
        bitmap.setHasAlpha(z);
        if (config == Bitmap.Config.ARGB_8888 && !z) {
            bitmap.eraseColor(ViewCompat.MEASURED_STATE_MASK);
        }
        return closeableReferenceCreateBitmapInternal;
    }

    public CloseableReference<Bitmap> createBitmap(int[] iArr, int i, int i2, Bitmap.Config config) {
        return createBitmap(iArr, i, i2, config, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(int[] iArr, int i, int i2, Bitmap.Config config, Object obj) {
        CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal = createBitmapInternal(i, i2, config);
        closeableReferenceCreateBitmapInternal.get().setPixels(iArr, 0, i, 0, 0, i, i2);
        return closeableReferenceCreateBitmapInternal;
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int[] iArr, int i, int i2, Bitmap.Config config) {
        return createBitmap(displayMetrics, iArr, i, i2, config, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int[] iArr, int i, int i2, int i3, int i4, Bitmap.Config config, Object obj) {
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = createBitmap(displayMetrics, i3, i4, config, obj);
        closeableReferenceCreateBitmap.get().setPixels(iArr, i, i2, 0, 0, i3, i4);
        return closeableReferenceCreateBitmap;
    }

    public static Bitmap.Config getSuitableBitmapConfig(Bitmap bitmap) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap.Config config2 = bitmap.getConfig();
        if (config2 != null) {
            int i = C1792710wdu.LIZ[config2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Bitmap.Config.ARGB_8888;
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        return config;
                    }
                    return Bitmap.Config.HARDWARE;
                }
                return Bitmap.Config.ALPHA_8;
            }
            return Bitmap.Config.RGB_565;
        }
        return config;
    }

    public CloseableReference<Bitmap> createBitmap(int i, int i2) {
        return createBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    public static void checkWidthHeight(int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "width must be > 0");
        if (i2 <= 0) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "height must be > 0");
    }

    public static void checkXYSign(int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "x must be >= 0");
        if (i2 < 0) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "y must be >= 0");
    }

    public static void setPropertyFromSourceBitmap(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setDensity(bitmap.getDensity());
        bitmap2.setHasAlpha(bitmap.hasAlpha());
        bitmap2.setPremultiplied(bitmap.isPremultiplied());
    }

    public CloseableReference<Bitmap> createBitmap(Bitmap bitmap, Object obj) {
        return createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), obj);
    }

    public CloseableReference<Bitmap> createBitmap(int i, int i2, Object obj) {
        return createBitmap(i, i2, Bitmap.Config.ARGB_8888, obj);
    }

    public CloseableReference<Bitmap> createBitmap(int i, int i2, Bitmap.Config config) {
        return createBitmap(i, i2, config, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(int i, int i2, Bitmap.Config config, Object obj) {
        return createBitmapInternal(i, i2, config);
    }

    public CloseableReference<Bitmap> createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        return createScaledBitmap(bitmap, i, i2, z, null);
    }

    public static void checkFinalImageBounds(Bitmap bitmap, int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2 = true;
        if (i + i3 <= bitmap.getWidth()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "x + width must be <= bitmap.width()");
        if (i2 + i4 > bitmap.getHeight()) {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "y + height must be <= bitmap.height()");
    }

    public CloseableReference<Bitmap> createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z, Object obj) {
        checkWidthHeight(i, i2);
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        matrix.setScale(i / width, i2 / height);
        return createBitmap(bitmap, 0, 0, width, height, matrix, z, obj);
    }

    public CloseableReference<Bitmap> createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Object obj) {
        return createBitmap(bitmap, i, i2, i3, i4, (Matrix) null, false, obj);
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int[] iArr, int i, int i2, Bitmap.Config config, Object obj) {
        return createBitmap(displayMetrics, iArr, 0, i, i, i2, config, obj);
    }

    public CloseableReference<Bitmap> createBitmap(DisplayMetrics displayMetrics, int[] iArr, int i, int i2, int i3, int i4, Bitmap.Config config) {
        return createBitmap(displayMetrics, iArr, i, i2, i3, i4, config, (Object) null);
    }

    public CloseableReference<Bitmap> createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        return createBitmap(bitmap, i, i2, i3, i4, matrix, z, (Object) null);
    }
}
