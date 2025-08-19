package com.bytedance.common.ultra.danmaku.render.elements.canvas.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class CustomDrawSpan extends CharacterStyle implements UpdateLayout {
    public static final int $stable = 0;

    public abstract void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint);

    public void updateDrawPaintState(Paint tp) {
        Intrinsics.checkNotNullParameter(tp, "tp");
    }
}
