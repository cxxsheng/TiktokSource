package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C2182111ALm;
import android.os.Build;
import android.widget.SeekBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final /* synthetic */ class TextSizeHelper$setTextView$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public TextSizeHelper$setTextView$1(Object obj) {
        super(1, obj, C2182111ALm.class, "restoreProgress", "restoreProgress(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        int min;
        C2182111ALm c2182111ALm = (C2182111ALm) this.receiver;
        if (c2182111ALm.LJI) {
            SeekBar seekBar = c2182111ALm.LIZ;
            float f2 = c2182111ALm.LIZLLL;
            float f3 = c2182111ALm.LJ;
            if (Build.VERSION.SDK_INT >= 26) {
                min = seekBar.getMin();
            } else {
                min = 0;
            }
            float f4 = min;
            float max = c2182111ALm.LIZ.getMax();
            if (f > f2) {
                if (f >= f3) {
                    f4 = max;
                } else {
                    f4 = ((f4 * (f3 - f)) + (max * (f - f2))) / (f3 - f2);
                }
            }
            seekBar.setProgress(MathKt__MathJVMKt.roundToInt(f4));
            c2182111ALm.LJI = false;
        }
    }
}
