package com.facebook.imagepipeline.animated.impl;

import X.C1890290zBI;
import X.InterfaceC1890100zAz;
import X.InterfaceC1890250zBE;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.animated.base.AnimatedDrawableFrameInfo;

/* loaded from: classes32.dex */
public final class AnimatedImageCompositor {
    public final InterfaceC1890100zAz LIZ;
    public final InterfaceC1890250zBE LIZIZ;
    public final Paint LIZJ;

    public enum FrameNeededResult {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public final boolean LIZIZ(AnimatedDrawableFrameInfo animatedDrawableFrameInfo) {
        if (animatedDrawableFrameInfo.xOffset == 0 && animatedDrawableFrameInfo.yOffset == 0 && animatedDrawableFrameInfo.width == this.LIZ.getRenderedWidth() && animatedDrawableFrameInfo.height == this.LIZ.getRenderedHeight()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(int i) {
        if (i == 0) {
            return true;
        }
        AnimatedDrawableFrameInfo frameInfo = this.LIZ.getFrameInfo(i);
        AnimatedDrawableFrameInfo frameInfo2 = this.LIZ.getFrameInfo(i - 1);
        if (frameInfo.blendOperation == AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND && LIZIZ(frameInfo)) {
            return true;
        }
        if (frameInfo2.disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND && LIZIZ(frameInfo2)) {
            return true;
        }
        return false;
    }

    public final void LIZ(Canvas canvas, AnimatedDrawableFrameInfo animatedDrawableFrameInfo) {
        canvas.drawRect(animatedDrawableFrameInfo.xOffset, animatedDrawableFrameInfo.yOffset, r2 + animatedDrawableFrameInfo.width, r1 + animatedDrawableFrameInfo.height, this.LIZJ);
    }

    public AnimatedImageCompositor(InterfaceC1890100zAz interfaceC1890100zAz, InterfaceC1890250zBE interfaceC1890250zBE) {
        this.LIZ = interfaceC1890100zAz;
        this.LIZIZ = interfaceC1890250zBE;
        Paint paint = new Paint();
        this.LIZJ = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public void renderFrame(int i, Bitmap bitmap) {
        FrameNeededResult frameNeededResult;
        Canvas canvas = new Canvas(bitmap);
        int i2 = 0;
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!LIZJ(i)) {
            int i3 = i - 1;
            while (true) {
                if (i3 < 0) {
                    break;
                }
                AnimatedDrawableFrameInfo frameInfo = this.LIZ.getFrameInfo(i3);
                AnimatedDrawableFrameInfo.DisposalMethod disposalMethod = frameInfo.disposalMethod;
                if (disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_DO_NOT) {
                    frameNeededResult = FrameNeededResult.REQUIRED;
                } else if (disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND) {
                    if (LIZIZ(frameInfo)) {
                        frameNeededResult = FrameNeededResult.NOT_REQUIRED;
                    } else {
                        frameNeededResult = FrameNeededResult.REQUIRED;
                    }
                } else if (disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_PREVIOUS) {
                    frameNeededResult = FrameNeededResult.SKIP;
                } else {
                    frameNeededResult = FrameNeededResult.ABORT;
                }
                int i4 = C1890290zBI.LIZ[frameNeededResult.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            break;
                        } else {
                            i3--;
                        }
                    } else {
                        i2 = i3 + 1;
                        break;
                    }
                } else {
                    AnimatedDrawableFrameInfo frameInfo2 = this.LIZ.getFrameInfo(i3);
                    CloseableReference<Bitmap> cachedBitmap = this.LIZIZ.getCachedBitmap(i3, this.LIZ.getAnimatedImageResult().getImage().getImageFormat(), this.LIZ.isAnimatedHeifIndividualCacheEnabled());
                    if (cachedBitmap == null) {
                        if (LIZJ(i3)) {
                            break;
                        } else {
                            i3--;
                        }
                    } else {
                        try {
                            canvas.drawBitmap(cachedBitmap.get(), 0.0f, 0.0f, (Paint) null);
                            if (frameInfo2.disposalMethod == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND) {
                                LIZ(canvas, frameInfo2);
                            }
                            i2 = i3 + 1;
                        } finally {
                            cachedBitmap.close();
                        }
                    }
                }
            }
            i2 = i3;
        } else {
            i2 = i;
        }
        while (i2 < i) {
            AnimatedDrawableFrameInfo frameInfo3 = this.LIZ.getFrameInfo(i2);
            AnimatedDrawableFrameInfo.DisposalMethod disposalMethod2 = frameInfo3.disposalMethod;
            if (disposalMethod2 != AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_PREVIOUS) {
                if (frameInfo3.blendOperation == AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND) {
                    LIZ(canvas, frameInfo3);
                }
                this.LIZ.renderFrame(i2, canvas);
                this.LIZIZ.onIntermediateResult(i2, bitmap);
                if (disposalMethod2 == AnimatedDrawableFrameInfo.DisposalMethod.DISPOSE_TO_BACKGROUND) {
                    LIZ(canvas, frameInfo3);
                }
            }
            i2++;
        }
        AnimatedDrawableFrameInfo frameInfo4 = this.LIZ.getFrameInfo(i);
        if (frameInfo4.blendOperation == AnimatedDrawableFrameInfo.BlendOperation.NO_BLEND) {
            LIZ(canvas, frameInfo4);
        }
        this.LIZ.renderFrame(i, canvas);
    }
}
