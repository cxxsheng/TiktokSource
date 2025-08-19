package com.facebook.fresco.animation.bitmap;

import X.C1889890zAe;
import X.C1890020zAr;
import X.C1890030zAs;
import X.C1890120zB1;
import X.InterfaceC1890070zAw;
import X.InterfaceC1890100zAz;
import X.InterfaceC1890210zBA;
import X.InterfaceC1890360zBP;
import X.InterfaceC1890440zBX;
import X.InterfaceC1890450zBY;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationInformation;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.impl.AnimatedImageCompositor;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;

/* loaded from: classes32.dex */
public class BitmapAnimationBackend implements AnimationBackend, InterfaceC1890360zBP {
    public static final Class<?> LJIILL = BitmapAnimationBackend.class;
    public final PlatformBitmapFactory LIZ;
    public final InterfaceC1890070zAw LIZIZ;
    public final AnimationInformation LIZJ;
    public final InterfaceC1890440zBX LIZLLL;
    public InterfaceC1890210zBA LJ;
    public final InterfaceC1890450zBY LJFF;
    public Rect LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public FrameListener LJIIJJI;
    public ImageFormat LJIIL;
    public boolean LJIILIIL;
    public Bitmap.Config LJIIJ = Bitmap.Config.ARGB_8888;
    public int LJIILJJIL = -1;
    public final Paint LJI = new Paint(6);

    public interface FrameListener {
        void onDrawFrameStart(BitmapAnimationBackend bitmapAnimationBackend, int i);

        void onFrameDrawn(BitmapAnimationBackend bitmapAnimationBackend, int i, int i2);

