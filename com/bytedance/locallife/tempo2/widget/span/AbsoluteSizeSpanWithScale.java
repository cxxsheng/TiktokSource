package com.bytedance.locallife.tempo2.widget.span;

import android.text.style.AbsoluteSizeSpan;

/* loaded from: classes32.dex */
public final class AbsoluteSizeSpanWithScale extends AbsoluteSizeSpan {
    public final int a;

    public AbsoluteSizeSpanWithScale(int i, float f) {
        super((int) (i * f));
        this.a = i;
    }
}
