package com.bytedance.ies.nlemediajava;

import X.C1096050eWG;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TextProperty {
    public final FloatArrayValue backgroundColor;
    public FloatArrayValue boundingBoxWithoutRotate;
    public final FloatArrayValue outlineColor;
    public final DoubleValue outlineWidth;
    public final FloatArrayValue position;
    public final DoubleValue rotation;
    public final FloatArrayValue scale;
    public final FloatArrayValue shadowColor;
    public final FloatArrayValue shadowOffset;
    public final DoubleValue shadowSmoothing;
    public final FloatArrayValue textColor;

    private Object[] getObjects() {
        return new Object[]{this.position, this.scale, this.rotation, this.textColor, this.backgroundColor, this.shadowColor, this.shadowSmoothing, this.shadowOffset, this.outlineWidth, this.outlineColor, this.boundingBoxWithoutRotate};
    }

    public final TextProperty copy(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, FloatArrayValue textColor, FloatArrayValue backgroundColor, FloatArrayValue shadowColor, DoubleValue shadowSmoothing, FloatArrayValue shadowOffset, DoubleValue outlineWidth, FloatArrayValue outlineColor, FloatArrayValue boundingBoxWithoutRotate) {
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

    public final FloatArrayValue getBackgroundColor() {
        return this.backgroundColor;
    }

    public final FloatArrayValue getBoundingBoxWithoutRotate() {
        return this.boundingBoxWithoutRotate;
    }

    public final FloatArrayValue getOutlineColor() {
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

    public final FloatArrayValue getShadowColor() {
        return this.shadowColor;
    }

    public final FloatArrayValue getShadowOffset() {
        return this.shadowOffset;
    }

    public final DoubleValue getShadowSmoothing() {
        return this.shadowSmoothing;
    }

    public final FloatArrayValue getTextColor() {
        return this.textColor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextProperty() {
        Float fValueOf = Float.valueOf(0.0f);
        this(new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(1.0f)})), C1096050eWG.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf})), new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf})), C1096050eWG.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf})), C1096050eWG.LIZ, new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf})), new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public final void setBoundingBoxWithoutRotate(FloatArrayValue floatArrayValue) {
        Intrinsics.checkNotNullParameter(floatArrayValue, "<set-?>");
        this.boundingBoxWithoutRotate = floatArrayValue;
    }

    public TextProperty(NLESegmentTextSticker segment, NLETrackSlot slot, NLEMatrix nLEMatrix) {
        float fLJIIL;
        float fLJIILIIL;
        Float fValueOf;
        Float fValueOf2;
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Float[] fArr = new Float[2];
        if (nLEMatrix != null && (fValueOf2 = Float.valueOf(nLEMatrix.LIZJ())) != null) {
            fLJIIL = fValueOf2.floatValue();
        } else {
            fLJIIL = slot.LJIIL();
        }
        fArr[0] = Float.valueOf(fLJIIL);
        if (nLEMatrix != null && (fValueOf = Float.valueOf(nLEMatrix.LIZLLL())) != null) {
            fLJIILIIL = fValueOf.floatValue();
        } else {
            fLJIILIIL = slot.LJIILIIL();
        }
        fArr[1] = Float.valueOf(fLJIILIIL);
        FloatArrayValue floatArrayValue = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) fArr));
        FloatArrayValue floatArrayValue2 = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(slot.LJIIJ()), Float.valueOf(slot.LJIIJ())}));
        DoubleValue doubleValue = new DoubleValue(slot.LJIIIZ());
        ArrayList arrayListNLEStyText_ARGB2RGBA = NLEEditorJniJNI.NLEStyText_ARGB2RGBA(segment.LJIIJJI().LJIJ());
        Intrinsics.checkNotNullExpressionValue(arrayListNLEStyText_ARGB2RGBA, "ARGB2RGBA(segment.style.textColor)");
        FloatArrayValue floatArrayValue3 = new FloatArrayValue(arrayListNLEStyText_ARGB2RGBA);
        ArrayList arrayListNLEStyText_ARGB2RGBA2 = NLEEditorJniJNI.NLEStyText_ARGB2RGBA(segment.LJIIJJI().LIZJ());
        Intrinsics.checkNotNullExpressionValue(arrayListNLEStyText_ARGB2RGBA2, "ARGB2RGBA(segment.style.backgroundColor)");
        FloatArrayValue floatArrayValue4 = new FloatArrayValue(arrayListNLEStyText_ARGB2RGBA2);
        ArrayList arrayListNLEStyText_ARGB2RGBA3 = NLEEditorJniJNI.NLEStyText_ARGB2RGBA(segment.LJIIJJI().LJIILJJIL());
        Intrinsics.checkNotNullExpressionValue(arrayListNLEStyText_ARGB2RGBA3, "ARGB2RGBA(segment.style.shadowColor)");
        FloatArrayValue floatArrayValue5 = new FloatArrayValue(arrayListNLEStyText_ARGB2RGBA3);
        DoubleValue doubleValue2 = new DoubleValue(segment.LJIIJJI().LJIIZILJ() / 18.0f);
        FloatArrayValue floatArrayValue6 = new FloatArrayValue(CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(segment.LJIIJJI().LJIILL() / 18.0f), Float.valueOf(segment.LJIIJJI().LJIILLIIL() / 18.0f)}));
        DoubleValue doubleValue3 = new DoubleValue(segment.LJIIJJI().LJIILIIL());
        ArrayList arrayListNLEStyText_ARGB2RGBA4 = NLEEditorJniJNI.NLEStyText_ARGB2RGBA(segment.LJIIJJI().LJIIL());
        Intrinsics.checkNotNullExpressionValue(arrayListNLEStyText_ARGB2RGBA4, "ARGB2RGBA(segment.style.outlineColor)");
        FloatArrayValue floatArrayValue7 = new FloatArrayValue(arrayListNLEStyText_ARGB2RGBA4);
        Float.valueOf(0.0f);
        this(floatArrayValue, floatArrayValue2, doubleValue, floatArrayValue3, floatArrayValue4, floatArrayValue5, doubleValue2, floatArrayValue6, doubleValue3, floatArrayValue7, new FloatArrayValue(CollectionsKt__CollectionsKt.emptyList()));
    }

    public TextProperty(FloatArrayValue position, FloatArrayValue scale, DoubleValue rotation, FloatArrayValue textColor, FloatArrayValue backgroundColor, FloatArrayValue shadowColor, DoubleValue shadowSmoothing, FloatArrayValue shadowOffset, DoubleValue outlineWidth, FloatArrayValue outlineColor, FloatArrayValue boundingBoxWithoutRotate) {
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
