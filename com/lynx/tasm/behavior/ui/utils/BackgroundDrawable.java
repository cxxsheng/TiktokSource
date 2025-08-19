package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.MeasureUtils;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerManager;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class BackgroundDrawable extends LayerDrawable<BackgroundLayerManager> {
    public int mAlpha;
    public Spacing mBorderAlpha;
    public BorderRadius mBorderCornerRadii;
    public Spacing mBorderRGB;
    public BorderStyle[] mBorderStyle;
    public boolean mBorderWidthChanged;
    public UIShadowProxy.InsetDrawer mBoxShadowInsetDrawer;
    public int mColor;
    public PointF mInnerBottomLeftCorner;
    public PointF mInnerBottomRightCorner;
    public RoundRectPath mInnerClipPathForBorderRadius;
    public PointF mInnerTopLeftCorner;
    public PointF mInnerTopRightCorner;
    public boolean mNeedUpdatePathForBorderRadius;
    public RoundRectPath mOuterClipPathForBorderRadius;
    public boolean mPaddingWidthChanged;
    public final Paint mPaint;
    public Map<RoundRectPath.Pos, RoundRectPath> mPathCache;
    public PathEffect mPathEffectForBorderStyle;
    public Path mPathForBorder;
    public Path mPathForBorderRadiusOutline;

    /* loaded from: classes14.dex */
    public enum BorderRadiusLocation {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT,
        TOP_START,
        TOP_END,
        BOTTOM_START,
        BOTTOM_END
    }

    public static int colorFromAlphaAndRGBComponents(float f, float f2) {
        return ((((int) f) << 24) & ViewCompat.MEASURED_STATE_MASK) | (((int) f2) & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static int darkenColor(int i) {
        return (i & ViewCompat.MEASURED_STATE_MASK) | ((16711422 & i) >> 1);
    }

    public static int fastBorderCompatibleColorOrZero(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = (i4 > 0 ? i8 : -1) & (i > 0 ? i5 : -1) & (i2 > 0 ? i6 : -1) & (i3 > 0 ? i7 : -1);
        if (i <= 0) {
            i5 = 0;
        }
        if (i2 <= 0) {
            i6 = 0;
        }
        int i10 = i5 | i6;
        if (i3 <= 0) {
            i7 = 0;
        }
        int i11 = i10 | i7;
        if (i4 <= 0) {
            i8 = 0;
        }
        if (i9 != (i11 | i8)) {
            return 0;
        }
        return i9;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    public BorderRadius getBorderRadius() {
        return this.mBorderCornerRadii;
    }

    public UIShadowProxy.InsetDrawer getBoxShadowInsetDrawer() {
        return this.mBoxShadowInsetDrawer;
    }

    public int getColor() {
        return this.mColor;
    }

    private boolean hasTransparentBorder() {
        if (!hasTransparentBorderColor() && !hasTransparentBorderStyle()) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LayerDrawable
    public BackgroundLayerManager createLayerManager() {
        return new BackgroundLayerManager(this.mContext, this, this.mCurFontSize);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return ColorUtil.getOpacityFromColor(ColorUtil.multiplyColorAlpha(this.mColor, this.mAlpha));
    }

    private void updateCornerRadii() {
        if (this.mBorderCornerRadii != null) {
            Rect bounds = getBounds();
            this.mBorderCornerRadii.updateSize(bounds.width(), bounds.height());
        }
    }

    public Path getInnerClipPathForBorderRadius() {
        RoundRectPath roundRectPath;
        if (this.mBorderCornerRadii != null && updatePath() && (roundRectPath = this.mInnerClipPathForBorderRadius) != null) {
            return roundRectPath.path;
        }
        return null;
    }

    /* loaded from: classes32.dex */
    public static class RoundRectPath {
        public boolean allCornersWithSameRadius;
        public Path path;
        public float[] radius;
        public RectF rect;

        /* loaded from: classes46.dex */
        public enum Pos {
            CENTER,
            INNER2,
            OUTER2,
            INNER3,
            OUTER3;

            public float getOffset() {
                int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos[ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return 0.0f;
                                }
                                return 0.16666667f;
                            }
                            return 0.8333333f;
                        }
                        return 0.25f;
                    }
                    return 0.75f;
                }
                return 0.5f;
            }
        }

        public static boolean checkAllCornersWithSameRadius(float[] fArr) {
            for (int i = 2; i <= 6; i += 2) {
                float f = fArr[i] - fArr[0];
                if (f <= 1.0E-4f && f >= -1.0E-4f) {
                    float f2 = fArr[i + 1] - fArr[1];
                    if (f2 <= 1.0E-4f && f2 >= -1.0E-4f) {
                    }
                }
                return false;
            }
            return true;
        }

        public void drawToCanvas(Canvas canvas, Paint paint) {
            if (this.allCornersWithSameRadius) {
                RectF rectF = this.rect;
                float[] fArr = this.radius;
                canvas.drawRoundRect(rectF, fArr[0], fArr[1], paint);
                return;
            }
            canvas.drawPath(this.path, paint);
        }

        public static float[] newBorderRadius(float[] fArr, RectF rectF, float f) {
            return new float[]{Math.max(fArr[0] - (rectF.left * f), 0.0f), Math.max(fArr[1] - (rectF.top * f), 0.0f), Math.max(fArr[2] - (rectF.right * f), 0.0f), Math.max(fArr[3] - (rectF.top * f), 0.0f), Math.max(fArr[4] - (rectF.right * f), 0.0f), Math.max(fArr[5] - (rectF.bottom * f), 0.0f), Math.max(fArr[6] - (rectF.left * f), 0.0f), Math.max(fArr[7] - (rectF.bottom * f), 0.0f)};
        }

        public static float[] newCenterBorderRadius(float[] fArr, RectF rectF, float f) {
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float[] fArr2 = new float[8];
            float f9 = fArr[0];
            float f10 = rectF.left;
            float f11 = f9 - (f10 * f);
            float f12 = 0.0f;
            if (f10 > 0.0f) {
                f2 = f9 / f10;
            } else {
                f2 = 0.0f;
            }
            fArr2[0] = Math.max(f11, f2);
            float f13 = fArr[1];
            float f14 = rectF.top;
            float f15 = f13 - (f14 * f);
            if (f14 > 0.0f) {
                f3 = f13 / f14;
            } else {
                f3 = 0.0f;
            }
            fArr2[1] = Math.max(f15, f3);
            float f16 = fArr[2];
            float f17 = rectF.right;
            float f18 = f16 - (f17 * f);
            if (f17 > 0.0f) {
                f4 = f16 / f17;
            } else {
                f4 = 0.0f;
            }
            fArr2[2] = Math.max(f18, f4);
            float f19 = fArr[3];
            float f20 = rectF.top;
            float f21 = f19 - (f20 * f);
            if (f20 > 0.0f) {
                f5 = f19 / f20;
            } else {
                f5 = 0.0f;
            }
            fArr2[3] = Math.max(f21, f5);
            float f22 = fArr[4];
            float f23 = rectF.right;
            float f24 = f22 - (f23 * f);
            if (f23 > 0.0f) {
                f6 = f22 / f23;
            } else {
                f6 = 0.0f;
            }
            fArr2[4] = Math.max(f24, f6);
            float f25 = fArr[5];
            float f26 = rectF.bottom;
            float f27 = f25 - (f26 * f);
            if (f26 > 0.0f) {
                f7 = f25 / f26;
            } else {
                f7 = 0.0f;
            }
            fArr2[5] = Math.max(f27, f7);
            float f28 = fArr[6];
            float f29 = rectF.left;
            float f30 = f28 - (f29 * f);
            if (f29 > 0.0f) {
                f8 = f28 / f29;
            } else {
                f8 = 0.0f;
            }
            fArr2[6] = Math.max(f30, f8);
            float f31 = fArr[7];
            float f32 = rectF.bottom;
            float f33 = f31 - (f * f32);
            if (f32 > 0.0f) {
                f12 = f31 / f32;
            }
            fArr2[7] = Math.max(f33, f12);
            return fArr2;
        }

        public void updateValue(Rect rect, float[] fArr, RectF rectF, float f, boolean z) {
            float[] fArrNewBorderRadius;
            if (this.rect == null) {
                this.rect = new RectF();
            }
            RectF rectF2 = this.rect;
            rectF2.left = rect.left + (rectF.left * f);
            rectF2.top = rect.top + (rectF.top * f);
            rectF2.right = rect.right - (rectF.right * f);
            rectF2.bottom = rect.bottom - (rectF.bottom * f);
            if (z) {
                fArrNewBorderRadius = newCenterBorderRadius(fArr, rectF, f);
            } else {
                fArrNewBorderRadius = newBorderRadius(fArr, rectF, f);
            }
            this.radius = fArrNewBorderRadius;
            this.allCornersWithSameRadius = checkAllCornersWithSameRadius(fArrNewBorderRadius);
            Path path = this.path;
            if (path == null) {
                this.path = new Path();
            } else {
                path.reset();
            }
            this.path.addRoundRect(this.rect, this.radius, Path.Direction.CW);
        }
    }

    private boolean hasTransparentBorderColor() {
        if ((Color.alpha(getBorderColor(0)) & Color.alpha(getBorderColor(1)) & Color.alpha(getBorderColor(2)) & Color.alpha(getBorderColor(3))) == 255) {
            return false;
        }
        return true;
    }

    private boolean hasTransparentBorderStyle() {
        if (!isTransparentBorderStyle(getBorderStyle(0)) && !isTransparentBorderStyle(getBorderStyle(1)) && !isTransparentBorderStyle(getBorderStyle(2)) && !isTransparentBorderStyle(getBorderStyle(3))) {
            return false;
        }
        return true;
    }

    private boolean toDrawBorderUseSameStyle() {
        BorderStyle[] borderStyleArr = this.mBorderStyle;
        if (borderStyleArr == null) {
            return true;
        }
        BorderStyle borderStyle = borderStyleArr[8];
        BorderStyle borderStyle2 = borderStyleArr[0];
        if (borderStyle2 == null) {
            borderStyle2 = borderStyle;
        }
        BorderStyle borderStyle3 = borderStyleArr[2];
        if (borderStyle3 == null) {
            borderStyle3 = borderStyle;
        }
        if (borderStyle3 != borderStyle2) {
            return false;
        }
        BorderStyle borderStyle4 = borderStyleArr[1];
        if (borderStyle4 == null) {
            borderStyle4 = borderStyle;
        }
        if (borderStyle4 != borderStyle2) {
            return false;
        }
        BorderStyle borderStyle5 = borderStyleArr[3];
        if (borderStyle5 != null) {
            borderStyle = borderStyle5;
        }
        if (borderStyle != borderStyle2) {
            return false;
        }
        if (borderStyle2 == null || borderStyle2.isSolidDashedOrDotted()) {
            return true;
        }
        return false;
    }

    /* renamed from: com.lynx.tasm.behavior.ui.utils.BackgroundDrawable$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos;
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle;

        static {
            int[] iArr = new int[BorderStyle.values().length];
            $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle = iArr;
            try {
                iArr[BorderStyle.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.DASHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.DOTTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.SOLID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.INSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.OUTSET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.GROOVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[BorderStyle.RIDGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[RoundRectPath.Pos.values().length];
            $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos = iArr2;
            try {
                iArr2[RoundRectPath.Pos.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos[RoundRectPath.Pos.INNER2.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos[RoundRectPath.Pos.OUTER2.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos[RoundRectPath.Pos.INNER3.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$utils$BackgroundDrawable$RoundRectPath$Pos[RoundRectPath.Pos.OUTER3.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    private boolean updatePath() {
        float[] array;
        int i = 0;
        if (this.mBorderCornerRadii == null) {
            return false;
        }
        if (!this.mNeedUpdatePathForBorderRadius) {
            return true;
        }
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return false;
        }
        this.mNeedUpdatePathForBorderRadius = false;
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        updateCornerRadii();
        BorderRadius borderRadius = this.mBorderCornerRadii;
        if (borderRadius != null) {
            array = borderRadius.getArray();
        } else {
            array = null;
        }
        if (this.mInnerClipPathForBorderRadius == null) {
            this.mInnerClipPathForBorderRadius = new RoundRectPath();
        }
        this.mInnerClipPathForBorderRadius.updateValue(bounds, array, directionAwareBorderInsets, 1.0f, false);
        if (this.mOuterClipPathForBorderRadius == null) {
            this.mOuterClipPathForBorderRadius = new RoundRectPath();
        }
        this.mOuterClipPathForBorderRadius.updateValue(bounds, array, directionAwareBorderInsets, 0.0f, false);
        BorderRadius borderRadius2 = this.mBorderCornerRadii;
        if (borderRadius2 != null && borderRadius2.hasRoundedBorders()) {
            updateCachePath(RoundRectPath.Pos.CENTER, bounds, array, directionAwareBorderInsets);
            if (this.mBorderStyle != null) {
                boolean z = false;
                boolean z2 = false;
                do {
                    BorderStyle borderStyle = this.mBorderStyle[i];
                    if (borderStyle != null) {
                        if (borderStyle == BorderStyle.DOUBLE) {
                            z = true;
                        } else if (borderStyle == BorderStyle.GROOVE || borderStyle == BorderStyle.RIDGE) {
                            z2 = true;
                        }
                    }
                    i++;
                } while (i <= 8);
                if (z) {
                    updateCachePath(RoundRectPath.Pos.INNER3, bounds, array, directionAwareBorderInsets);
                    updateCachePath(RoundRectPath.Pos.OUTER3, bounds, array, directionAwareBorderInsets);
                }
                if (z2) {
                    updateCachePath(RoundRectPath.Pos.INNER2, bounds, array, directionAwareBorderInsets);
                    updateCachePath(RoundRectPath.Pos.OUTER2, bounds, array, directionAwareBorderInsets);
                }
            }
        }
        Path path = this.mPathForBorderRadiusOutline;
        if (path == null) {
            this.mPathForBorderRadiusOutline = new Path();
        } else {
            path.reset();
        }
        this.mPathForBorderRadiusOutline.addRoundRect(new RectF(bounds), RoundRectPath.newBorderRadius(array, directionAwareBorderInsets, -0.5f), Path.Direction.CW);
        roundMultiColoredBorderAlgorithm();
        return true;
    }

    private void roundMultiColoredBorderAlgorithm() {
        RoundRectPath roundRectPath = this.mInnerClipPathForBorderRadius;
        RectF rectF = roundRectPath.rect;
        RectF rectF2 = this.mOuterClipPathForBorderRadius.rect;
        float[] fArr = roundRectPath.radius;
        if (this.mInnerTopLeftCorner == null) {
            this.mInnerTopLeftCorner = new PointF();
        }
        PointF pointF = this.mInnerTopLeftCorner;
        RectF rectF3 = this.mInnerClipPathForBorderRadius.rect;
        pointF.x = rectF3.left;
        pointF.y = rectF3.top;
        float f = rectF.left;
        float f2 = rectF.top;
        getEllipseIntersectionWithLine(f, f2, (fArr[0] * 2.0f) + f, (fArr[1] * 2.0f) + f2, rectF2.left, rectF2.top, f, f2, pointF);
        if (this.mInnerBottomLeftCorner == null) {
            this.mInnerBottomLeftCorner = new PointF();
        }
        PointF pointF2 = this.mInnerBottomLeftCorner;
        float f3 = rectF.left;
        pointF2.x = f3;
        float f4 = rectF.bottom;
        pointF2.y = f4;
        getEllipseIntersectionWithLine(f3, f4 - (fArr[6] * 2.0f), (fArr[7] * 2.0f) + f3, f4, rectF2.left, rectF2.bottom, f3, f4, pointF2);
        if (this.mInnerTopRightCorner == null) {
            this.mInnerTopRightCorner = new PointF();
        }
        PointF pointF3 = this.mInnerTopRightCorner;
        float f5 = rectF.right;
        pointF3.x = f5;
        float f6 = rectF.top;
        pointF3.y = f6;
        getEllipseIntersectionWithLine(f5 - (fArr[2] * 2.0f), f6, f5, (fArr[3] * 2.0f) + f6, rectF2.right, rectF2.top, f5, f6, pointF3);
        if (this.mInnerBottomRightCorner == null) {
            this.mInnerBottomRightCorner = new PointF();
        }
        PointF pointF4 = this.mInnerBottomRightCorner;
        float f7 = rectF.right;
        pointF4.x = f7;
        float f8 = rectF.bottom;
        pointF4.y = f8;
        getEllipseIntersectionWithLine(f7 - (fArr[4] * 2.0f), f8 - (fArr[5] * 2.0f), f7, f8, rectF2.right, rectF2.bottom, f7, f8, pointF4);
    }

    public void setBoxShadowInsetDrawer(UIShadowProxy.InsetDrawer insetDrawer) {
        this.mBoxShadowInsetDrawer = insetDrawer;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LayerDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.mNeedUpdatePathForBorderRadius = true;
        super.onBoundsChange(rect);
    }

    public void setColor(int i) {
        this.mColor = i;
        invalidateSelf();
    }

    private RoundRectPath getPathFromCache(RoundRectPath.Pos pos) {
        Map<RoundRectPath.Pos, RoundRectPath> map;
        if (pos != null && (map = this.mPathCache) != null) {
            return map.get(pos);
        }
        return null;
    }

    private boolean isTransparentBorderStyle(BorderStyle borderStyle) {
        if (borderStyle != BorderStyle.DASHED && borderStyle != BorderStyle.DOTTED && borderStyle != BorderStyle.HIDDEN) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.mAlpha) {
            this.mAlpha = i;
            invalidateSelf();
        }
    }

    private int calcBorderMeasureWidth(float f) {
        if (f > 0.1f && f < 1.0f) {
            return 1;
        }
        return Math.round(f);
    }

    private int getBorderColor(int i) {
        float f;
        float f2;
        Spacing spacing = this.mBorderRGB;
        if (spacing != null) {
            f = spacing.get(i);
        } else {
            f = 0.0f;
        }
        Spacing spacing2 = this.mBorderAlpha;
        if (spacing2 != null) {
            f2 = spacing2.get(i);
        } else {
            f2 = 255.0f;
        }
        return colorFromAlphaAndRGBComponents(f2, f);
    }

    private BorderStyle getBorderStyleWithDefaultSolid(int i) {
        BorderStyle[] borderStyleArr = this.mBorderStyle;
        if (borderStyleArr != null) {
            BorderStyle borderStyle = borderStyleArr[i];
            if (borderStyle == null) {
                BorderStyle borderStyle2 = borderStyleArr[8];
                if (borderStyle2 != null) {
                    return borderStyle2;
                }
            } else {
                return borderStyle;
            }
        }
        if (this.mContext.getCssAlignWithLegacyW3c()) {
            return BorderStyle.NONE;
        }
        return BorderStyle.SOLID;
    }

    private int getBorderWidth(int i) {
        Spacing spacing = this.mBorderWidth;
        if (spacing == null) {
            return 0;
        }
        float f = spacing.get(i);
        if (MeasureUtils.isUndefined(f)) {
            return -1;
        }
        return Math.round(f);
    }

    public BorderStyle getBorderStyle(int i) {
        BorderStyle[] borderStyleArr;
        if (i <= 8 && i >= 0 && (borderStyleArr = this.mBorderStyle) != null) {
            BorderStyle borderStyle = borderStyleArr[i];
            if (borderStyle != null) {
                return borderStyle;
            }
            return borderStyleArr[8];
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Path path;
        if (this.mBorderCornerRadii != null && updatePath() && (path = this.mPathForBorderRadiusOutline) != null) {
            outline.setConvexPath(path);
        } else {
            outline.setRect(getBounds());
        }
    }

    private void drawRectangularRect(Canvas canvas) {
        int layerClip = this.mLayerManager.getLayerClip();
        if (layerClip == 1) {
            canvas.drawRect(getBounds(), this.mPaint);
        } else if (layerClip == 0) {
            canvas.drawRect(this.mPaddingBox, this.mPaint);
        } else {
            canvas.drawRect(this.mContentBox, this.mPaint);
        }
    }

    private void drawRoundedRect(Canvas canvas) {
        RoundRectPath roundRectPath;
        RoundRectPath roundRectPath2;
        int layerClip = this.mLayerManager.getLayerClip();
        if (layerClip == 1) {
            if (hasTransparentBorder() && (roundRectPath2 = this.mOuterClipPathForBorderRadius) != null) {
                roundRectPath2.drawToCanvas(canvas, this.mPaint);
                return;
            }
            RoundRectPath roundRectPath3 = this.mInnerClipPathForBorderRadius;
            if (roundRectPath3 == null) {
                return;
            }
            roundRectPath3.drawToCanvas(canvas, this.mPaint);
            return;
        }
        if (layerClip == 0 && (roundRectPath = this.mInnerClipPathForBorderRadius) != null) {
            roundRectPath.drawToCanvas(canvas, this.mPaint);
        } else {
            canvas.drawRect(this.mContentBox, this.mPaint);
        }
    }

    private boolean isBorderColorDefined(int i) {
        float f;
        Spacing spacing = this.mBorderRGB;
        float f2 = 1.0E21f;
        if (spacing != null) {
            f = spacing.get(i);
        } else {
            f = 1.0E21f;
        }
        Spacing spacing2 = this.mBorderAlpha;
        if (spacing2 != null) {
            f2 = spacing2.get(i);
        }
        if (!MeasureUtils.isUndefined(f) && !MeasureUtils.isUndefined(f2)) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mPaddingWidthChanged || this.mBorderWidthChanged) {
            updateContentBox();
            this.mBorderWidthChanged = false;
            this.mPaddingWidthChanged = false;
        }
        drawBackGround(canvas);
        BorderRadius borderRadius = this.mBorderCornerRadii;
        if (borderRadius != null && borderRadius.hasRoundedBorders()) {
            drawRoundedBorders(canvas);
        } else {
            drawRectangularBorders(canvas);
        }
        UIShadowProxy.InsetDrawer insetDrawer = this.mBoxShadowInsetDrawer;
        if (insetDrawer != null) {
            insetDrawer.draw(canvas);
        }
    }

    public void drawBackGround(Canvas canvas) {
        Path path;
        boolean z;
        int iMultiplyColorAlpha = ColorUtil.multiplyColorAlpha(this.mColor, this.mAlpha);
        if (Color.alpha(iMultiplyColorAlpha) != 0) {
            this.mPaint.setColor(iMultiplyColorAlpha);
            this.mPaint.setStyle(Paint.Style.FILL);
            BorderRadius borderRadius = this.mBorderCornerRadii;
            if (borderRadius != null && borderRadius.hasRoundedBorders()) {
                if (updatePath()) {
                    drawRoundedRect(canvas);
                }
            } else {
                drawRectangularRect(canvas);
            }
        }
        if (this.mLayerManager.hasImageLayers()) {
            canvas.save();
            RectF rectF = new RectF(getBounds());
            RectF rectF2 = new RectF(this.mPaddingBox);
            RectF rectF3 = new RectF(this.mContentBox);
            if (this.mBorderCornerRadii != null) {
                updatePath();
            }
            RoundRectPath roundRectPath = this.mOuterClipPathForBorderRadius;
            Path path2 = null;
            if (roundRectPath != null) {
                path = roundRectPath.path;
            } else {
                path = null;
            }
            RoundRectPath roundRectPath2 = this.mInnerClipPathForBorderRadius;
            if (roundRectPath2 != null) {
                path2 = roundRectPath2.path;
            }
            T t2 = this.mLayerManager;
            if (this.mBorderWidth != null) {
                z = true;
            } else {
                z = false;
            }
            t2.draw(canvas, rectF, rectF2, rectF3, rectF, path, path2, z);
            canvas.restore();
        }
    }

    private void drawRectangularBorders(Canvas canvas) {
        int i;
        int i2;
        int i3;
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        int iCalcBorderMeasureWidth = calcBorderMeasureWidth(directionAwareBorderInsets.left);
        int iCalcBorderMeasureWidth2 = calcBorderMeasureWidth(directionAwareBorderInsets.top);
        int iCalcBorderMeasureWidth3 = calcBorderMeasureWidth(directionAwareBorderInsets.right);
        int iCalcBorderMeasureWidth4 = calcBorderMeasureWidth(directionAwareBorderInsets.bottom);
        if (iCalcBorderMeasureWidth > 0 || iCalcBorderMeasureWidth3 > 0 || iCalcBorderMeasureWidth2 > 0 || iCalcBorderMeasureWidth4 > 0) {
            Rect bounds = getBounds();
            int borderColor = getBorderColor(0);
            int borderColor2 = getBorderColor(1);
            int borderColor3 = getBorderColor(2);
            int borderColor4 = getBorderColor(3);
            int i4 = bounds.left;
            int i5 = bounds.top;
            this.mPaint.setAntiAlias(false);
            this.mPaint.setStyle(Paint.Style.STROKE);
            int iFastBorderCompatibleColorOrZero = fastBorderCompatibleColorOrZero(iCalcBorderMeasureWidth, iCalcBorderMeasureWidth2, iCalcBorderMeasureWidth3, iCalcBorderMeasureWidth4, borderColor, borderColor2, borderColor3, borderColor4);
            Canvas canvas2 = canvas;
            if (iFastBorderCompatibleColorOrZero != 0 && toDrawBorderUseSameStyle()) {
                if (Color.alpha(iFastBorderCompatibleColorOrZero) != 0) {
                    int i6 = bounds.right;
                    int i7 = bounds.bottom;
                    BorderStyle borderStyleWithDefaultSolid = getBorderStyleWithDefaultSolid(0);
                    if (iCalcBorderMeasureWidth2 > 0) {
                        float f = iCalcBorderMeasureWidth2;
                        float f2 = i5 + (f * 0.5f);
                        if (iCalcBorderMeasureWidth3 > 0) {
                            i3 = iCalcBorderMeasureWidth3;
                        } else {
                            i3 = 0;
                        }
                        borderStyleWithDefaultSolid.strokeBorderLine(canvas2, this.mPaint, 1, directionAwareBorderInsets.top, iFastBorderCompatibleColorOrZero, i4, f2, i6 - i3, f2, i6 - i4, f);
                    }
                    if (iCalcBorderMeasureWidth3 > 0) {
                        float f3 = iCalcBorderMeasureWidth3;
                        float f4 = i6 - (f3 * 0.5f);
                        if (iCalcBorderMeasureWidth4 > 0) {
                            i2 = iCalcBorderMeasureWidth4;
                        } else {
                            i2 = 0;
                        }
                        borderStyleWithDefaultSolid.strokeBorderLine(canvas2, this.mPaint, 2, directionAwareBorderInsets.right, iFastBorderCompatibleColorOrZero, f4, i5, f4, i7 - i2, i7 - i5, f3);
                    }
                    if (iCalcBorderMeasureWidth4 > 0) {
                        float f5 = iCalcBorderMeasureWidth4;
                        float f6 = i7 - (f5 * 0.5f);
                        if (iCalcBorderMeasureWidth > 0) {
                            i = iCalcBorderMeasureWidth;
                        } else {
                            i = 0;
                        }
                        borderStyleWithDefaultSolid.strokeBorderLine(canvas2, this.mPaint, 3, directionAwareBorderInsets.bottom, iFastBorderCompatibleColorOrZero, i6, f6, i + i4, f6, i6 - i4, f5);
                    }
                    if (iCalcBorderMeasureWidth > 0) {
                        float f7 = iCalcBorderMeasureWidth;
                        float f8 = i4 + (0.5f * f7);
                        if (iCalcBorderMeasureWidth2 <= 0) {
                            iCalcBorderMeasureWidth2 = 0;
                        }
                        borderStyleWithDefaultSolid.strokeBorderLine(canvas2, this.mPaint, 0, directionAwareBorderInsets.left, iFastBorderCompatibleColorOrZero, f8, i7, f8, i5 + iCalcBorderMeasureWidth2, i7 - i5, f7);
                    }
                }
            } else {
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (iCalcBorderMeasureWidth2 > 0 && Color.alpha(borderColor2) != 0) {
                    float f9 = i4;
                    float f10 = i5;
                    float f11 = i5 + iCalcBorderMeasureWidth2;
                    int i8 = i4 + iWidth;
                    float f12 = i8 - iCalcBorderMeasureWidth3;
                    float f13 = i8;
                    float f14 = iCalcBorderMeasureWidth2;
                    float f15 = f10 + (f14 * 0.5f);
                    canvas2.save();
                    clipQuadrilateral(canvas2, f9, f10, i4 + iCalcBorderMeasureWidth, f11, f12, f11, f13, f10, false);
                    getBorderStyleWithDefaultSolid(1).strokeBorderLine(canvas2, this.mPaint, 1, directionAwareBorderInsets.top, borderColor2, f9, f15, f13, f15, iWidth, f14);
                    canvas2.restore();
                }
                if (iCalcBorderMeasureWidth3 > 0 && Color.alpha(borderColor3) != 0) {
                    int i9 = i4 + iWidth;
                    float f16 = i9;
                    float f17 = i5;
                    float f18 = i5 + iHeight;
                    float f19 = i9 - iCalcBorderMeasureWidth3;
                    float f20 = iCalcBorderMeasureWidth3;
                    float f21 = f16 - (f20 * 0.5f);
                    canvas2.save();
                    canvas2 = canvas2;
                    clipQuadrilateral(canvas2, f16, f17, f16, f18, f19, r11 - iCalcBorderMeasureWidth4, f19, i5 + iCalcBorderMeasureWidth2, false);
                    getBorderStyleWithDefaultSolid(2).strokeBorderLine(canvas2, this.mPaint, 2, directionAwareBorderInsets.right, borderColor3, f21, f17, f21, f18, iHeight, f20);
                    canvas2.restore();
                }
                if (iCalcBorderMeasureWidth4 > 0 && Color.alpha(borderColor4) != 0) {
                    float f22 = i4;
                    int i10 = i5 + iHeight;
                    float f23 = i10;
                    int i11 = i4 + iWidth;
                    float f24 = i11;
                    float f25 = i11 - iCalcBorderMeasureWidth3;
                    float f26 = i10 - iCalcBorderMeasureWidth4;
                    float f27 = iCalcBorderMeasureWidth4;
                    float f28 = f23 - (f27 * 0.5f);
                    canvas2.save();
                    canvas2 = canvas2;
                    clipQuadrilateral(canvas2, f22, f23, f24, f23, f25, f26, i4 + iCalcBorderMeasureWidth, f26, false);
                    getBorderStyleWithDefaultSolid(3).strokeBorderLine(canvas2, this.mPaint, 3, directionAwareBorderInsets.bottom, borderColor4, f24, f28, f22, f28, iWidth, f27);
                    canvas2.restore();
                }
                if (iCalcBorderMeasureWidth > 0 && Color.alpha(borderColor) != 0) {
                    float f29 = i4;
                    float f30 = i5;
                    float f31 = i4 + iCalcBorderMeasureWidth;
                    float f32 = iCalcBorderMeasureWidth2 + i5;
                    int i12 = i5 + iHeight;
                    float f33 = i12 - iCalcBorderMeasureWidth4;
                    float f34 = i12;
                    float f35 = iCalcBorderMeasureWidth;
                    float f36 = f29 + (0.5f * f35);
                    canvas2.save();
                    Canvas canvas3 = canvas2;
                    clipQuadrilateral(canvas3, f29, f30, f31, f32, f31, f33, f29, f34, false);
                    getBorderStyleWithDefaultSolid(0).strokeBorderLine(canvas3, this.mPaint, 0, directionAwareBorderInsets.left, borderColor, f36, f34, f36, f30, iHeight, f35);
                    canvas3.restore();
                }
            }
        }
        this.mPaint.setAntiAlias(true);
    }

    private void drawRoundedBorders(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!updatePath()) {
            return;
        }
        canvas.save();
        RectF directionAwareBorderInsets = getDirectionAwareBorderInsets();
        int iCalcBorderMeasureWidth = calcBorderMeasureWidth(directionAwareBorderInsets.left);
        int iCalcBorderMeasureWidth2 = calcBorderMeasureWidth(directionAwareBorderInsets.top);
        int iCalcBorderMeasureWidth3 = calcBorderMeasureWidth(directionAwareBorderInsets.right);
        int iCalcBorderMeasureWidth4 = calcBorderMeasureWidth(directionAwareBorderInsets.bottom);
        if (iCalcBorderMeasureWidth2 > 0 || iCalcBorderMeasureWidth4 > 0 || iCalcBorderMeasureWidth > 0 || iCalcBorderMeasureWidth3 > 0) {
            int borderColor = getBorderColor(8);
            boolean z6 = false;
            int borderColor2 = getBorderColor(0);
            if (borderColor2 == getBorderColor(2) && borderColor2 == getBorderColor(1) && borderColor2 == getBorderColor(3)) {
                z = true;
            } else {
                z = false;
                borderColor2 = borderColor;
            }
            if (iCalcBorderMeasureWidth2 == iCalcBorderMeasureWidth && iCalcBorderMeasureWidth4 == iCalcBorderMeasureWidth && iCalcBorderMeasureWidth3 == iCalcBorderMeasureWidth) {
                z2 = true;
                if (z && toDrawBorderUseSameStyle() && iCalcBorderMeasureWidth > 0) {
                    float f3 = iCalcBorderMeasureWidth;
                    strokeCenterDrawPath(canvas, 1, borderColor2, f3, f3);
                }
            } else {
                z2 = false;
            }
            int borderColor3 = getBorderColor(0);
            int borderColor4 = getBorderColor(1);
            int borderColor5 = getBorderColor(2);
            int borderColor6 = getBorderColor(3);
            RectF rectF = this.mOuterClipPathForBorderRadius.rect;
            float f4 = rectF.left;
            float f5 = rectF.right;
            float f6 = rectF.top;
            float f7 = rectF.bottom;
            if (iCalcBorderMeasureWidth2 > 0 && Color.alpha(borderColor4) != 0) {
                PointF pointF = this.mInnerTopLeftCorner;
                float f8 = pointF.x;
                float f9 = pointF.y;
                PointF pointF2 = this.mInnerTopRightCorner;
                float f10 = pointF2.x;
                float f11 = pointF2.y;
                float fMax = directionAwareBorderInsets.top;
                if (!z2) {
                    fMax = Math.max(fMax, Math.max(directionAwareBorderInsets.left, directionAwareBorderInsets.right));
                    if (fMax - Math.min(directionAwareBorderInsets.left, directionAwareBorderInsets.right) >= 2.0f) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                canvas.save();
                f = f6;
                f2 = f4;
                i = 0;
                clipQuadrilateral(canvas, f4, f6, f8, f9, f10, f11, f5, f6, z6);
                strokeCenterDrawPath(canvas, 1, borderColor4, directionAwareBorderInsets.top, fMax);
                canvas.restore();
            } else {
                f = f6;
                f2 = f4;
                i = 0;
            }
            if (iCalcBorderMeasureWidth3 > 0 && Color.alpha(borderColor5) != 0) {
                PointF pointF3 = this.mInnerTopRightCorner;
                float f12 = pointF3.x;
                float f13 = pointF3.y;
                PointF pointF4 = this.mInnerBottomRightCorner;
                float f14 = pointF4.x;
                float f15 = pointF4.y;
                float fMax2 = directionAwareBorderInsets.right;
                if (!z2) {
                    fMax2 = Math.max(fMax2, Math.max(directionAwareBorderInsets.top, directionAwareBorderInsets.bottom));
                    if (fMax2 - Math.min(directionAwareBorderInsets.top, directionAwareBorderInsets.bottom) >= 2.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                canvas.save();
                clipQuadrilateral(canvas, f5, f, f12, f13, f14, f15, f5, f7, z5);
                strokeCenterDrawPath(canvas, 2, borderColor5, directionAwareBorderInsets.right, fMax2);
                canvas.restore();
            }
            if (iCalcBorderMeasureWidth4 > 0 && Color.alpha(borderColor6) != 0) {
                PointF pointF5 = this.mInnerBottomLeftCorner;
                float f16 = pointF5.x;
                float f17 = pointF5.y;
                PointF pointF6 = this.mInnerBottomRightCorner;
                float f18 = pointF6.x;
                float f19 = pointF6.y;
                float fMax3 = directionAwareBorderInsets.bottom;
                if (!z2) {
                    fMax3 = Math.max(fMax3, Math.max(directionAwareBorderInsets.left, directionAwareBorderInsets.right));
                    if (fMax3 - Math.min(directionAwareBorderInsets.left, directionAwareBorderInsets.right) >= 2.0f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                canvas.save();
                clipQuadrilateral(canvas, f2, f7, f16, f17, f18, f19, f5, f7, z4);
                strokeCenterDrawPath(canvas, 3, borderColor6, directionAwareBorderInsets.bottom, fMax3);
                canvas.restore();
            }
            if (iCalcBorderMeasureWidth > 0 && Color.alpha(borderColor3) != 0) {
                PointF pointF7 = this.mInnerTopLeftCorner;
                float f20 = pointF7.x;
                float f21 = pointF7.y;
                PointF pointF8 = this.mInnerBottomLeftCorner;
                float f22 = pointF8.x;
                float f23 = pointF8.y;
                float fMax4 = directionAwareBorderInsets.left;
                if (!z2) {
                    fMax4 = Math.max(fMax4, Math.max(directionAwareBorderInsets.top, directionAwareBorderInsets.bottom));
                    if (fMax4 - Math.min(directionAwareBorderInsets.top, directionAwareBorderInsets.bottom) >= 2.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                canvas.save();
                clipQuadrilateral(canvas, f2, f, f20, f21, f22, f23, f2, f7, z3);
                strokeCenterDrawPath(canvas, i, borderColor3, directionAwareBorderInsets.left, fMax4);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LayerDrawable
    public boolean setBorderWidth(int i, float f) {
        boolean borderWidth = super.setBorderWidth(i, f);
        if (borderWidth) {
            this.mNeedUpdatePathForBorderRadius = true;
            this.mBorderWidthChanged = true;
        }
        return borderWidth;
    }

    public BackgroundDrawable(LynxContext lynxContext, float f) {
        super(lynxContext, f);
        this.mNeedUpdatePathForBorderRadius = true;
        this.mPaint = new Paint(1);
        this.mColor = 0;
        this.mAlpha = 255;
    }

    private void setBorderAlpha(int i, float f) {
        if (this.mBorderAlpha == null) {
            this.mBorderAlpha = new Spacing(255.0f);
        }
        this.mBorderAlpha.set(i, f);
    }

    private void setBorderRGB(int i, float f) {
        if (this.mBorderRGB == null) {
            this.mBorderRGB = new Spacing(0.0f);
        }
        this.mBorderRGB.set(i, f);
    }

    public void setBorderStyle(int i, int i2) {
        if (i <= 8 && i >= 0) {
            if (this.mBorderStyle == null) {
                this.mBorderStyle = new BorderStyle[9];
            }
            try {
                BorderStyle borderStyle = BorderStyle.parse(i2);
                BorderStyle[] borderStyleArr = this.mBorderStyle;
                if (borderStyleArr[i] != borderStyle) {
                    borderStyleArr[i] = borderStyle;
                    invalidateSelf();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void setBorderRadiusCorner(int i, BorderRadius.Corner corner) {
        if (i > 0 && i <= 8) {
            BorderRadius borderRadius = this.mBorderCornerRadii;
            if (borderRadius == null) {
                this.mBorderCornerRadii = new BorderRadius();
                updateCornerRadii();
            } else {
                borderRadius.clearCache();
            }
            if (this.mBorderCornerRadii.setCorner(i - 1, corner)) {
                this.mNeedUpdatePathForBorderRadius = true;
                invalidateSelf();
            }
        }
    }

    public void setBorderColor(int i, float f, float f2) {
        setBorderRGB(i, f);
        setBorderAlpha(i, f2);
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LayerDrawable
    public boolean setPaddingWidth(float f, float f2, float f3, float f4) {
        boolean paddingWidth = super.setPaddingWidth(f, f2, f3, f4);
        if (paddingWidth) {
            this.mNeedUpdatePathForBorderRadius = true;
            this.mPaddingWidthChanged = true;
        }
        return paddingWidth;
    }

    private void updateCachePath(RoundRectPath.Pos pos, Rect rect, float[] fArr, RectF rectF) {
        RoundRectPath roundRectPath;
        if (pos != null && fArr != null) {
            try {
                Map<RoundRectPath.Pos, RoundRectPath> map = this.mPathCache;
                if (map != null) {
                    roundRectPath = map.get(pos);
                    if (roundRectPath == null) {
                    }
                    roundRectPath.updateValue(rect, fArr, rectF, pos.getOffset(), true);
                }
                this.mPathCache = new HashMap();
                roundRectPath = new RoundRectPath();
                this.mPathCache.put(pos, roundRectPath);
                roundRectPath.updateValue(rect, fArr, rectF, pos.getOffset(), true);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCachePath exception:");
                sb.append(e.toString());
                LLog.e("BackgroundDrawable", StringBuilderCache.release(sb));
            }
        }
    }

    private void strokeCenterDrawPath(Canvas canvas, int i, int i2, float f, float f2) {
        BorderStyle borderStyle;
        int iDarkenColor = i2;
        BorderStyle[] borderStyleArr = this.mBorderStyle;
        if (borderStyleArr == null || ((borderStyle = borderStyleArr[i]) == null && (borderStyle = borderStyleArr[8]) == null)) {
            if (this.mContext.getCssAlignWithLegacyW3c()) {
                borderStyle = BorderStyle.NONE;
            } else {
                borderStyle = BorderStyle.SOLID;
            }
        }
        this.mPathEffectForBorderStyle = null;
        switch (AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$utils$BorderStyle[borderStyle.ordinal()]) {
            case 1:
            case 2:
                return;
            case 3:
            case 4:
                this.mPathEffectForBorderStyle = borderStyle.getPathEffect(f);
                break;
            case 6:
                if (i == 1 || i == 0) {
                    iDarkenColor = darkenColor(iDarkenColor);
                    break;
                }
            case 7:
                if (i == 3 || i == 2) {
                    iDarkenColor = darkenColor(iDarkenColor);
                    break;
                }
                break;
            case 8:
                strokeCenterDrawPathMoreLines(canvas, i, f / 3.0f, iDarkenColor, iDarkenColor, true);
                return;
            case 9:
                strokeCenterDrawPathMoreLines(canvas, i, f / 2.0f, iDarkenColor, darkenColor(iDarkenColor), false);
                return;
            case 10:
                strokeCenterDrawPathMoreLines(canvas, i, f / 2.0f, darkenColor(iDarkenColor), iDarkenColor, false);
                return;
        }
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(ColorUtil.multiplyColorAlpha(iDarkenColor, this.mAlpha));
        this.mPaint.setStrokeWidth(f2);
        this.mPaint.setPathEffect(this.mPathEffectForBorderStyle);
        this.mPaint.setAntiAlias(true);
        RoundRectPath pathFromCache = getPathFromCache(RoundRectPath.Pos.CENTER);
        if (pathFromCache != null) {
            pathFromCache.drawToCanvas(canvas, this.mPaint);
        }
        this.mPaint.setPathEffect(null);
    }

    private void strokeCenterDrawPathMoreLines(Canvas canvas, int i, float f, int i2, int i3, boolean z) {
        int i4;
        RoundRectPath.Pos pos;
        RoundRectPath.Pos pos2;
        this.mPaint.setPathEffect(null);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(f);
        boolean z2 = true;
        if (i != 1 && i != 0) {
            z2 = false;
        }
        Paint paint = this.mPaint;
        if (z2) {
            i4 = i3;
        } else {
            i4 = i2;
        }
        paint.setColor(ColorUtil.multiplyColorAlpha(i4, this.mAlpha));
        if (z) {
            pos = RoundRectPath.Pos.OUTER3;
        } else {
            pos = RoundRectPath.Pos.OUTER2;
        }
        RoundRectPath pathFromCache = getPathFromCache(pos);
        if (pathFromCache != null) {
            pathFromCache.drawToCanvas(canvas, this.mPaint);
        }
        Paint paint2 = this.mPaint;
        if (!z2) {
            i2 = i3;
        }
        paint2.setColor(ColorUtil.multiplyColorAlpha(i2, this.mAlpha));
        if (z) {
            pos2 = RoundRectPath.Pos.INNER3;
        } else {
            pos2 = RoundRectPath.Pos.INNER2;
        }
        RoundRectPath pathFromCache2 = getPathFromCache(pos2);
        if (pathFromCache2 != null) {
            pathFromCache2.drawToCanvas(canvas, this.mPaint);
        }
    }

    public static void getEllipseIntersectionWithLine(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double dAbs = Math.abs(d3 - d) / 2.0d;
        double dAbs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = dAbs2 * dAbs2;
        double d16 = dAbs * dAbs;
        double d17 = d15 + (d16 * d13 * d13);
        double d18 = dAbs * 2.0d * dAbs * d14 * d13;
        double d19 = (-(d16 * ((d14 * d14) - d15))) / d17;
        double d20 = d17 * 2.0d;
        double dSqrt = ((-d18) / d20) - Math.sqrt(d19 + Math.pow(d18 / d20, 2.0d));
        double d21 = (d13 * dSqrt) + d14;
        double d22 = dSqrt + d9;
        double d23 = d21 + d10;
        if (!Double.isNaN(d22) && !Double.isNaN(d23)) {
            pointF.x = (float) d22;
            pointF.y = (float) d23;
        }
    }

    private void clipQuadrilateral(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        if (z) {
            RoundRectPath roundRectPath = this.mOuterClipPathForBorderRadius;
            if (roundRectPath != null) {
                canvas.clipPath(roundRectPath.path, Region.Op.INTERSECT);
            }
            RoundRectPath roundRectPath2 = this.mInnerClipPathForBorderRadius;
            if (roundRectPath2 != null) {
                canvas.clipPath(roundRectPath2.path, Region.Op.DIFFERENCE);
            }
        }
        if (this.mPathForBorder == null) {
            this.mPathForBorder = new Path();
        }
        this.mPathForBorder.reset();
        this.mPathForBorder.moveTo(f, f2);
        this.mPathForBorder.lineTo(f3, f4);
        this.mPathForBorder.lineTo(f5, f6);
        this.mPathForBorder.lineTo(f7, f8);
        this.mPathForBorder.lineTo(f, f2);
        canvas.clipPath(this.mPathForBorder);
    }
}
