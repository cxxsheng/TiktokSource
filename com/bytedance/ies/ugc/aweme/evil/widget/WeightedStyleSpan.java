package com.bytedance.ies.ugc.aweme.evil.widget;

import X.C1870600yfX;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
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
        if (num != null && 1 <= (iIntValue = num.intValue() / 100) && 9 >= iIntValue && Build.VERSION.SDK_INT >= 28) {
            RenamedLruCache<Integer, Typeface> renamedLruCache = CacheController.LJ;
            typefaceDefaultFromStyle = C1870600yfX.LIZ(this.a.intValue(), new Function0<Typeface>() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.WeightedStyleSpan$apply$newTypeface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Typeface invoke() {
                    boolean z;
                    Typeface typeface2 = typeface;
                    Intrinsics.checkNotNullExpressionValue(typeface2, "typeface");
                    int weight = typeface2.getWeight();
                    Integer num2 = this.this$0.a;
                    if (num2 != null && weight == num2.intValue()) {
                        Typeface typeface3 = typeface;
                        Intrinsics.checkNotNullExpressionValue(typeface3, "typeface");
                        return typeface3;
                    }
                    Typeface typeface4 = typeface;
                    int iIntValue2 = this.this$0.a.intValue();
                    Typeface typeface5 = textPaint.getTypeface();
                    if (typeface5 != null && typeface5.getStyle() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Typeface typefaceCreate = Typeface.create(typeface4, iIntValue2, z);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate, "Typeface.create(\n       …LIC\n                    )");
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