        void onFrameDropped(BitmapAnimationBackend bitmapAnimationBackend, int i);
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend, com.facebook.fresco.animation.backend.AnimationSourceInfo
    public final ImageFormat getImageFormat() {
        return this.LJIIL;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final int getIntrinsicHeight() {
        return this.LJIIIZ;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final int getIntrinsicWidth() {
        return this.LJIIIIZZ;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public int getFrameCount() {
        return this.LIZJ.getFrameCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZJ.getLoopCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final int getSizeInBytes() {
        return this.LIZIZ.getSizeInBytes();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final void clear() {
        this.LIZIZ.LIZIZ(getFrameCount(), this.LJIIL, isAnimatedHeifIndividualCacheEnabled());
    }

    @Override // X.InterfaceC1890360zBP
    public final void LIZ() {
        if (!DefaultImageFormats.isHeifFormatAnimated(this.LJIIL) || (!ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled() && !ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled())) {
            clear();
        }
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final boolean isAnimatedHeifIndividualCacheEnabled() {
        boolean z = this.LJIILIIL;
        if (!ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled()) {
            if (z && ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJ() {
        int iWidth;
        int width = ((C1889890zAe) this.LIZLLL).LIZIZ.getWidth();
        this.LJIIIIZZ = width;
        int iHeight = -1;
        if (width == -1) {
            Rect rect = this.LJII;
            if (rect == null) {
                iWidth = -1;
            } else {
                iWidth = rect.width();
            }
            this.LJIIIIZZ = iWidth;
        }
        int height = ((C1889890zAe) this.LIZLLL).LIZIZ.getHeight();
        this.LJIIIZ = height;
        if (height == -1) {
            Rect rect2 = this.LJII;
            if (rect2 != null) {
                iHeight = rect2.height();
            }
            this.LJIIIZ = iHeight;
        }
    }

    public void setFrameListener(FrameListener frameListener) {
        this.LJIIJJI = frameListener;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameDurationMs(int i) {
        return this.LIZJ.getFrameDurationMs(i);
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final void setAlpha(int i) {
        this.LJI.setAlpha(i);
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LJI.setColorFilter(colorFilter);
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final boolean hasCacheFrame(int i) {
        return this.LIZIZ.LJI(i, this.LJIIL, isAnimatedHeifIndividualCacheEnabled());
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    public final void setBounds(Rect rect) {
        this.LJII = rect;
        C1889890zAe c1889890zAe = (C1889890zAe) this.LIZLLL;
        InterfaceC1890100zAz interfaceC1890100zAzForNewBounds = c1889890zAe.LIZIZ.forNewBounds(rect);
        if (interfaceC1890100zAzForNewBounds != c1889890zAe.LIZIZ) {
            c1889890zAe.LIZIZ = interfaceC1890100zAzForNewBounds;
            c1889890zAe.LIZJ = new AnimatedImageCompositor(interfaceC1890100zAzForNewBounds, c1889890zAe.LIZLLL);
        }
        LJ();
    }

    public final boolean LIZLLL(int i, CloseableReference<Bitmap> closeableReference) {
        if (!CloseableReference.isValid(closeableReference)) {
            return false;
        }
        boolean zLIZ = ((C1889890zAe) this.LIZLLL).LIZ(i, closeableReference.get());
        if (!zLIZ) {
            CloseableReference.closeSafely(closeableReference);
        }
        return zLIZ;
    }

    public final boolean LIZJ(int i, int i2, Canvas canvas) {
        CloseableReference closeableReferenceLIZLLL;
        boolean zLIZIZ = false;
        int i3 = 1;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return false;
                        }
                        closeableReferenceLIZLLL = this.LIZIZ.LJ();
                        zLIZIZ = LIZIZ(i, closeableReferenceLIZLLL, canvas, 3);
                        i3 = -1;
                    } else {
                        closeableReferenceLIZLLL = this.LIZ.createBitmap(this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ);
                        if (LIZLLL(i, closeableReferenceLIZLLL) && LIZIZ(i, closeableReferenceLIZLLL, canvas, 2)) {
                            zLIZIZ = true;
                        }
                        i3 = 3;
                    }
                } else {
                    closeableReferenceLIZLLL = this.LIZIZ.LJFF(this.LJIIL, isAnimatedHeifIndividualCacheEnabled());
                    if (LIZLLL(i, closeableReferenceLIZLLL) && LIZIZ(i, closeableReferenceLIZLLL, canvas, 1)) {
                        zLIZIZ = true;
                    }
                    i3 = 2;
                }
            } else {
                closeableReferenceLIZLLL = this.LIZIZ.LIZLLL(i, this.LJIIL, isAnimatedHeifIndividualCacheEnabled());
                zLIZIZ = LIZIZ(i, closeableReferenceLIZLLL, canvas, 0);
            }
            CloseableReference.closeSafely((CloseableReference<?>) closeableReferenceLIZLLL);
            if (!zLIZIZ && i3 != -1) {
                return LIZJ(i, i3, canvas);
            }
            return zLIZIZ;
        } catch (RuntimeException e) {
            FLog.w(LJIILL, "Failed to create frame bitmap", e);
            return false;
        } finally {
            CloseableReference.closeSafely((CloseableReference<?>) null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        r5 = r6.LIZIZ.LIZLLL(r9, r6.LJIIL, isAnimatedHeifIndividualCacheEnabled());
     */
    @Override // com.facebook.fresco.animation.backend.AnimationBackend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean drawFrame(android.graphics.drawable.Drawable r7, android.graphics.Canvas r8, int r9) {
        /*
            r6 = this;
            com.facebook.fresco.animation.bitmap.BitmapAnimationBackend$FrameListener r0 = r6.LJIIJJI
            if (r0 == 0) goto L7
            r0.onDrawFrameStart(r6, r9)
        L7:
            com.facebook.imageformat.ImageFormat r0 = r6.LJIIL
            boolean r0 = com.facebook.imageformat.DefaultImageFormats.isHeifFormatAnimated(r0)
            r3 = 0
            if (r0 == 0) goto L60
            r5 = 0
            int r0 = r6.LJIILJJIL     // Catch: java.lang.Throwable -> L5b
            if (r9 != r0) goto L21
            X.0zAw r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L5b
            com.facebook.common.references.CloseableReference r5 = r0.LJ()     // Catch: java.lang.Throwable -> L5b
            r0 = 3
            boolean r0 = r6.LIZIZ(r9, r5, r8, r0)     // Catch: java.lang.Throwable -> L5b
            goto L22
        L21:
            r0 = 0
        L22:
            r4 = 1
            if (r0 != 0) goto L65
            X.0zAw r2 = r6.LIZIZ     // Catch: java.lang.Throwable -> L5b
            com.facebook.imageformat.ImageFormat r1 = r6.LJIIL     // Catch: java.lang.Throwable -> L5b
            boolean r0 = r6.isAnimatedHeifIndividualCacheEnabled()     // Catch: java.lang.Throwable -> L5b
            com.facebook.common.references.CloseableReference r5 = r2.LIZLLL(r9, r1, r0)     // Catch: java.lang.Throwable -> L5b
            boolean r0 = r6.LIZIZ(r9, r5, r8, r4)     // Catch: java.lang.Throwable -> L5b
            if (r0 != 0) goto L65
            com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory r4 = r6.LIZ     // Catch: java.lang.Throwable -> L52
            int r2 = r6.LJIIIIZZ     // Catch: java.lang.Throwable -> L52
            int r1 = r6.LJIIIZ     // Catch: java.lang.Throwable -> L52
            android.graphics.Bitmap$Config r0 = r6.LJIIJ     // Catch: java.lang.Throwable -> L52
            com.facebook.common.references.CloseableReference r5 = r4.createBitmap(r2, r1, r0)     // Catch: java.lang.Throwable -> L52
            boolean r0 = r6.LIZLLL(r9, r5)     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L66
            r0 = 2
            boolean r0 = r6.LIZIZ(r9, r5, r8, r0)     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L66
            r3 = 1
            goto L66
        L52:
            r2 = move-exception
            java.lang.Class<?> r1 = com.facebook.fresco.animation.bitmap.BitmapAnimationBackend.LJIILL     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "Failed to create frame bitmap for render heif frame"
            com.facebook.common.logging.FLog.w(r1, r0, r2)     // Catch: java.lang.Throwable -> L5b
            goto L6e
        L5b:
            r0 = move-exception
            com.facebook.common.references.CloseableReference.closeSafely(r5)
            throw r0
        L60:
            boolean r3 = r6.LIZJ(r9, r3, r8)
            goto L6b
        L65:
            r3 = r0
        L66:
            com.facebook.common.references.CloseableReference.closeSafely(r5)
            r6.LJIILJJIL = r9
        L6b:
            if (r3 != 0) goto L78
            goto L71
        L6e:
            com.facebook.common.references.CloseableReference.closeSafely(r5)
        L71:
            com.facebook.fresco.animation.bitmap.BitmapAnimationBackend$FrameListener r0 = r6.LJIIJJI
            if (r0 == 0) goto L78
            r0.onFrameDropped(r6, r9)
        L78:
            X.0zBA r2 = r6.LJ
            if (r2 == 0) goto L85
            X.0zBY r1 = r6.LJFF
            if (r1 == 0) goto L85
            X.0zAw r0 = r6.LIZIZ
            r2.LIZ(r1, r0, r6, r9)
        L85:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fresco.animation.bitmap.BitmapAnimationBackend.drawFrame(android.graphics.drawable.Drawable, android.graphics.Canvas, int):boolean");
    }

    public final boolean LIZIZ(int i, CloseableReference<Bitmap> closeableReference, Canvas canvas, int i2) {
        if (!CloseableReference.isValid(closeableReference)) {
            return false;
        }
        try {
            if (this.LJII == null) {
                canvas.drawBitmap(closeableReference.get(), 0.0f, 0.0f, this.LJI);
            } else {
                canvas.drawBitmap(closeableReference.get(), (Rect) null, this.LJII, this.LJI);
            }
        } catch (Exception e) {
            FLog.e(LJIILL, "canvas draw error: ", e);
        }
        if (i2 != 3) {
            this.LIZIZ.LIZJ(i, closeableReference, this.LJIIL, isAnimatedHeifIndividualCacheEnabled());
        }
        FrameListener frameListener = this.LJIIJJI;
        if (frameListener != null) {
            frameListener.onFrameDrawn(this, i, i2);
            return true;
        }
        return true;
    }

    public BitmapAnimationBackend(PlatformBitmapFactory platformBitmapFactory, InterfaceC1890070zAw interfaceC1890070zAw, C1890120zB1 c1890120zB1, C1889890zAe c1889890zAe, C1890030zAs c1890030zAs, C1890020zAr c1890020zAr) {
        this.LIZ = platformBitmapFactory;
        this.LIZIZ = interfaceC1890070zAw;
        this.LIZJ = c1890120zB1;
        this.LIZLLL = c1889890zAe;
        this.LJ = c1890030zAs;
        this.LJFF = c1890020zAr;
        LJ();
    }
}
