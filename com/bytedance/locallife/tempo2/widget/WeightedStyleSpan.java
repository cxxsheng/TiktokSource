package com.bytedance.locallife.tempo2.widget;

import X.C1869840yeJ;
import X.C1870590yfW;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.collection.RenamedLruCache;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class WeightedStyleSpan extends MetricAffectingSpan {
    public final Integer a;

    public WeightedStyleSpan(Integer num) {
        this.a = num;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        LIZ(ds);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        LIZ(paint);
    }

    public final void LIZ(final TextPaint textPaint) {
        Typeface typefaceDefaultFromStyle;
        int iIntValue;
        final Typeface typeface = textPaint.getTypeface();
        if (typeface == null) {
            typeface = Typeface.defaultFromStyle(0);
        }
        Integer num = this.a;
        if (num != null && 1 <= (iIntValue = num.intValue() / 100) && iIntValue < 10 && Build.VERSION.SDK_INT >= 28) {
            RenamedLruCache<String, ProtoTree> renamedLruCache = C1869840yeJ.LJFF;
            typefaceDefaultFromStyle = C1870590yfW.LIZ(this.a.intValue(), new Function0<Typeface>() { // from class: com.bytedance.locallife.tempo2.widget.WeightedStyleSpan$apply$newTypeface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Typeface invoke() {
                    int weight = typeface.getWeight();
                    Integer num2 = this.a;
                    if (num2 != null && weight == num2.intValue()) {
                        Typeface typeface2 = typeface;
                        Intrinsics.checkNotNullExpressionValue(typeface2, "{\n                    typeface\n                }");
                        return typeface2;
                    }
                    Typeface typeface3 = typeface;
                    int iIntValue2 = this.a.intValue();
                    Typeface typeface4 = textPaint.getTypeface();
                    boolean z = false;
                    if (typeface4 != null && typeface4.getStyle() == 2) {
                        z = true;
                    }
                    Typeface typefaceCreate = Typeface.create(typeface3, iIntValue2, z);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate, "{\n                    Ty…      )\n                }");
                    return typefaceCreate;
                }
            });
        } else {
            Integer num2 = this.a;
            if (num2 != null && num2.intValue() >= 600) {
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            } else {
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            }
        }
        textPaint.setTypeface(typefaceDefaultFromStyle);
    }
}
