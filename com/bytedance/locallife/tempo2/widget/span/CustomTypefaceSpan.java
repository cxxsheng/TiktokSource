package com.bytedance.locallife.tempo2.widget.span;

import X.C438730H2e;
import X.InterfaceC1871460ygv;
import X.InterfaceC838550WoE;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.view.css.FontManager;
import com.bytedance.locallife.tempo2.widget.span.CustomTypefaceSpan;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CustomTypefaceSpan extends MetricAffectingSpan {
    public InterfaceC1871460ygv a;
    public Typeface b;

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

    public final void LIZIZ(InterfaceC1871460ygv tempoTextView) {
        Intrinsics.checkNotNullParameter(tempoTextView, "tempoTextView");
        this.a = tempoTextView;
        if (this.b != null) {
            TransmitHandler transmitHandler = C438730H2e.LIZ;
            C438730H2e.LIZ(new ALambdaS868S0100000_37(tempoTextView, 266));
        }
    }

    public final void LIZ(Paint paint) {
        int style;
        Typeface typeface = this.b;
        if (typeface == null) {
            return;
        }
        Typeface typeface2 = paint.getTypeface();
        if (typeface2 != null) {
            style = typeface2.getStyle();
        } else {
            style = 0;
        }
        int i = style & (~typeface.getStyle());
        if ((i & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((i & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.setTypeface(typeface);
    }

    public CustomTypefaceSpan(Context context, String typeFaceUrl, LogMonitor logMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(typeFaceUrl, "typeFaceUrl");
        FontManager fontManager = FontManager.LIZ;
        final WeakReference weakReference = new WeakReference(this);
        FontManager.LIZ(context, typeFaceUrl, logMonitor, new InterfaceC838550WoE(weakReference) { // from class: X.0yhH
            public final WeakReference<CustomTypefaceSpan> LIZ;

            @Override // X.InterfaceC838550WoE
            public final void fail() {
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "typefaceSpan");
                this.LIZ = weakReference;
            }

            @Override // X.InterfaceC838550WoE
            public final void LIZ(Typeface typeface) {
                Intrinsics.checkNotNullParameter(typeface, "typeface");
                CustomTypefaceSpan customTypefaceSpan = this.LIZ.get();
                if (customTypefaceSpan != null) {
                    customTypefaceSpan.b = typeface;
                    InterfaceC1871460ygv interfaceC1871460ygv = customTypefaceSpan.a;
                    if (interfaceC1871460ygv != null) {
                        TransmitHandler transmitHandler = C438730H2e.LIZ;
                        C438730H2e.LIZ(new ALambdaS868S0100000_37(interfaceC1871460ygv, 267));
                    }
                }
            }
        });
    }
}
