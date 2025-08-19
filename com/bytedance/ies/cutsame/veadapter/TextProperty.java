package com.bytedance.ies.cutsame.veadapter;

import X.AbstractC2389101IXp;
import X.C2389111IXq;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextKeyframe;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class TextProperty extends AbstractC2389101IXp {
    public final ColorValue backgroundColor;
    public FloatArrayValue boundingBoxWithoutRotate;
    public final ColorValue outlineColor;
    public final DoubleValue outlineWidth;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final FloatArrayValue scale;
    public final ColorValue shadowColor;
    public final FloatArrayValue shadowOffset;
    public final DoubleValue shadowSmoothing;
    public final ColorValue textColor;

    private Object[] getObjects() {
        return new Object[]{this.position, this.scale, this.rotation, this.textColor, this.backgroundColor, this.shadowColor, this.shadowSmoothing, this.shadowOffset, this.outlineWidth, this.outlineColor, this.boundingBoxWithoutRotate};
    }

    public final TextProperty copy(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, ColorValue textColor, ColorValue backgroundColor, ColorValue shadowColor, DoubleValue shadowSmoothing, FloatArrayValue shadowOffset, DoubleValue outlineWidth, ColorValue outlineColor, FloatArrayValue boundingBoxWithoutRotate) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(shadowColor, "shadowColor");
        Intrinsics.checkNotNullParameter(shadowSmoothing, "shadowSmoothing");
        Intrinsics.checkNotNullParameter(shadowOffset, "shadowOffset");
        Intrinsics.checkNotNullParameter(outlineWidth, "outlineWidth");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
        Intrinsics.checkNotNullParameter(boundingBoxWithoutRotate, "boundingBoxWithoutRotate");
        return new TextProperty(position, scale, rotation, textColor, backgroundColor, shadowColor, shadowSmoothing, shadowOffset, outlineWidth, outlineColor, boundingBoxWithoutRotate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextProperty) {
            return CheckNpe.checkEqual(((TextProperty) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextProperty:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final ColorValue getBackgroundColor() {
        return this.backgroundColor;
    }

    public final FloatArrayValue getBoundingBoxWithoutRotate() {
        return this.boundingBoxWithoutRotate;
    }

    public final ColorValue getOutlineColor() {
        return this.outlineColor;
    }

    public final DoubleValue getOutlineWidth() {
        return this.outlineWidth;
    }

    public final FloatArrayValue getPosition() {
        return this.position;
    }

    public final DoubleValue getRotation() {
        return this.rotation;
    }

    public final FloatArrayValue getScale() {
        return this.scale;
    }

    public final ColorValue getShadowColor() {
        return this.shadowColor;
    }

    public final FloatArrayValue getShadowOffset() {
        return this.shadowOffset;
    }

    public final DoubleValue getShadowSmoothing() {
        return this.shadowSmoothing;
    }

    public final ColorValue getTextColor() {
        return this.textColor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextProperty() {
        Float fValueOf = Float.valueOf(0.0f);
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(1.0f)})), C2389111IXq.LIZ, new ColorValue("", 1.0d), new ColorValue("", 1.0d), new ColorValue("", 1.0d), C2389111IXq.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf})), C2389111IXq.LIZ, new ColorValue("", 1.0d), new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void setBoundingBoxWithoutRotate(FloatArrayValue floatArrayValue) {
        Intrinsics.checkNotNullParameter(floatArrayValue, "<set-?>");
        this.boundingBoxWithoutRotate = floatArrayValue;
    }

    public TextProperty(TextKeyframe frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        frame.LIZ();
        frame.LIZ();
        FloatArrayValue floatArrayValue = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) TextKeyframe.getPositionNative(frame.LIZJ).LIZIZ()), Float.valueOf((float) TextKeyframe.getPositionNative(frame.LIZJ).LIZJ())}));
        frame.LIZ();
        frame.LIZ();
        FloatArrayValue floatArrayValue2 = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) TextKeyframe.getScaleNative(frame.LIZJ).LIZIZ()), Float.valueOf((float) TextKeyframe.getScaleNative(frame.LIZJ).LIZJ())}));
        frame.LIZ();
        DoubleValue doubleValue = new DoubleValue(-TextKeyframe.getRotationNative(frame.LIZJ));
        frame.LIZ();
        String textColorNative = TextKeyframe.getTextColorNative(frame.LIZJ);
        Intrinsics.checkNotNullExpressionValue(textColorNative, "frame.textColor");
        frame.LIZ();
        ColorValue colorValue = new ColorValue(textColorNative, TextKeyframe.getTextAlphaNative(frame.LIZJ));
        frame.LIZ();
        String backgroundColorNative = TextKeyframe.getBackgroundColorNative(frame.LIZJ);
        Intrinsics.checkNotNullExpressionValue(backgroundColorNative, "frame.backgroundColor");
        frame.LIZ();
        ColorValue colorValue2 = new ColorValue(backgroundColorNative, TextKeyframe.getBackgroundAlphaNative(frame.LIZJ));
        frame.LIZ();
        String shadowColorNative = TextKeyframe.getShadowColorNative(frame.LIZJ);
        Intrinsics.checkNotNullExpressionValue(shadowColorNative, "frame.shadowColor");
        frame.LIZ();
        double textAlphaNative = TextKeyframe.getTextAlphaNative(frame.LIZJ);
        frame.LIZ();
        ColorValue colorValue3 = new ColorValue(shadowColorNative, textAlphaNative * TextKeyframe.getShadowAlphaNative(frame.LIZJ));
        frame.LIZ();
        double d = 18.0f;
        DoubleValue doubleValue2 = new DoubleValue(TextKeyframe.getShadowSmoothingNative(frame.LIZJ) / d);
        frame.LIZ();
        frame.LIZ();
        FloatArrayValue floatArrayValue3 = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) (TextKeyframe.getShadowPointNative(frame.LIZJ).LIZIZ() / 18)), Float.valueOf((float) (TextKeyframe.getShadowPointNative(frame.LIZJ).LIZJ() / d))}));
        frame.LIZ();
        DoubleValue doubleValue3 = new DoubleValue(TextKeyframe.getBorderWidthNative(frame.LIZJ));
        frame.LIZ();
        String borderColorNative = TextKeyframe.getBorderColorNative(frame.LIZJ);
        Intrinsics.checkNotNullExpressionValue(borderColorNative, "frame.borderColor");
        frame.LIZ();
        ColorValue colorValue4 = new ColorValue(borderColorNative, TextKeyframe.getTextAlphaNative(frame.LIZJ));
        Float.valueOf(0.0f);
        this(floatArrayValue, floatArrayValue2, doubleValue, colorValue, colorValue2, colorValue3, doubleValue2, floatArrayValue3, doubleValue3, colorValue4, new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public TextProperty(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, ColorValue textColor, ColorValue backgroundColor, ColorValue shadowColor, DoubleValue shadowSmoothing, FloatArrayValue shadowOffset, DoubleValue outlineWidth, ColorValue outlineColor, FloatArrayValue boundingBoxWithoutRotate) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(shadowColor, "shadowColor");
        Intrinsics.checkNotNullParameter(shadowSmoothing, "shadowSmoothing");
        Intrinsics.checkNotNullParameter(shadowOffset, "shadowOffset");
        Intrinsics.checkNotNullParameter(outlineWidth, "outlineWidth");
        Intrinsics.checkNotNullParameter(outlineColor, "outlineColor");
        Intrinsics.checkNotNullParameter(boundingBoxWithoutRotate, "boundingBoxWithoutRotate");
        this.position = position;
        this.scale = scale;
        this.rotation = rotation;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.shadowColor = shadowColor;
        this.shadowSmoothing = shadowSmoothing;
        this.shadowOffset = shadowOffset;
        this.outlineWidth = outlineWidth;
        this.outlineColor = outlineColor;
        this.boundingBoxWithoutRotate = boundingBoxWithoutRotate;
    }
}
