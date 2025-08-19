package com.facebook.drawee.generic;

import X.AbstractC1892810zFM;
import X.C1892320zEZ;
import X.C2399681Iq3;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.drawable.DrawableParent;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.drawable.MatrixDrawable;
import com.facebook.drawee.drawable.Rounded;
import com.facebook.drawee.drawable.RoundedBitmapDrawable;
import com.facebook.drawee.drawable.RoundedCornersDrawable;
import com.facebook.drawee.drawable.ScaleTypeDrawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;

/* loaded from: classes32.dex */
public class WrappingUtils {
    public static final Drawable sEmptyDrawable = new ColorDrawable(0);

    public static DrawableParent findDrawableParentForLeaf(DrawableParent drawableParent) {
        while (true) {
            Object drawable = drawableParent.getDrawable();
            if (drawable == drawableParent || !(drawable instanceof DrawableParent)) {
                break;
            }
            drawableParent = (DrawableParent) drawable;
        }
        return drawableParent;
    }

    public static void resetRoundingParams(Rounded rounded) {
        rounded.setCircle(false);
        rounded.setRadius(0.0f);
        rounded.setBorder(0, 0.0f);
        rounded.setPadding(0.0f);
        rounded.setScaleDownInsideBorders(false);
    }

    public static Drawable maybeWrapWithScaleType(Drawable drawable, ScalingUtils.ScaleType scaleType) {
        return maybeWrapWithScaleType(drawable, scaleType, null);
    }

    public static Drawable maybeWrapWithMatrix(Drawable drawable, Matrix matrix) {
        if (drawable != null && matrix != null) {
            return new MatrixDrawable(drawable, matrix);
        }
        return drawable;
    }

    public static ScaleTypeDrawable wrapChildWithScaleType(DrawableParent drawableParent, ScalingUtils.ScaleType scaleType) {
        Drawable drawableMaybeWrapWithScaleType = maybeWrapWithScaleType(drawableParent.setDrawable(sEmptyDrawable), scaleType);
        drawableParent.setDrawable(drawableMaybeWrapWithScaleType);
        Preconditions.checkNotNull(drawableMaybeWrapWithScaleType, "Parent has no child drawable!");
        return (ScaleTypeDrawable) drawableMaybeWrapWithScaleType;
    }

    public static void applyRoundingParams(Rounded rounded, RoundingParams roundingParams) {
        rounded.setCircle(roundingParams.getRoundAsCircle());
        rounded.setRadii(roundingParams.getCornersRadii());
        rounded.setBorder(roundingParams.getBorderColor(), roundingParams.getBorderWidth());
        rounded.setPadding(roundingParams.getPadding());
        rounded.setScaleDownInsideBorders(roundingParams.getScaleDownInsideBorders());
    }

    public static Drawable maybeWrapWithRoundedOverlayColor(Drawable drawable, RoundingParams roundingParams) {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && roundingParams != null && roundingParams.getRoundingMethod() == RoundingParams.RoundingMethod.OVERLAY_COLOR) {
                RoundedCornersDrawable roundedCornersDrawable = new RoundedCornersDrawable(drawable);
                applyRoundingParams(roundedCornersDrawable, roundingParams);
                roundedCornersDrawable.k = roundingParams.getOverlayColor();
                roundedCornersDrawable.invalidateSelf();
                return roundedCornersDrawable;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return drawable;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public static void updateOverlayColorRounding(DrawableParent drawableParent, RoundingParams roundingParams) {
        Drawable drawable = drawableParent.getDrawable();
        if (roundingParams != null && roundingParams.getRoundingMethod() == RoundingParams.RoundingMethod.OVERLAY_COLOR) {
            if (drawable instanceof RoundedCornersDrawable) {
                RoundedCornersDrawable roundedCornersDrawable = (RoundedCornersDrawable) drawable;
                applyRoundingParams(roundedCornersDrawable, roundingParams);
                roundedCornersDrawable.k = roundingParams.getOverlayColor();
                roundedCornersDrawable.invalidateSelf();
                return;
            }
            drawableParent.setDrawable(maybeWrapWithRoundedOverlayColor(drawableParent.setDrawable(sEmptyDrawable), roundingParams));
            return;
        }
        if (!(drawable instanceof RoundedCornersDrawable)) {
            return;
        }
        Drawable drawable2 = sEmptyDrawable;
        drawableParent.setDrawable(((ForwardingDrawable) drawable).setCurrent(drawable2));
        drawable2.setCallback(null);
    }

    public static Drawable maybeWrapWithScaleType(Drawable drawable, ScalingUtils.ScaleType scaleType, PointF pointF) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable != null && scaleType != null) {
            ScaleTypeDrawable scaleTypeDrawable = new ScaleTypeDrawable(drawable, scaleType);
            if (pointF != null) {
                scaleTypeDrawable.setFocusPoint(pointF);
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return scaleTypeDrawable;
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        return drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void updateLeafRounding(DrawableParent drawableParent, RoundingParams roundingParams, Resources resources) {
        DrawableParent drawableParentFindDrawableParentForLeaf = findDrawableParentForLeaf(drawableParent);
        Drawable drawable = drawableParentFindDrawableParentForLeaf.getDrawable();
        if (roundingParams != null && roundingParams.getRoundingMethod() == RoundingParams.RoundingMethod.BITMAP_ONLY) {
            if (drawable instanceof Rounded) {
                applyRoundingParams((Rounded) drawable, roundingParams);
                return;
            } else {
                if (drawable == 0) {
                    return;
                }
                drawableParentFindDrawableParentForLeaf.setDrawable(sEmptyDrawable);
                drawableParentFindDrawableParentForLeaf.setDrawable(applyLeafRounding(drawable, roundingParams, resources));
                return;
            }
        }
        if (!(drawable instanceof Rounded)) {
            return;
        }
        resetRoundingParams((Rounded) drawable);
    }

    public static Drawable applyLeafRounding(Drawable drawable, RoundingParams roundingParams, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            RoundedBitmapDrawable roundedBitmapDrawable = new RoundedBitmapDrawable(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint());
            applyRoundingParams(roundedBitmapDrawable, roundingParams);
            return roundedBitmapDrawable;
        }
        if (drawable instanceof NinePatchDrawable) {
            final NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) drawable;
            AbstractC1892810zFM abstractC1892810zFM = new AbstractC1892810zFM(ninePatchDrawable) { // from class: X.0zFN
                @Override // X.AbstractC1892810zFM, android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.beginSection("RoundedNinePatchDrawable#draw");
                    }
                    if (!shouldRound()) {
                        super.draw(canvas);
                        if (C2399681Iq3.isTracing()) {
                            C2399681Iq3.endSection();
                            return;
                        }
                        return;
                    }
                    updateTransform();
                    updatePath();
                    canvas.clipPath(this.mPath);
                    super.draw(canvas);
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                }
            };
            applyRoundingParams(abstractC1892810zFM, roundingParams);
            return abstractC1892810zFM;
        }
        if (drawable instanceof ColorDrawable) {
            C1892320zEZ c1892320zEZ = new C1892320zEZ(((ColorDrawable) drawable).getColor());
            applyRoundingParams(c1892320zEZ, roundingParams);
            return c1892320zEZ;
        }
        FLog.w("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
        return drawable;
    }

    public static Drawable maybeApplyLeafRounding(Drawable drawable, RoundingParams roundingParams, Resources resources) {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && roundingParams != null && roundingParams.getRoundingMethod() == RoundingParams.RoundingMethod.BITMAP_ONLY) {
                if (drawable instanceof ForwardingDrawable) {
                    DrawableParent drawableParentFindDrawableParentForLeaf = findDrawableParentForLeaf((ForwardingDrawable) drawable);
                    drawableParentFindDrawableParentForLeaf.setDrawable(applyLeafRounding(drawableParentFindDrawableParentForLeaf.setDrawable(sEmptyDrawable), roundingParams, resources));
                    return drawable;
                }
                Drawable drawableApplyLeafRounding = applyLeafRounding(drawable, roundingParams, resources);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return drawableApplyLeafRounding;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return drawable;
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }
}
